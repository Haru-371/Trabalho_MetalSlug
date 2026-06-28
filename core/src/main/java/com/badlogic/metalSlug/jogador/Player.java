package com.badlogic.metalSlug.jogador;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;

public class Player extends Rectangle {
    private int vidas;
    private int pontos;

    // ── Texturas ──────────────────────────────────────────────────
    private final Texture texAndando;         // frente1.png
    private final Texture texAtirandoFrente;  // atirando1.png
    private final Texture texAtirandoCima;    // atirando2.png
    private final Texture texAgachado;        // agachado.png
    private Texture texAtual;

    // ── Flash de tiro ────────────────────────────────────────────
    private boolean atirando = false;
    private float tempoAtirando = 0f;
    private static final float DURACAO_FLASH = 0.3f;

    // ── Física ───────────────────────────────────────────────────
    private float velocidadeY = 0f;
    private static final float GRAVIDADE = -800f;
    private static final float FORCA_PULO = 550f;
    private static final float CHAO_Y = 20f;

    private boolean noChao = true;
    private boolean agachado = false;
    private boolean mirandoCima = false;
    private boolean movendo = false;

    private static final int ALTURA_NORMAL   = 64;
    private static final int ALTURA_AGACHADO = 40;

    // ── Direção ──────────────────────────────────────────────────
    private boolean olhandoDireita = true;

    // ── Tiros ────────────────────────────────────────────────────
    private final Array<Tiro> tiros = new Array<>();
    private static final float VELOCIDADE_TIRO = 500f;

    // ── Tanque ───────────────────────────────────────────────────
    private boolean dentroDoTanque = false;

    // ── Construtor ───────────────────────────────────────────────
    public Player(int x, int y, int w, int h) {
        setX(x); setY(y); setWidth(w); setHeight(h);
        vidas  = 5;
        pontos = 0;

        texAndando        = new Texture("frente1.png");
        texAtirandoFrente = new Texture("atirando1.png");
        texAtirandoCima   = new Texture("atirando2.png");
        texAgachado       = new Texture("agachado.png");
        texAtual          = texAndando;
    }

    // ── Update principal ─────────────────────────────────────────
    public void movimentacaoPlayer() {
        if (dentroDoTanque) return;

        float delta = Gdx.graphics.getDeltaTime();
        trataMovimentoHorizontal(delta);
        trataAgachar();
        trataPulo();
        aplicaGravidade(delta);
        trataDisparo(delta);
        atualizaTextura(delta);   // sempre por último
    }

    private void trataMovimentoHorizontal(float delta) {
        float vel = agachado ? 80f : 200f;
        movendo = false;

        if (Gdx.input.isKeyPressed(Keys.LEFT) || Gdx.input.isKeyPressed(Keys.A)) {
            olhandoDireita = false;
            x -= vel * delta;
            movendo = true;
        }
        if (Gdx.input.isKeyPressed(Keys.RIGHT) || Gdx.input.isKeyPressed(Keys.D)) {
            olhandoDireita = true;
            x += vel * delta;
            movendo = true;
        }
    }

    private void trataAgachar() {
        boolean querAgachar = Gdx.input.isKeyPressed(Keys.DOWN)
                || Gdx.input.isKeyPressed(Keys.S);
        if (querAgachar && !agachado && noChao) {
            agachado = true;
            setHeight(ALTURA_AGACHADO);
        } else if (!querAgachar && agachado) {
            agachado = false;
            setHeight(ALTURA_NORMAL);
        }
    }

    private void trataPulo() {
        boolean querPular = Gdx.input.isKeyJustPressed(Keys.SPACE);
        if (querPular && noChao && !agachado) {
            velocidadeY = FORCA_PULO;
            noChao = false;
        }
    }

    private void aplicaGravidade(float delta) {
        velocidadeY += GRAVIDADE * delta;
        y += velocidadeY * delta;
        if (y < -100) {
            y = 300;
            velocidadeY = 0;
        }
    }

