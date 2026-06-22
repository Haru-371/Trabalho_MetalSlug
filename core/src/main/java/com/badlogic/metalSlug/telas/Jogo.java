package com.badlogic.metalSlug.telas;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.metalSlug.Player;
import com.badlogic.metalSlug.inimigo.Inimigo;
import com.badlogic.metalSlug.telas.Menu;
import com.badlogic.gdx.utils.Array;

public class Jogo implements Screen {
    private OrthographicCamera camera;
    private Player gato;
    public SpriteBatch batch;
    public Inimigo inimigo;
    public float tempo;
    public Array<Inimigo> inimigos;

    @Override
    public void show() {
        camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 480);
        gato = new Player(800 / 2 - 64 / 2, 20, 64, 64);
        batch = new SpriteBatch();
        inimigo = new Inimigo(100, 100, 28, 39);
        tempo = 0f;
        inimigos = new Array<Inimigo>(5);
        criaçãoarrayinimigos();
    }

    public void criaçãoarrayinimigos() {
        for (int i = 0; i < 5; i++) {
            Inimigo inimigo = new Inimigo(100 + (i * 100), 100, 28, 39);
            inimigos.add(inimigo);
        }
    }

    @Override
    public void render(float delta) {
        // limpa a tela
        Gdx.gl.glClearColor(0, 0, 0.2f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        tempo += Gdx.graphics.getDeltaTime();

        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            inimigos.get(1).recebeDano(tempo, batch);
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.L)) {
            inimigos.get(1).setAcao("atacando");
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.K)) {
            inimigos.get(1).setAcao("assustado");
        }

        // movimentação do player
        gato.movimentacaoPlayer();
        gato.limite();

        batch.begin();

        gato.desenhaGato(batch);
        inimigos.get(1).atualizar(tempo, batch);

        batch.end();

    }

    @Override
    public void dispose() {
        gato.fechaimagem();
        batch.dispose();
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
