package com.badlogic.metalSlug.objetos.player;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.metalSlug.objetos.GameObject;
import com.badlogic.metalSlug.objetos.tiros.TiroPlayer;
import com.badlogic.metalSlug.texturas.AnimacaoMarco;

public class Player extends GameObject{
    private int vidas;
    private int pontos;

    // ── Texturas ──────────────────────────────────────────────────
    private final AnimacaoMarco animacao;

    private String estadoAnterior = "";
    // ── Flash de tiro ────────────────────────────────────────────
    private boolean atirando = false;
    private float tempoAtirando = 0f;
    private static final float DURACAO_FLASH = 0.3f;

    // ── Física ───────────────────────────────────────────────────
    private float velocidadeY = 0f;
    private static final float GRAVIDADE = -800f;
    private static final float FORCA_PULO = 550f;

    private boolean noChao = true;
    private boolean agachado = false;
    private boolean mirandoCima = false;
    private boolean movendo = false;

    private static final int ALTURA_NORMAL = 64;
    private static final int ALTURA_AGACHADO = 40;

    // ── Direção ──────────────────────────────────────────────────
    private boolean olhandoDireita = true;

    // ── Tiros ────────────────────────────────────────────────────
    private final Array<TiroPlayer> tiros = new Array<>();
    private static final float VELOCIDADE_TIRO = 500f;

    // ── Tanque ───────────────────────────────────────────────────
    private boolean dentroDoTanque = false;

    // ── Construtor ───────────────────────────────────────────────
    public Player(int x, int y, int w, int h) {
        hitbox = new Rectangle(x, y, w, h);
        vidas = 5;
        pontos = 0;
        animacao = new AnimacaoMarco();
    }

    // ── Update principal ─────────────────────────────────────────
    public void atualiza(float delta, Player player) {

        if (dentroDoTanque)
            return;

        float deltalocal = Gdx.graphics.getDeltaTime();
        trataMovimentoHorizontal(deltalocal);
        trataAgachar();
        trataPulo();
        aplicaGravidade(deltalocal);
        trataDisparo(deltalocal);
        atualizaTextura(deltalocal); // sempre por último
    }

    private void trataMovimentoHorizontal(float delta) {
        float vel = agachado ? 80f : 400f;
        movendo = false;

        if (Gdx.input.isKeyPressed(Keys.LEFT) || Gdx.input.isKeyPressed(Keys.A)) {
            olhandoDireita = false;
            hitbox.x -= vel * delta;
            movendo = true;
        }
        if (Gdx.input.isKeyPressed(Keys.RIGHT) || Gdx.input.isKeyPressed(Keys.D)) {
            olhandoDireita = true;
            hitbox.x += vel * delta;
            movendo = true;
        }
    }

