package com.badlogic.metalSlug.telas;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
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
import com.badlogic.metalSlug.MetalSlugGame;
import com.badlogic.metalSlug.objetos.GameObject;
import com.badlogic.metalSlug.objetos.inimigos.Boss;
import com.badlogic.metalSlug.objetos.inimigos.GerenciadorInimigo;
import com.badlogic.metalSlug.objetos.inimigos.Soldado;
import com.badlogic.metalSlug.objetos.player.Player;
import com.badlogic.metalSlug.objetos.player.Tanque;
import com.badlogic.metalSlug.objetos.tiros.TiroCanhao;
import com.badlogic.metalSlug.objetos.tiros.TiroPlayer;

public class Jogo1 extends ApplicationAdapter implements Screen {
    private OrthographicCamera camera;
    private OrthographicCamera cameraHud;
    private BitmapFont fonte;
    public SpriteBatch batch;
    public float tempo;

    private TiledMap map;
    private OrthogonalTiledMapRenderer renderer;
    private Array<Rectangle> barreiras;
    float escala;

    private Player jogador;
    private Tanque tanque;

    private Boss heli;
    private boolean apareceInimigo = false;
    private GerenciadorInimigo gerenciadorInimigo;
    private Rectangle fronteira;
    private int fase;

    private Array<GameObject> objetos;

    public Jogo1(int fase){
        this.fase = fase;
    }
    
    @Override
    public void show() {
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        cameraHud = new OrthographicCamera();
        cameraHud.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        fonte = new BitmapFont();
        fonte.getData().setScale(2.0f);

        batch = new SpriteBatch();
        tempo = 0f;

        map = new TmxMapLoader().load("missionone.tmx");
        escala = 3.57f;
        renderer = new OrthogonalTiledMapRenderer(map, escala);
        barreiras = new Array<Rectangle>();
        criarBarreirasDoMapa(map, escala);

        

        gerenciadorInimigo = new GerenciadorInimigo(fase);
        fronteira = new Rectangle(6600, 1, 1, 500);

        objetos = new Array<>();
        jogador = new Player(800 / 2 - 64 / 2, 20, 64, 64);
        tanque = new Tanque(400, 32); // posição inicial do tanque no mapa
        heli = new Boss(6800, 800, fase);

        objetos.add(jogador);
        objetos.add(tanque);
        objetos.add(heli);
    }

    @Override
    public void render(float delta) {

        // Câmera segue o jogadors (ou o tanque se estiver dentro)
        float centroX = jogador.isDentroDoTanque() ? tanque.getHitbox().x + tanque.getHitbox().width / 2f : jogador.getHitbox().x + 32;
        camera.position.x = centroX;
        if (camera.position.x < Gdx.graphics.getWidth() / 2f)
            camera.position.x = Gdx.graphics.getWidth() / 2f;
        float escalaCamera = 1800 * 3.57f;
        if (camera.position.x > escalaCamera)
            camera.position.x = escalaCamera;
        camera.update();
        renderer.setView(camera);
        renderer.render();

        batch.setProjectionMatrix(camera.combined);

        tempo += delta;

        atualizarObjetos(delta);

        testaColisoes();
        // ── Desenho ───────────────────────────────────────────────────────
        desenharObjetos();

        if (!heli.getestaVivo()) {
            if(fase==1){
                ((MetalSlugGame) Gdx.app.getApplicationListener()).setScreen(new Vitoria(fonte,jogador));
            }else{
                ((MetalSlugGame) Gdx.app.getApplicationListener()).setScreen(new VitoriaFinal());
            }
            
        }

        switch (jogador.getVidas()) {
            case 5:
            case 4:
                fonte.setColor(com.badlogic.gdx.graphics.Color.GREEN);
                break;
            case 3:
            case 2:
                fonte.setColor(com.badlogic.gdx.graphics.Color.YELLOW);
                break;
            case 1:
                fonte.setColor(com.badlogic.gdx.graphics.Color.RED);
                break;
            case 0:
                ((MetalSlugGame) Gdx.app.getApplicationListener()).setScreen(new Derrota());
                break;
        }
    }

