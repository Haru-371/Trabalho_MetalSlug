package com.badlogic.metalSlug.objetos.inimigos;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.metalSlug.objetos.GameObject;
import com.badlogic.metalSlug.objetos.player.Player;

public abstract class Inimigo extends GameObject{
    protected int vida;
    protected boolean estaVivo;
    protected TextureRegion texturaCorpo;
    protected float tempoAcao = 0;

    public Inimigo(int vida){
        this.vida = vida;
        estaVivo = true;
    }

    public void desenha(SpriteBatch batch) {
        batch.draw(texturaCorpo, hitbox.x, hitbox.y, texturaCorpo.getRegionWidth() * 1.5f, texturaCorpo.getRegionHeight() * 1.5f);
    }
    public abstract void atualiza(float delta, Player player);
    public abstract void dispose();

    public void recebeDano(){
         vida--;

    if (vida <= 0) {
        estaVivo = false;
    }
    }

    public void darDano(Player player){
        player.setVidas(player.getVidas()-1);
    }

    public boolean getestaVivo() {
        return estaVivo;
    }

}
