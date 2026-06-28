package com.badlogic.metalSlug.inimigo;


import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.metalSlug.inimigo.texturas.TexturaBoss;

public class TiroBoss{
    public float velocidadeY =200f;
     private TexturaBoss texturas;
    private TextureRegion texturaBalas;
    private Rectangle hitbox;

    public TiroBoss(float x, float y) {
        texturas = new TexturaBoss();
        texturaBalas = texturas.getAnimacaoBombas().getKeyFrame(0, true);

        hitbox= new Rectangle(x, y, 60, 80);
        
    }

    public void desenha( SpriteBatch batch){
        batch.draw(texturaBalas, hitbox.x, hitbox.y, texturaBalas.getRegionWidth()*1.5f, texturaBalas.getRegionHeight()*1.5f);
    }

    public void atualizar(float delta) {
        hitbox.y += velocidadeY * delta;    
    }

    public void dispose() {
        texturas.fechaTextura();
    }

    public boolean saiuDaTela() {
        return hitbox.y + 60 < 0;
    }

    public void moveY(float deltaTime) {        
        atualizar(deltaTime);
    }

    public Rectangle getHitbox() {
        return hitbox;
    }
}
