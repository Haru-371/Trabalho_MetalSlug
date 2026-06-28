package com.badlogic.metalSlug.telas;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.metalSlug.inimigo.GerenciadorInimigo;
import com.badlogic.metalSlug.inimigo.Inimigo;
import com.badlogic.metalSlug.inimigo.TiroBoss;
import com.badlogic.metalSlug.inimigo.boss;
import com.badlogic.metalSlug.jogador.Player;
import com.badlogic.metalSlug.jogador.Tiro;
import com.badlogic.metalSlug.jogador.Tanque;
import com.badlogic.metalSlug.jogador.TiroCanhao;


public class Jogo extends ApplicationAdapter implements Screen {
    private OrthographicCamera camera;
    private OrthographicCamera cameraHud;
    private BitmapFont fonte;
    private Player gato;
    public SpriteBatch batch;

    private boss heli;
    private GerenciadorInimigo gerenciadorInimigo;

    public float tempo;

    private Tanque tanque;
    private Array<Rectangle> barreiras;
    
    private Rectangle fronteira;

    private TiledMap map;
    private OrthogonalTiledMapRenderer renderer;
    private boolean aparece = false;
    // private OrthographicCamera camera;

    @Override
    public void show() {
        barreiras = new Array<Rectangle>();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        cameraHud = new OrthographicCamera();
        cameraHud.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        fonte = new BitmapFont();
        fonte.getData().setScale(2.0f);
        fonte.setColor(com.badlogic.gdx.graphics.Color.WHITE);
        map = new TmxMapLoader().load("missionone.tmx");
        fronteira = new Rectangle(6600, 1, 1, 500);

        float escala = 3.57f;
        renderer = new OrthogonalTiledMapRenderer(map, escala);
        criarBarreirasDoMapa(map, escala);

        gato = new Player(800 / 2 - 64 / 2, 20, 64, 64);
        tanque = new Tanque(400, 32); // posição inicial do tanque no mapa
        batch = new SpriteBatch();
        gerenciadorInimigo = new GerenciadorInimigo();
        tempo = 0f;
        heli = new boss(6800, 800, 35, 40);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0.2f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // Câmera segue o gato (ou o tanque se estiver dentro)
        float centroX = gato.isDentroDoTanque() ? tanque.x + tanque.width / 2f : gato.x + 32;
        camera.position.x = centroX;
        if (camera.position.x < Gdx.graphics.getWidth() / 2f)
            camera.position.x = Gdx.graphics.getWidth() / 2f;
        float escala = 1800 * 3.57f;
        if (camera.position.x > escala)
            camera.position.x = escala;
        camera.update();
        renderer.setView(camera);
        renderer.render();

        batch.setProjectionMatrix(camera.combined);

        tempo += delta;

        // ── Lógica de entrar/sair do tanque (tecla E) ────────────────────
        if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.E)) {
            if (!gato.isDentroDoTanque() && tanque.playerPerto(gato)) {
                gato.entrarNoTanque(tanque);
            } else if (gato.isDentroDoTanque()) {
                gato.sairDoTanque(tanque);
            }
        }

        // ── Atualiza player e tanque ──────────────────────────────────────
        gato.movimentacaoPlayer();
        gato.checarColisoes(barreiras);
        gato.limite();
        tanque.atualizar(delta);

        heli.soltarBomba(gato);
        tanque.checarColisoes(barreiras);
        heli.atualiza(batch, gato);
        for (Inimigo inimigo : gerenciadorInimigo.getArrayInimigos()) {
            inimigo.atualiza(gato, barreiras);
        }
        gerenciadorInimigo.remove();

        // ── Colisão tiros do player com inimigos ──────────────────────────

        Array<Tiro> tirosList = gato.getTiros();
        for (int i = tirosList.size - 1; i >= 0; i--) {
            Tiro t = tirosList.get(i);
            if(t.overlaps(heli)){
                heli.recebeDano();
                gato.setPontos(gato.getPontos() + 100);
                 t.dispose();
                tirosList.removeIndex(i);
                continue;
            }
            for (Inimigo ini : gerenciadorInimigo.getArrayInimigos()) {
                if (t.overlaps(ini)) {
                    ini.recebeDano();
                    gato.setPontos(gato.getPontos() + 100);
                    t.dispose();
                    tirosList.removeIndex(i);
                    continue;
                }
            }
        }

        // ── Colisão tiros do canhão com inimigos ──────────────────────────

        Array<TiroCanhao> canhaoList = tanque.getTiros();
        for (int i = canhaoList.size - 1; i >= 0; i--) {
            TiroCanhao t = canhaoList.get(i);
            if(t.overlaps(heli)){
                heli.recebeDano();
                gato.setPontos(gato.getPontos() + 100);

                t.dispose();
                canhaoList.removeIndex(i);
                continue;
            }

            for (Inimigo ini : gerenciadorInimigo.getArrayInimigos()) {
                if (t.overlaps(ini)) {
                    ini.recebeDano();
                    gato.setPontos(gato.getPontos() + 100);
                    t.dispose();
                    canhaoList.removeIndex(i);
                    continue;
                }
            }
        }


        if(aparece){
            heli.aparecer();
        }
        if(gato.overlaps(fronteira)/*&&gerenciadorInimigo.quantInimigosVivos()==0*/){
            aparece = true;
        }

        // ── Desenho ───────────────────────────────────────────────────────
        batch.begin();

        tanque.desenhar(batch); // tanque (e seus tiros) sempre visível
        gato.desenhaGato(batch); // gato some quando está dentro do tanque
        gato.desenhaTiros(batch);

        gerenciadorInimigo.desenha(batch);
        heli.desenha(batch);

        batch.end();

        batch.setProjectionMatrix(cameraHud.combined);

        batch.begin();

        fonte.draw(batch, "pontos: " + gato.getPontos(), 20, Gdx.graphics.getHeight() - 20);
        fonte.draw(batch, "vidas: " + gato.getVidas(), Gdx.graphics.getWidth() - 150, Gdx.graphics.getHeight() - 20);


        batch.end();
    }

    @Override
    public void dispose() {
        map.dispose();
        renderer.dispose();
        gato.fechaimagem();
        batch.dispose();
        fonte.dispose();
    }

    @Override
    public void resize(int width, int height) {
        camera.setToOrtho(false, width, height);
    }

    @Override
    public void hide() {
        // TODO Auto-generated method stub

    }

    @Override
    public void pause() {
        // TODO Auto-generated method stub

    }

    @Override
    public void resume() {
        // TODO Auto-generated method stub

    }

    private void criarBarreirasDoMapa(TiledMap mapa, float escala) {
        if (mapa.getLayers().get("Ground") != null) {
            for (MapObject objeto : mapa.getLayers().get("Ground").getObjects()) {
                if (objeto instanceof RectangleMapObject) {
                    Rectangle retangulo = ((RectangleMapObject) objeto).getRectangle();
                    criarCorpoFisico(retangulo, escala);
                }
            }
        }
        if (mapa.getLayers().get("Platforms") != null) {
            for (MapObject objeto : mapa.getLayers().get("Platforms").getObjects()) {
                if (objeto instanceof RectangleMapObject) {
                    Rectangle retangulo = ((RectangleMapObject) objeto).getRectangle();
                    criarCorpoFisico(retangulo, escala);
                }
            }
        }
    }

    private void criarCorpoFisico(Rectangle rect, float escala) {
        Rectangle barreira = new Rectangle(rect.x * escala, rect.y * escala, rect.width * escala, rect.height * escala);
        barreiras.add(barreira);
    }

}
