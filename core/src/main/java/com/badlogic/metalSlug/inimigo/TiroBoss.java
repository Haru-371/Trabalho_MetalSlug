package com.badlogic.metalSlug.inimigo;


import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.metalSlug.inimigo.texturas.TexturaBoss;

public class TiroBoss extends Rectangle{
    public float velocidadeY =200f;
     private TexturaBoss texturas;
    private TextureRegion texturaBalas;

    public TiroBoss(float x, float y) {
        texturas = new TexturaBoss();
        texturaBalas = texturas.getAnimacaoBombas().getKeyFrame(0, true);

        set(x, y, 60, 80);
        
    }

    public void desenha( SpriteBatch batch){
        batch.draw(texturaBalas, x, y, texturaBalas.getRegionWidth()*1.5f, texturaBalas.getRegionHeight()*1.5f);
    }

    public void atualizar(float delta) {
        y = y + velocidadeY * delta;    
    }

    public void dispose() {
        texturas.fechaTextura();
    }

    public boolean saiuDaTela() {
        return y + 60 < 0;
    }

    public void moveY(float deltaTime) {        
        atualizar(deltaTime);
    }
}