    @Override
    public void dispose() {
        map.dispose();
        renderer.dispose();
        jogador.dispose();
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


    //FUNCOES
    
    public void desenharObjetos() {
        batch.begin();
            for (GameObject obj : objetos) {
                obj.desenha(batch);
            }
            gerenciadorInimigo.desenha(batch);
        batch.end();

        batch.setProjectionMatrix(cameraHud.combined);

        batch.begin();
            fonte.draw(batch, "pontos: " + jogador.getPontos(), 20, Gdx.graphics.getHeight() - 20);
            fonte.draw(batch, "vidas: " + jogador.getVidas(), Gdx.graphics.getWidth() - 150, Gdx.graphics.getHeight() - 20);
        batch.end();
    }

    public void atualizarObjetos(float delta) {
        // ── Lógica de entrar/sair do tanque (tecla E) ────────────────────
        if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.E)) {
            if (!jogador.isDentroDoTanque() && tanque.playerPerto(jogador.getHitbox())) {
                jogador.entrarNoTanque(tanque);
            } else if (jogador.isDentroDoTanque()) {
                jogador.sairDoTanque(tanque);
            }
        }

        // ── Atualiza objetos ──────────────────────────────────────
        for (GameObject obj : objetos) {
            obj.atualiza(delta, jogador);
        }

        for (Soldado inimigo : gerenciadorInimigo.getArrayInimigos()) {
            inimigo.atualiza(delta, jogador);
        }
        gerenciadorInimigo.remove();

        // ── Atualiza aparição boss ──────────────────────────────────────
        if (apareceInimigo) {
            heli.aparecer();
        }
        if (jogador.getHitbox().overlaps(fronteira)/* &&gerenciadorInimigo.quantInimigosVivos()==0 */) {
            apareceInimigo = true;
        }
    }

    public void testaColisoes() {
        jogador.limite();
        jogador.checarColisoes(barreiras);
        tanque.checarColisoes(barreiras);
        verificarTirosCanhao();
        verificarTirosPlayer();

    }

    public void verificarTirosCanhao() {
        Array<TiroCanhao> canhaoList = tanque.getTiros();
        for (int i = canhaoList.size - 1; i >= 0; i--) {
            TiroCanhao t = canhaoList.get(i);
            if (t.getHitbox().overlaps(heli.getHitbox())) {
                heli.recebeDano();
                jogador.setPontos(jogador.getPontos() + 100);

                t.dispose();
                canhaoList.removeIndex(i);
                continue;
            }

            for (Soldado ini : gerenciadorInimigo.getArrayInimigos()) {
                if (t.getHitbox().overlaps(ini.getHitbox())) {
                    ini.recebeDano();
                    jogador.setPontos(jogador.getPontos() + 100);
                    t.dispose();
                    canhaoList.removeIndex(i);
                    continue;
                }
            }
        }
    }

    public void verificarTirosPlayer() {
        Array<TiroPlayer> tirosList = jogador.getTiros();
        for (int i = tirosList.size - 1; i >= 0; i--) {
            TiroPlayer t = tirosList.get(i);
            if (t.getHitbox().overlaps(heli.getHitbox())) {
                heli.recebeDano();
                jogador.setPontos(jogador.getPontos() + 100);
                t.dispose();
                tirosList.removeIndex(i);
                continue;
            }
            for (Soldado ini : gerenciadorInimigo.getArrayInimigos()) {
                if (t.getHitbox().overlaps(ini.getHitbox())) {
                    ini.recebeDano();
                    jogador.setPontos(jogador.getPontos() + 100);
                    t.dispose();
                    tirosList.removeIndex(i);
                    continue;
                }
            }
        }
    }

    

    private void criarBarreirasDaCamada(String camada, float escala) {
        if (map.getLayers().get(camada) == null)
            return;

        for (MapObject objeto : map.getLayers().get(camada).getObjects()) {
            if (objeto instanceof RectangleMapObject) {
                Rectangle ret = ((RectangleMapObject) objeto).getRectangle();
                criarCorpoFisico(ret, escala);
            }
        }
    }

    private void criarBarreirasDoMapa(TiledMap mapa, float escala) {
        criarBarreirasDaCamada("Ground", escala);
        criarBarreirasDaCamada("Platforms", escala);
    }

    private void criarCorpoFisico(Rectangle rect, float escala) {
        Rectangle barreira = new Rectangle(rect.x * escala, rect.y * escala, rect.width * escala, rect.height * escala);
        barreiras.add(barreira);
    }

}
