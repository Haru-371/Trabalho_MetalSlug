package com.badlogic.metalSlug.inimigo.texturas;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.Array;

public class TexturaExplosao {

    private Animation<TextureRegion> animacao;
    private TextureAtlas atlas;

   
    public TexturaExplosao() {

        atlas = new TextureAtlas("explosions.atlas");

        Array<TextureRegion> frames = new Array<>();

        for (int i = 1; i <= 27; i++) {
            frames.add(atlas.findRegion("big-explosion-" + i));
        }

        animacao = new Animation<>(0.05f, frames);
    }

    public Animation<TextureRegion> getAnimacao() {
        return animacao;
    }

    public void dispose() {
        atlas.dispose();
    }
}