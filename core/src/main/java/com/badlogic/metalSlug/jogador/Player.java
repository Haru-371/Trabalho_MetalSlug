package com.badlogic.metalSlug.jogador;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;

public class Player extends Rectangle {

    // ── Texturas ────────────────────────────────────────────────────
    public final Texture imagemGatoFrente = new Texture("gatoFrente.png");
    public final Texture imagemGatoTras   = new Texture("gatoTras.png");
    public Texture imagemGatoatual;

    // ── Física ──────────────────────────────────────────────────────
    private float velocidadeY     = 0f;
    private static final float GRAVIDADE    = -800f;  // pixels/s²
    private static final float FORCA_PULO  = 400f;   // impulso do pulo
    private static final float CHAO_Y      = 20f;    // altura do chão

    private boolean noChao   = true;
    private boolean agachado = false;

    private static final int ALTURA_NORMAL   = 64;
    private static final int ALTURA_AGACHADO = 32;

    // ── Direção ─────────────────────────────────────────────────────
    private boolean olhandoDireita = true;

    // ── Tiros ───────────────────────────────────────────────────────
    private final Array<Tiro> tiros = new Array<>();
    private static final float VELOCIDADE_TIRO = 500f;
    private final ShapeRenderer srTiro = new ShapeRenderer();

    // ── Construtor ──────────────────────────────────────────────────
    public Player(int x, int y, int w, int h) {
        setX(x);
        setY(y);
        setWidth(w);
        setHeight(h);
        imagemGatoatual = imagemGatoFrente;
    }

    // ── Movimentação principal (chamada em cada frame) ───────────────
    public void movimentacaoPlayer() {
        float delta = Gdx.graphics.getDeltaTime();

        trataMovimentoHorizontal(delta);
        trataAgachar();
        trataPulo();
        aplicaGravidade(delta);
        trataDisparo(delta);
        limite();
    }

    // ── Movimento horizontal ─────────────────────────────────────────
    private void trataMovimentoHorizontal(float delta) {
        float velocidade = agachado ? 100f : 200f; // mais lento ao agachar

        if (Gdx.input.isKeyPressed(Keys.LEFT) || Gdx.input.isKeyPressed(Keys.A)) {
            imagemGatoatual = imagemGatoTras;
            olhandoDireita  = false;
            x -= velocidade * delta;
        }

        if (Gdx.input.isKeyPressed(Keys.RIGHT) || Gdx.input.isKeyPressed(Keys.D)) {
            imagemGatoatual = agachado ? imagemGatoFrente : imagemGatoFrente;
            olhandoDireita  = true;
            x += velocidade * delta;
        }
    }

    // ── Agachar ──────────────────────────────────────────────────────
    private void trataAgachar() {
        boolean querAgachar = Gdx.input.isKeyPressed(Keys.DOWN)
                           || Gdx.input.isKeyPressed(Keys.S);

        if (querAgachar && !agachado && noChao) {
            agachado = true;
            setHeight(ALTURA_AGACHADO);
            // Se tiver sprite agachado, troque aqui:
            // imagemGatoatual = imagemGatoAgachado;
        }

        if (!querAgachar && agachado) {
            agachado = false;
            setHeight(ALTURA_NORMAL);
            imagemGatoatual = olhandoDireita ? imagemGatoFrente : imagemGatoTras;
        }
    }

    // ── Pulo ─────────────────────────────────────────────────────────
    private void trataPulo() {
        boolean querPular = Gdx.input.isKeyJustPressed(Keys.UP)
                         || Gdx.input.isKeyJustPressed(Keys.W);

        // Só pula se estiver no chão e não agachado
        if (querPular && noChao && !agachado) {
            velocidadeY = FORCA_PULO;
            noChao      = false;
        }
    }

    // ── Gravidade ────────────────────────────────────────────────────
    private void aplicaGravidade(float delta) {
        velocidadeY += GRAVIDADE * delta;
        y           += velocidadeY * delta;

        // Colisão com o chão
        if (y <= CHAO_Y) {
            y           = CHAO_Y;
            velocidadeY = 0f;
            noChao      = true;
        }
    }

    // ── Disparo ──────────────────────────────────────────────────────
    private void trataDisparo(float delta) {
        // Cria tiro ao pressionar Espaço
        if (Gdx.input.isKeyJustPressed(Keys.SPACE)) {
            float velX  = olhandoDireita ? VELOCIDADE_TIRO : -VELOCIDADE_TIRO;
            float tiroX = olhandoDireita ? x + getWidth() : x - 10;
            float tiroY = y + getHeight() / 2f - 2.5f; // centralizado na altura do player
            tiros.add(new Tiro(tiroX, tiroY, velX));
        }

        // Atualiza posição dos tiros e remove os que saíram da tela
        for (int i = tiros.size - 1; i >= 0; i--) {
            tiros.get(i).atualizar(delta);
            if (tiros.get(i).x > 6000 || tiros.get(i).x < -200) {
                tiros.removeIndex(i);
            }
        }
    }

    // ── Limite de mapa ───────────────────────────────────────────────
    public void limite() {
        if (x < 0) x = 0;
        // if (x > 4153 - 64) x = 4153 - 64;
    }

    // ── Desenho ──────────────────────────────────────────────────────
    public void desenhaGato(SpriteBatch batch) {
        // Passa width/height para respeitar a hitbox agachada
        batch.draw(imagemGatoatual, x, y, getWidth(), getHeight());
    }

    public void desenhaTiros(ShapeRenderer sr) {
        sr.begin(ShapeRenderer.ShapeType.Filled);
        sr.setColor(Color.YELLOW);
        for (Tiro t : tiros) {
            sr.rect(t.x, t.y, t.width, t.height);
        }
        sr.end();
    }

    // ── Getters úteis para Jogo.java ─────────────────────────────────
    public Array<Tiro> getTiros()    { return tiros; }
    public boolean isNoChao()        { return noChao; }
    public boolean isAgachado()      { return agachado; }
    public boolean isOlhandoDireita(){ return olhandoDireita; }

    // ── Dispose ──────────────────────────────────────────────────────
    public void fechaimagem() {
        imagemGatoFrente.dispose();
        imagemGatoTras.dispose();
        srTiro.dispose();
        // imagemGatoAgachado.dispose(); // descomente se criar sprite
    }

    public void setImagem(Texture imgAtual) {
        imagemGatoatual = imgAtual;
    }
}
