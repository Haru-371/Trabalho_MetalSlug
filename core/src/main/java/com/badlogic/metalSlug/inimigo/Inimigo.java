package com.badlogic.metalSlug.inimigo;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.g2d.Animation;

public class Inimigo extends Rectangle {
    public Texture imagemInimigo;
    public TextureRegion texturaInimigo;
    // public int vida;
    public Animation<TextureRegion> animacaoInimigo;
    public boolean estaVivo;

    public Inimigo(int x, int y, int w, int h) {
        setX(x);
        setY(y);
        setWidth(w);
        setHeight(h);
        imagemInimigo = new Texture("assets/soldier.png");
        texturaInimigo = new TextureRegion(imagemInimigo, 307, 51, 27, 35);
        animacaoInimigo = new Animation<TextureRegion>(0.15f, texturaInimigo);
        estaVivo = true;
    }

    public void desenhaInimigo(SpriteBatch batch, TextureRegion texturaInimigo) {
        batch.draw(texturaInimigo, x, y);
    }

    public void fechaimagem(){
        imagemInimigo.dispose();
    }

    

}