    private void trataDisparo(float delta) {
        mirandoCima = Gdx.input.isKeyPressed(Keys.UP) || Gdx.input.isKeyPressed(Keys.W);
        boolean diagonal = mirandoCima && movendo;

        // Conta down do flash
        if (atirando) {
            tempoAtirando -= delta;
            if (tempoAtirando <= 0) atirando = false;
        }

        if (Gdx.input.isKeyJustPressed(Keys.L)) {
            atirando      = true;
            tempoAtirando = DURACAO_FLASH;

            float velX, velY, tiroX, tiroY;

            if (diagonal) {
                // 45 graus
                float d = VELOCIDADE_TIRO * 0.707f;
                velX  = olhandoDireita ? d : -d;
                velY  = d;
                tiroX = olhandoDireita ? x + getWidth() : x - 16;
                tiroY = y + getHeight() * 0.75f;
            } else if (mirandoCima) {
                velX  = 0f;
                velY  = VELOCIDADE_TIRO;
                tiroX = x + getWidth() / 2f - 8;
                tiroY = y + getHeight();
            } else {
                velX  = olhandoDireita ? VELOCIDADE_TIRO : -VELOCIDADE_TIRO;
                velY  = 0f;
                tiroX = olhandoDireita ? x + getWidth() : x - 16;
                tiroY = y + getHeight() / 2f;
            }
            tiros.add(new Tiro(tiroX, tiroY, velX, velY));
        }

        for (int i = tiros.size - 1; i >= 0; i--) {
            tiros.get(i).atualizar(delta);
            float tx = tiros.get(i).x;
            float ty = tiros.get(i).y;
            if (tx > 8000 || tx < -200 || ty > 2000 || ty < -100) {
                tiros.get(i).dispose();
                tiros.removeIndex(i);
            }
        }
    }

    // ── Lógica de qual textura mostrar ───────────────────────────
    private void atualizaTextura(float delta) {
        if (agachado) {
            texAtual = texAgachado;
        } else if (atirando && mirandoCima) {
            texAtual = texAtirandoCima;
        } else if (atirando) {
            texAtual = texAtirandoFrente;
        } else {
            texAtual = texAndando; // parado ou andando
        }
    }

    // ── Desenho ──────────────────────────────────────────────────
    public void desenhaGato(SpriteBatch batch) {
        if (dentroDoTanque) return;

        if (olhandoDireita) {
            batch.draw(texAtual, x, y, getWidth(), getHeight());
        } else {
            // Espelha horizontalmente
            batch.draw(texAtual, x + getWidth(), y, -getWidth(), getHeight());
        }
    }

    public void desenhaTiros(SpriteBatch batch) {
        for (Tiro t : tiros) {
            batch.draw(t.textura, t.x, t.y, t.width, t.height);
        }
    }

    // ── Tanque ───────────────────────────────────────────────────
    public void entrarNoTanque(Tanque tanque) {
        dentroDoTanque = true;
        tanque.setOcupado(true);
        x = tanque.getPlayerX();
        y = tanque.getPlayerY();
    }

    public void sairDoTanque(Tanque tanque) {
        dentroDoTanque = false;
        tanque.setOcupado(false);
        x = tanque.x + tanque.width / 2f - getWidth() / 2f;
        y = tanque.y + tanque.height + 2;
        velocidadeY = 0f;
        noChao = false;
    }

    // ── Utilitários ──────────────────────────────────────────────
    public void limite() {
        if (x < 0) x = 0;
        float escala = 1950 * 3.57f;
        if (x > escala) x = escala;
    }

    public void checarColisoes(Array<Rectangle> barreiras) {
        if (velocidadeY <= 0) noChao = false;

        for (Rectangle barreira : barreiras) {
            if (this.overlaps(barreira)) {
                if (velocidadeY <= 0 && (y + velocidadeY * Gdx.graphics.getDeltaTime() <= barreira.y + barreira.height)) {
                    y = barreira.y + barreira.height;
                    velocidadeY = 0f;
                    noChao = true;
                    break;
                }
            }
        }
        
    }

    public void fechaimagem() {
        texAndando.dispose();
        texAtirandoFrente.dispose();
        texAtirandoCima.dispose();
        texAgachado.dispose();
        for (Tiro t : tiros) t.dispose();
    }

    public boolean isDentroDoTanque() { return dentroDoTanque; }
    public Array<Tiro> getTiros()     { return tiros; }
    public boolean isNoChao()         { return noChao; }
    public boolean isAgachado()       { return agachado; }
    public boolean isOlhandoDireita() { return olhandoDireita; }
    public int getVidas()             { return vidas; }
    public int getPontos()            { return pontos; }



    public void setVidas(int vidas)   { this.vidas = vidas; }
    public void setPontos(int pontos) { this.pontos = pontos; }
}