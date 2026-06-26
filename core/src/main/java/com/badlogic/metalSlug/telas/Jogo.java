package com.badlogic.metalSlug.telas;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.metalSlug.inimigo.Inimigo;
import com.badlogic.metalSlug.inimigo.boss;
import com.badlogic.metalSlug.jogador.Player;
import com.badlogic.metalSlug.jogador.Tiro;
import com.badlogic.gdx.utils.Array;

public class Jogo extends ApplicationAdapter implements Screen {
    private OrthographicCamera camera;
    private Player gato;
    public SpriteBatch batch;
    public Inimigo inimigo;
    private boss heli;
    public float tempo;
    public Array<Inimigo> inimigos;
    private Rectangle tiro;
    private ShapeRenderer bordaTiro;

    private TiledMap map;
    private OrthogonalTiledMapRenderer renderer;
    // private OrthographicCamera camera;

    @Override
    public void show() {
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        map = new TmxMapLoader().load("missionone.tmx");
        int mapTileHeight = map.getProperties().get("height", Integer.class);
        int tilePixelHeight = map.getProperties().get("tileheight", Integer.class);
        float alturaTotalDoMapa = mapTileHeight * tilePixelHeight;

        float escala = Gdx.graphics.getHeight() / alturaTotalDoMapa;

        renderer = new OrthogonalTiledMapRenderer(map, escala);

        // camera = new OrthographicCamera();
        // camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        gato = new Player(800 / 2 - 64 / 2, 20, 64, 64);
        batch = new SpriteBatch();
        inimigo = new Inimigo(384, 243, 35, 39);
        tempo = 0f;
        inimigos = new Array<Inimigo>(5);
        criaçãoarrayinimigos();
        tiro = new Rectangle(20, 120, 10, 10);
        bordaTiro = new ShapeRenderer();
        heli = new boss(5000, 470, 35, 40);
    }

    public void criaçãoarrayinimigos() {
        for (int i = 0; i < 5; i++) {
            Inimigo inimigo = new Inimigo(384, 243, 35, 39);
            inimigos.add(inimigo);
        }
    }

    @Override
    public void render(float delta) {
        // limpa a tela
        Gdx.gl.glClearColor(0, 0, 0.2f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // camera.update();
        camera.position.x = gato.x + 32;
        if (camera.position.x < Gdx.graphics.getWidth() / 2f) {
            camera.position.x = Gdx.graphics.getWidth() / 2f;
        }
        camera.update();
        renderer.setView(camera);
        renderer.render();
        batch.setProjectionMatrix(camera.combined);

        tempo += delta;
        // Dentro do render(), substitua a lógica do tiro antigo por:
        ShapeRenderer sr = bordaTiro;
        sr.begin(ShapeRenderer.ShapeType.Filled);
        for (Tiro t : gato.getTiros()) {
            sr.setColor(com.badlogic.gdx.graphics.Color.YELLOW);
            sr.rect(t.x, t.y, t.width, t.height);

            // Colisão com inimigos
            for (Inimigo ini : inimigos) {
                if (t.overlaps(ini)) {
                    ini.recebeDano();
                }
            }
        }
        sr.end();

        heli.atualiza(tempo, batch);
        // movimentação do player
        gato.movimentacaoPlayer();
        gato.limite();

        gato.desenhaTiros(bordaTiro);

        // Colisão dos tiros com inimigos
        for (Tiro t : gato.getTiros()) {
            for (Inimigo ini : inimigos) {
                if (t.overlaps(ini)) {
                    ini.recebeDano();
                }
            }
        }

        batch.begin();
        for (Tiro t : gato.getTiros()) {
            gato.desenhaTiros(sr);
        }
        gato.desenhaGato(batch);
        inimigos.get(1).atualizar(tempo, batch);
        heli.desenha(batch);
        batch.end();

    }

    @Override
    public void dispose() {
        map.dispose();
        renderer.dispose();
        gato.fechaimagem();
        batch.dispose();
        heli.dispose();
    }

    @Override
    public void resize(int width, int height) {
        batch.getProjectionMatrix().setToOrtho2D(0, 0, width, height);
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

}
