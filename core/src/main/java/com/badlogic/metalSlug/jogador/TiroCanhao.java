package com.badlogic.metalSlug.jogador;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Rectangle;

public class TiroCanhao{

    public float velocidadeX;
    public final Texture textura;
    private Rectangle hitbox;

    public TiroCanhao(float x, float y, float velocidadeX) {
        hitbox= new Rectangle(x, y, 24, 12);   // bala de canhão maior que a bala normal
        this.velocidadeX = velocidadeX;

        // Bola laranja/vermelha
        Pixmap pm = new Pixmap(24, 12, Pixmap.Format.RGBA8888);
        pm.setColor(Color.ORANGE);
        pm.fillCircle(12, 6, 6);
        textura = new Texture(pm);
        pm.dispose();
    }

    public void atualizar(float delta) {
        hitbox.x += velocidadeX * delta;
    }

    public void dispose() {
        textura.dispose();
    }
    public Rectangle getHitbox() {
        return hitbox;
    }
}