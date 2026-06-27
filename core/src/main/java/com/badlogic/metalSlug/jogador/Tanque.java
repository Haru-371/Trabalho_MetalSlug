package com.badlogic.metalSlug.jogador;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;

public class Tanque extends Rectangle {

    // ── Textura ───────────────────
    private final Texture texturaFrente;
    private final Texture texturaAtras;

    // ── Física ───────────────────────────────────────────────────────
    private float velocidadeY = 0f;
    private static final float GRAVIDADE = -800f;
    private static final float CHAO_Y = 20f;
    private boolean noChao = true;

    // ── Movimento ────────────────────────────────────────────────────
    private static final float VEL_TANQUE = 120f;
    private boolean olhandoDireita = true;

    // ── Tiros do canhão ──────────────────────────────────────────────
    private final Array<TiroCanhao> tiros = new Array<>();
    private static final float VEL_TIRO = 600f;
    private static final float COOLDOWN = 1.0f; // 1 tiro por segundo
    private float tempoCooldown = 0f;

    // ── Estado ───────────────────────────────────────────────────────
    private boolean ocupado = false; // true = jogador está dentro

    // ── Construtor ───────────────────────────────────────────────────
    public Tanque(float x, float y) {
        set(x, y, 96, 48); // largura 96, altura 48
        texturaFrente = new Texture(Gdx.files.internal("tanque_frente.png"));
        texturaAtras = new Texture(Gdx.files.internal("tanque_tras.png"));
    }

    // ── Update (chamado só quando ocupado) ───────────────────────────
    public void atualizar(float delta) {
        if (!ocupado)
            return;

        trataMovimento(delta);
        aplicaGravidade(delta);
        trataTiro(delta);
        atualizaTiros(delta);
    }

    private void trataMovimento(float delta) {
        if (Gdx.input.isKeyPressed(Keys.LEFT) || Gdx.input.isKeyPressed(Keys.A)) {
            olhandoDireita = false;
            x -= VEL_TANQUE * delta;
        }
        if (Gdx.input.isKeyPressed(Keys.RIGHT) || Gdx.input.isKeyPressed(Keys.D)) {
            olhandoDireita = true;
            x += VEL_TANQUE * delta;
        }
        if (x < 0)
            x = 0;
    }

    private void aplicaGravidade(float delta) {
        velocidadeY += GRAVIDADE * delta;
        y += velocidadeY * delta;
        if (y <= CHAO_Y) { // fallback caso não haja barreira
            y = CHAO_Y;
            velocidadeY = 0f;
            noChao = true;
        }
    }

    public void checarColisoes(Array<Rectangle> barreiras) {
        if (velocidadeY <= 0) {
            noChao = false;
        }
        for (Rectangle barreira : barreiras) {
            if (this.overlaps(barreira)) {
                if (velocidadeY <= 0
                        && (y + velocidadeY * Gdx.graphics.getDeltaTime() <= barreira.y + barreira.height)) {
                    y = barreira.y + barreira.height;
                    velocidadeY = 0f;
                    noChao = true;
                    break;
                }
            }
        }
    }

    private void trataTiro(float delta) {
        tempoCooldown -= delta;
        if (Gdx.input.isKeyJustPressed(Keys.L) && tempoCooldown <= 0f) {
            float velX = olhandoDireita ? VEL_TIRO : -VEL_TIRO;
            float tiroX = olhandoDireita ? x + width : x - 20;
            float tiroY = y + height * 0.6f; // altura do cano
            tiros.add(new TiroCanhao(tiroX, tiroY, velX));
            tempoCooldown = COOLDOWN;
        }
    }

    private void atualizaTiros(float delta) {
        for (int i = tiros.size - 1; i >= 0; i--) {
            tiros.get(i).atualizar(delta);
            float tx = tiros.get(i).x;
            if (tx > 8000 || tx < -200) {
                tiros.get(i).dispose();
                tiros.removeIndex(i);
            }
        }
    }

    // ── Desenho ──────────────────────────────────────────────────────
    public void desenhar(SpriteBatch batch) {
        Texture texAtual = olhandoDireita ? texturaFrente : texturaAtras;
        batch.draw(texAtual, x, y, width, height);

        for (TiroCanhao t : tiros) {
            batch.draw(t.textura, t.x, t.y, t.width, t.height);
        }
    }

    // ── Indicador "aperte E" quando player está perto ────────────────
    public boolean playerPerto(Rectangle player) {
        float distancia = Math.abs((player.x + player.width / 2f) - (x + width / 2f));
        return distancia < 80f && !ocupado;
    }

    // ── Posição do player em cima do tanque ──────────────────────────
    public float getPlayerX() {
        return x + width / 2f - 32;
    }

    public float getPlayerY() {
        return y + height;
    }

    // ── Getters / Setters ────────────────────────────────────────────
    public boolean isOcupado() {
        return ocupado;
    }

    public void setOcupado(boolean o) {
        ocupado = o;
    }

    public boolean isOlhandoDireita() {
        return olhandoDireita;
    }

    public Array<TiroCanhao> getTiros() {
        return tiros;
    }

    public void dispose() {
        texturaFrente.dispose();
        texturaAtras.dispose();
        for (TiroCanhao t : tiros)
            t.dispose();
    }
}