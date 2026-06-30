package com.badlogic.metalSlug.objetos.tiros;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.metalSlug.objetos.GameObject;
import com.badlogic.metalSlug.objetos.player.Player;

public abstract class Tiro extends GameObject{
    
    public Texture textura;

    @Override
    public void desenha(SpriteBatch batch) {
        batch.draw(textura, hitbox.x, hitbox.y, hitbox.getWidth()*1.5f, hitbox.getHeight()*1.5f);
    }

    @Override
    public abstract void atualiza(float delta, Player player);

    @Override
    public void dispose(){
        textura.dispose();
    }
}
