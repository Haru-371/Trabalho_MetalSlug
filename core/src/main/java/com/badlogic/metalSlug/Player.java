package com.badlogic.metalSlug;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.Input.Keys;

public class Player extends Rectangle {
    public final Texture imagemGatoFrente = new Texture("gatoFrente.png");
    public final Texture imagemGatoTras = new Texture("gatoTras.png");
    public Texture imagemGatoatual;
    public SpriteBatch batch;

    public Player(int x, int y, int w, int h) {
        setX(x);
        setY(y);
        setWidth(w);
        setHeight(h);
        imagemGatoatual = imagemGatoFrente;
        batch = new SpriteBatch();
    }

    public void desenhaGato(SpriteBatch batch) {
        batch.draw(imagemGatoatual, x, y);
    }

    public void limite() {
        if (x < 0) {
            x = 0;
        }
        //largura do mapa
        // if (x > 4153 - 64) {
        //     x = 4153 - 64;
        // }
    }

    public void fechaimagem() {
        imagemGatoatual.dispose();
    }

    public void setImagem(Texture imgAtual) {
        imagemGatoatual = imgAtual;
    }

    public void movimentacaoPlayer() {
        if (Gdx.input.isKeyPressed(Keys.LEFT) || Gdx.input.isKeyPressed(Keys.A)) {
            imagemGatoatual = imagemGatoTras;
            x -= 200 * Gdx.graphics.getDeltaTime();
        }

        if (Gdx.input.isKeyPressed(Keys.RIGHT) || Gdx.input.isKeyPressed(Keys.D)) {
            imagemGatoatual = imagemGatoFrente;
            x += 200 * Gdx.graphics.getDeltaTime();
        }

        if (Gdx.input.isKeyPressed(Keys.UP) || Gdx.input.isKeyPressed(Keys.W)) {
            y += 200 * Gdx.graphics.getDeltaTime();
        }

        if (Gdx.input.isKeyPressed(Keys.DOWN) || Gdx.input.isKeyPressed(Keys.S)) {
            y -= 200 * Gdx.graphics.getDeltaTime();
        }
    }

}
