package com.badlogic.metalSlug.inimigo;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.metalSlug.GameObject;
import com.badlogic.metalSlug.jogador.Player;

public class Inimigo extends GameObject{
    protected int vida;
    protected boolean estaVivo;
    protected Rectangle hitbox;
    protected TextureRegion texturaCorpo;

    public Inimigo(int vida){
        this.vida = vida;
        estaVivo = true;
    }

    public void desenha(SpriteBatch batch) {
        batch.draw(texturaCorpo, hitbox.x, hitbox.y, texturaCorpo.getRegionWidth() * 1.5f, texturaCorpo.getRegionHeight() * 1.5f);
    }

    public void atualiza(Player player){

    }

    public void dispose(){

    }

    public void recebeDano(){

    }

    public boolean getestaVivo() {
        return estaVivo;
    }

    public void darDano(Player player){
        player.setVidas(player.getVidas()-1);
    }

    public Rectangle getHitbox() {
        return hitbox;
    }
}