    private void trataAgachar() {
        boolean querAgachar = Gdx.input.isKeyPressed(Keys.DOWN)
                || Gdx.input.isKeyPressed(Keys.S);
        if (querAgachar && !agachado && noChao) {
            agachado = true;
            getHitbox().setHeight(ALTURA_AGACHADO);
        } else if (!querAgachar && agachado) {
            agachado = false;
            getHitbox().setHeight(ALTURA_NORMAL);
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
        getHitbox().y += velocidadeY * delta;
        if (getHitbox().y < -100) {
            getHitbox().y = 300;
            velocidadeY = 0;
        }
    }

    private void trataDisparo(float delta) {
        mirandoCima = Gdx.input.isKeyPressed(Keys.UP) || Gdx.input.isKeyPressed(Keys.W);
        boolean diagonal = mirandoCima && movendo;

        // Conta down do flash
        if (atirando) {
            tempoAtirando -= delta;
            if (tempoAtirando <= 0)
                atirando = false;
        }

        if (Gdx.input.isKeyJustPressed(Keys.L)) {
            atirando = true;
            tempoAtirando = DURACAO_FLASH;

            float velX, velY, tiroX, tiroY;

            if (diagonal) {
                // 45 graus
                float d = VELOCIDADE_TIRO * 0.707f;
                velX = olhandoDireita ? d : -d;
                velY = d;
                tiroX = olhandoDireita ? hitbox.x + hitbox.getWidth() : hitbox.x - 16;
                tiroY = hitbox.y + hitbox.getHeight() * 0.75f;
            } else if (mirandoCima) {
                velX = 0f;
                velY = VELOCIDADE_TIRO;
                tiroX = hitbox.x + hitbox.getWidth() / 2f - 8;
                tiroY = hitbox.y + hitbox.getHeight();
            } else {
                velX = olhandoDireita ? VELOCIDADE_TIRO : -VELOCIDADE_TIRO;
                velY = 0f;
                tiroX = olhandoDireita ? hitbox.x + hitbox.getWidth() : hitbox.x - 16;
                tiroY = hitbox.y + hitbox.getHeight() / 2f;
            }
            tiros.add(new TiroPlayer(tiroX, tiroY, velX, velY));
        }

        for (int i = tiros.size - 1; i >= 0; i--) {
            tiros.get(i).atualiza(delta, this);
            float tx = tiros.get(i).getHitbox().x;
            float ty = tiros.get(i).getHitbox().y;
            if (tx > 8000 || tx < -200 || ty > 2000 || ty < -100) {
                tiros.get(i).dispose();
                tiros.removeIndex(i);
            }
        }
    }

    // ── Lógica de qual textura mostrar ───────────────────────────

    private void atualizaTextura(float delta) {
        String estadoAtual;

        // Identifica o estado atual
        if (atirando) {
            estadoAtual = "ATIRANDO";
        } else if (atirando && mirandoCima) {
            estadoAtual = "ATIRANDO_CIMA";
        } else if (!noChao) {
            estadoAtual = "PULANDO";
        } else if (movendo) {
            estadoAtual = "ANDANDO";
        } else {
            estadoAtual = "PARADO";
        }

        // SE O ESTADO MUDOU, RESETA O TEMPO DA ANIMAÇÃO!
        if (!estadoAtual.equals(estadoAnterior)) {
            animacao.resetTempo();
            estadoAnterior = estadoAtual;
        }

        // Aplica a animação baseada no estado verificado
        switch (estadoAtual) {
            case "PULANDO":
                animacao.pular();
                break;
            case "ATIRANDO_CIMA":
                animacao.atirarCima();
                break;
            case "ATIRANDO":
                animacao.atirar();
                break;
            case "ANDANDO":
                animacao.andar();
                break;
            default:
                animacao.parado();
                break;
        }
    }

    // ── Desenho ──────────────────────────────────────────────────
    public void desenha(SpriteBatch batch) {

        if (dentroDoTanque)
            return;

        TextureRegion pernas = animacao.getPernas();
        TextureRegion tronco = animacao.getTronco();

        if (olhandoDireita) {
            // Se estiver olhando para a direita, garante que NENHUM dos dois está espelhado
            if (pernas.isFlipX())
                pernas.flip(true, false);
            if (tronco.isFlipX())
                tronco.flip(true, false);

        } else {
            // Se estiver olhando para a esquerda, garante que AMBOS estão espelhados
            if (!pernas.isFlipX())
                pernas.flip(true, false);
            if (!tronco.isFlipX())
                tronco.flip(true, false);
        }

        batch.draw(pernas, hitbox.x, hitbox.y - 20, hitbox.width, hitbox.height);
        batch.draw(tronco, hitbox.x, hitbox.y + 20, hitbox.width, hitbox.height);

        desenhaTiros(batch);
    }

    public void desenhaTiros(SpriteBatch batch) {
        for (TiroPlayer t : tiros) {
            t.desenha(batch);
        }
    }

    // ── Tanque ───────────────────────────────────────────────────
    public void entrarNoTanque(Tanque tanque) {
        dentroDoTanque = true;
        tanque.setOcupado(true);
        hitbox.x = tanque.getPlayerX();
        hitbox.y = tanque.getPlayerY();
    }

    public void sairDoTanque(Tanque tanque) {
        dentroDoTanque = false;
        tanque.setOcupado(false);
        hitbox.x = tanque.getHitbox().x + tanque.getHitbox().width / 2f - hitbox.getWidth() / 2f;
        hitbox.y = tanque.getHitbox().y + tanque.getHitbox().height + 2;
        velocidadeY = 0f;
        noChao = false;
    }

    // ── Utilitários ──────────────────────────────────────────────
    public void limite() {
        if (hitbox.x < 0)
            hitbox.x = 0;
        float escala = 1950 * 3.57f;
        if (hitbox.x > escala)
            hitbox.x = escala;
    }

    public void checarColisoes(Array<Rectangle> barreiras) {
        if (velocidadeY <= 0)
            noChao = false;

        for (Rectangle barreira : barreiras) {
            if (hitbox.overlaps(barreira)) {
                if (velocidadeY <= 0
                        && (hitbox.y + velocidadeY * Gdx.graphics.getDeltaTime() <= barreira.y + barreira.height)) {
                    hitbox.y = barreira.y + barreira.height;
                    velocidadeY = 0f;
                    noChao = true;
                    break;
                }
            }
        }

    }

    public void dispose() {
        animacao.dispose();
        for (TiroPlayer t : tiros)
            t.dispose();
    }

    public boolean isDentroDoTanque() {
        return dentroDoTanque;
    }

    public Array<TiroPlayer> getTiros() {
        return tiros;
    }

    public boolean isNoChao() {
        return noChao;
    }

    public boolean isAgachado() {
        return agachado;
    }

    public boolean isOlhandoDireita() {
        return olhandoDireita;
    }

    public int getVidas() {
        return vidas;
    }

    public int getPontos() {
        return pontos;
    }

    public void setVidas(int vidas) {
        this.vidas = vidas;
    }

    public void setPontos(int pontos) {
        this.pontos = pontos;
    }


}