package com.badlogic.metalSlug.inimigo;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.g2d.Animation;

public class Inimigo extends Rectangle {
    public TexturaInimigo texturaespecifica;
    public TextureRegion texturaInimigo;

    
    public int vida;
    public Animation<TextureRegion> animacaoInimigo;
    public boolean estaVivo;

    public Inimigo(int x, int y, int w, int h) {
        setX(x);
        setY(y);
        setWidth(w);
        setHeight(h);
        texturaespecifica = new TexturaInimigo();

        texturaInimigo = texturaespecifica.getAnimacaoParado().getKeyFrame(0, true);
        animacaoInimigo = new Animation<TextureRegion>(0.15f, texturaInimigo);
        
        vida = 1;
        estaVivo = true;
    }

    public void desenhaInimigo(SpriteBatch batch) {
        //texturaespecifica.desenhachaperender(x, y, width, height);
        batch.draw(texturaInimigo, x, y);
    }

    public void fechaimagem(){
        texturaespecifica.fechaTextura();
    }

    public void recebeDano(float tempo, SpriteBatch batch) {
        vida--;
        if (vida <= 0) {
            morrer(tempo, batch);
        }
    }
    
    public void andar(float tempo, SpriteBatch batch) {
        desenhaInimigo(batch);
        texturaInimigo = texturaespecifica.getAnimacaoAndando().getKeyFrame(tempo, true);
        x+= 1.0f;
    }

    public void atacar(float tempo, SpriteBatch batch) {
        desenhaInimigo(batch);
        texturaInimigo = texturaespecifica.getAnimacaoAtaque().getKeyFrame(tempo, true);
    }

    public void parado(float tempo, SpriteBatch batch) {
        desenhaInimigo(batch);
        texturaInimigo = texturaespecifica.getAnimacaoParado().getKeyFrame(tempo, true);
    }

    public void assustar(float tempo, SpriteBatch batch) {
        desenhaInimigo(batch);
        texturaInimigo = texturaespecifica.getAnimacaoAsustados().getKeyFrame(tempo, true);
    }
    public void morrer(float tempo, SpriteBatch batch) {
        estaVivo = false;
        desenhaInimigo(batch);
        texturaInimigo = texturaespecifica.getAnimacaoMorte().getKeyFrame(tempo, true); 
    }

}