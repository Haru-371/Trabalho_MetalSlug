package com.badlogic.metalSlug.jogador;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Rectangle;

public class Tiro extends Rectangle {

    public float velocidadeX;
    public float velocidadeY;
    public final Texture textura;

    public Tiro(float x, float y, float velocidadeX, float velocidadeY) {
        set(x, y, 16, 8);
        this.velocidadeX = velocidadeX;
        this.velocidadeY = velocidadeY; // NOVO
        textura = new Texture("rasengan.png");
    }

    public void atualizar(float delta) {
        x += velocidadeX * delta;
        y += velocidadeY * delta; // NOVO
    }

    public void dispose() {
        textura.dispose();
    }
}