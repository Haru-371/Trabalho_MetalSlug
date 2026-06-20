package com.badlogic.metalSlug;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;


public class Player extends Rectangle{
    public Texture imagemGato;
    public SpriteBatch batch;

    Player(int x, int y, int w, int h){
        setX(x);
        setY(y);
        setWidth(w);
        setHeight(h);
        imagemGato = new Texture(Gdx.files.internal("assets/gatoFrente.png"));
        batch = new SpriteBatch();
    }

    public void desenhaGato(SpriteBatch batch){
        batch.draw(imagemGato, x, y);
    }

    public void limite(){
        if(x < 0){
            x = 0;
        }
        if(x > 800 - 64){
            x = 800 - 64;
        }
    }

    public void fechaimagem(){
        imagemGato.dispose();
    }

    public void setImagem(Texture imgAtual){
        imagemGato = imgAtual;
    }
}
