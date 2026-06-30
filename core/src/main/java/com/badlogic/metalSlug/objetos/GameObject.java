package com.badlogic.metalSlug.objetos;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.metalSlug.objetos.player.Player;

public abstract class GameObject implements idraw {

    protected Rectangle hitbox;

    public Rectangle getHitbox() {
        return hitbox;
    }

    @Override
    public abstract void desenha(SpriteBatch batch);

    @Override
    public abstract void atualiza(float delta, Player player);

    @Override
    public  abstract void dispose();

}
