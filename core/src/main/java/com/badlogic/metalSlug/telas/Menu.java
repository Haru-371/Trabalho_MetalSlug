package com.badlogic.metalSlug.telas;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.metalSlug.MetalSlugGame;

public class Menu implements Screen {
    private Texture Fundo;
    private Stage stage;
    private Texture BotaoImg;

    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);
    
        Fundo = new Texture(Gdx.files.internal("MetalSlugMenu.jpg"));
        BotaoImg = new Texture(Gdx.files.internal("BotaoStart.png"));
        
        TextureRegionDrawable botaoDrawable = new TextureRegionDrawable(new TextureRegion(BotaoImg));
        ImageButton botaoJogar = new ImageButton(botaoDrawable);

        botaoJogar.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
               ((MetalSlugGame) Gdx.app.getApplicationListener()).setScreen(new Jogo());
            }
        });

        Table tabela = new Table();
        tabela.setFillParent(true);
        tabela.bottom();
        tabela.add(botaoJogar).width(250).height(80).padBottom(50);; 

        stage.addActor(tabela);
        //viewport = new ScreenViewport();
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.getBatch().begin();
        stage.getBatch().draw(Fundo, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        stage.getBatch().end();

        stage.act(delta);
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide() {
        dispose();
    }

    @Override
    public void dispose() {
        stage.dispose();
        Fundo.dispose();
        BotaoImg.dispose();
    }
} 
    

