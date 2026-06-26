package com.badlogic.metalSlug.jogador;


import com.badlogic.gdx.math.Rectangle;

public class Tiro extends Rectangle {
    public float velocidadeX;

    public Tiro(float x, float y, float velocidadeX) {
        set(x, y, 10, 5);
        this.velocidadeX = velocidadeX;
    }

    public void atualizar(float delta) {
        x += velocidadeX * delta;
    }
}
