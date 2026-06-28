package com.badlogic.metalSlug.jogador;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

public class Tiro{

    public float velocidadeX;
    public float velocidadeY;
    public final Texture textura;
    private Rectangle hitbox;

    public Tiro(float x, float y, float velocidadeX, float velocidadeY) {
        hitbox= new Rectangle(x, y, 16, 8);
        this.velocidadeX = velocidadeX;
        this.velocidadeY = velocidadeY; // NOVO
        textura = new Texture("rasengan.png");
    }

    public void atualizar(float delta) {
        hitbox.x += velocidadeX * delta;
        hitbox.y += velocidadeY * delta; // NOVO
    }

    public void dispose() {
        textura.dispose();
    }

    public void desenha(SpriteBatch batch) {
            batch.draw(textura, hitbox.x, hitbox.y, hitbox.width, hitbox.height);
    }

    public Rectangle getHitbox() {
        return hitbox;
    }
}