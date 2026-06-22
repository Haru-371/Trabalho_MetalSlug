package com.badlogic.metalSlug.telas;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.metalSlug.Player;
import com.badlogic.metalSlug.inimigo.Inimigo;
import com.badlogic.gdx.utils.Array;

public class Jogo implements Screen {
    private OrthographicCamera camera;
    private Player gato;
    public SpriteBatch batch;
    public Inimigo inimigo;
    public float tempo;
    public Array<Inimigo> inimigos;
    private Rectangle tiro;
    private ShapeRenderer bordaTiro;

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
        tiro = new Rectangle(20, 120, 10, 10);
        bordaTiro = new ShapeRenderer();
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
        bordaTiro.setProjectionMatrix(camera.combined);

        bordaTiro.begin(ShapeRenderer.ShapeType.Line);

        bordaTiro.rect(
            tiro.x,
            tiro.y,
            tiro.width,
            tiro.height
        );

        bordaTiro.end();

        tempo += Gdx.graphics.getDeltaTime();

        if (gato.x-tiro.x < 100) {
            inimigos.get(1).setAcao("atacando");
        }

        if(Gdx.input.isKeyPressed(Input.Keys.M)){
            tiro.x +=100 *Gdx.graphics.getDeltaTime();
        }

        if(tiro.overlaps(inimigos.get(1))){
            inimigos.get(1).recebeDano(tempo, batch);
        }

        if(inimigos.get(1).x-tiro.x < 50){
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
