package com.badlogic.metalSlug.jogador;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

public class Player extends Rectangle {
    public final Texture imagemGatoFrente = new Texture("gatoFrente.png");
    public final Texture imagemGatoTras = new Texture("gatoTras.png");
    public Texture imagemGatoatual;
    public SpriteBatch batch;

    private float velocidadeY = 0f;
    private static final float GRAVIDADE = -800f; // pixels por segundo²
    private static final float FORCA_PULO = 400f; // impulso inicial do pulo
    private static final float CHAO_Y = 20f; // altura do chão
    private boolean noChao = true;
    private boolean agachado = false;
    private static final int ALTURA_NORMAL = 64;
    private static final int ALTURA_AGACHADO = 32;
    public final Texture imagemGatoAgachado = new Texture("gatoAgachado.png"); // crie/use sprite adequada

    public void movimentacaoPlayer() {
        float delta = Gdx.graphics.getDeltaTime();

        // Movimento horizontal
        if (Gdx.input.isKeyPressed(Keys.LEFT) || Gdx.input.isKeyPressed(Keys.A)) {
            imagemGatoatual = imagemGatoTras;
            x -= 200 * delta;
        }
        if (Gdx.input.isKeyPressed(Keys.RIGHT) || Gdx.input.isKeyPressed(Keys.D)) {
            imagemGatoatual = imagemGatoFrente;
            x += 200 * delta;
        }

        // Pulo — só pode pular se estiver no chão
        if ((Gdx.input.isKeyJustPressed(Keys.UP) || Gdx.input.isKeyJustPressed(Keys.W)) && noChao) {
            velocidadeY = FORCA_PULO;
            noChao = false;
        }

        // Aplica gravidade
        velocidadeY += GRAVIDADE * delta;
        y += velocidadeY * delta;

        // Colisão com o chão
        if (y <= CHAO_Y) {
            y = CHAO_Y;
            velocidadeY = 0f;
            noChao = true;
        }

        if (Gdx.input.isKeyPressed(Keys.DOWN) || Gdx.input.isKeyPressed(Keys.S)) {
            if (!agachado && noChao) { // só agacha se estiver no chão
                agachado = true;
                setHeight(ALTURA_AGACHADO);
                imagemGatoatual = imagemGatoAgachado;
            }
        } else {
            if (agachado) {
                agachado = false;
                setHeight(ALTURA_NORMAL);
                imagemGatoatual = imagemGatoFrente;
            }
        }
    }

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
        // largura do mapa
        // if (x > 4153 - 64) {
        // x = 4153 - 64;
        // }
    }

    public void fechaimagem() {
        imagemGatoatual.dispose();
    }

    public void setImagem(Texture imgAtual) {
        imagemGatoatual = imgAtual;
    }

}
