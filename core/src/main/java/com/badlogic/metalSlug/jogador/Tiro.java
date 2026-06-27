package com.badlogic.metalSlug.jogador;

import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Rectangle;

public class Tiro extends Rectangle {

    public float velocidadeX;
    public final Texture textura;

    public Tiro(float x, float y, float velocidadeX) {
        set(x, y, 16, 8);
        this.velocidadeX = velocidadeX;

        // Cria um retângulo amarelo de 16x8 pixels por código
        Pixmap pixmap = new Pixmap(32, 16, Pixmap.Format.RGBA8888);
        textura = new Texture("rasengan.png");
        pixmap.dispose();
    }

    public void atualizar(float delta) {
        x += velocidadeX * delta;
    }

    public void dispose() {
        textura.dispose();
    }
}