package com.badlogic.metalSlug.objetos;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.metalSlug.objetos.player.Player;

public interface idraw {
    public void desenha(SpriteBatch batch);
    public void atualiza(float delta, Player player);
    public void dispose();
}
