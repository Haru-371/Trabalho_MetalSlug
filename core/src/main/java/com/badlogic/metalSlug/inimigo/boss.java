package com.badlogic.metalSlug.inimigo;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;

public class boss extends Rectangle{
    private int vida;
    private TexturaBoss texturas;
    private TextureRegion texturaCorpo;
    private TextureRegion texturaHelice;
    private boolean estaVivo;

    public boss(int x, int y, int w, int h){
        vida = 50;
        texturas = new TexturaBoss();
        texturaCorpo = texturas.getAnimacaoHelicoptero().getKeyFrame(0, estaVivo);
        texturaHelice = texturas.getAnimacaoHelices().getKeyFrame(0, estaVivo);
        setX(x);
        setY(y);
        setWidth(w);
        setHeight(h);
        estaVivo = true;
    }

    public void desenha(SpriteBatch batch) {
        batch.draw(texturaCorpo, x, y);
        
        batch.draw(texturaHelice, x, y + texturaCorpo.getRegionHeight()-10);
        
    
    }

    public void atualiza(float tempo, SpriteBatch batch){
        texturaCorpo = texturas.getAnimacaoHelicoptero().getKeyFrame(tempo, estaVivo);
        texturaHelice = texturas.getAnimacaoHelices().getKeyFrame(tempo, estaVivo);
    }

    public void dispose(){
        texturas.fechaTextura();
    }

    public void recebeDano(){
        if(vida>0){
            vida --;
        }else{
            estaVivo = false;
        }
    }

    public void soltarBomba(){

    }

    public void explodir(){
        
    }

}
