package com.badlogic.metalSlug.inimigo;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class Inimigo extends Rectangle {
    private TexturaInimigo texturaespecifica;
    private TextureRegion texturaInimigo;
    private boolean estaVivo;
    private String acao;

    public Inimigo(int x, int y, int w, int h) {
        setX(x);
        setY(y);
        setWidth(w);
        setHeight(h);

        texturaespecifica = new TexturaInimigo();
        texturaInimigo = texturaespecifica.getAnimacaoParado().getKeyFrame(0, true);
        
        estaVivo = true;
        acao = "parado";
    }

    public void atualizar(float tempo, SpriteBatch batch) {
        if (estaVivo) {
            //faz algo
            if(acao.equals("parado")) {
                parado(tempo, batch);
            } else if (acao.equals("andando")) {
                andar(tempo, batch);
            } else if (acao.equals("atacando")) {
                atacar(tempo, batch);
            } else if (acao.equals("assustado")) {
                assustar(tempo, batch);
            } 
        }
        else{
                morrer(tempo, batch);
            }
    }

    public void setAcao(String acao) {
        this.acao = acao;
    }
    
    public void desenhaInimigo(SpriteBatch batch) {
        batch.draw(texturaInimigo, x, y, texturaInimigo.getRegionWidth()*1.5f, texturaInimigo.getRegionHeight()*1.5f);
        
    }

    public void dispose(){
        texturaespecifica.fechaTextura();
    }

    public void recebeDano() {
        estaVivo = false;
        acao = "morrendo";
        
    }

    public boolean getestaVivo() {
        return estaVivo;
    }

    //animações do inimigo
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
        texturaInimigo = texturaespecifica.getAnimacaoMorte().getKeyFrame(tempo, false); 
        desenhaInimigo(batch);
    }

    
}