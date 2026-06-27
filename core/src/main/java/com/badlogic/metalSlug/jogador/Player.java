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
    private final Texture imagemFrente = new Texture("gatoFrente.png");
    private final Texture imagemTras = new Texture("gatoTras.png");
    private Texture imagemAtual;

    // ── Física ───────────────────────────────────────────────────────
    private float velocidadeY = 0f;
    private static final float GRAVIDADE = -800f;
    private static final float FORCA_PULO = 550f;
    private static final float CHAO_Y = 20f;

    private boolean noChao = true;
    private boolean agachado = false;
    private boolean mirandoCima = false;

    private static final int ALTURA_NORMAL = 64;
    private static final int ALTURA_AGACHADO = 40;

    // ── Direção ──────────────────────────────────────────────────────
    private boolean olhandoDireita = true;

    // ── Tiros do player ──────────────────────────────────────────────
    private final Array<Tiro> tiros = new Array<>();
    private static final float VELOCIDADE_TIRO = 500f;

    // ── Estado tanque ────────────────────────────────────────────────
    private boolean dentroDoTanque = false;

    // ── Construtor ───────────────────────────────────────────────────
    public Player(int x, int y, int w, int h) {
        setX(x); setY(y); setWidth(w); setHeight(h);
        imagemAtual = imagemFrente;
        vidas=5;
        pontos =0;
    }

    // ── Update principal ─────────────────────────────────────────────
    public void movimentacaoPlayer() {
        if (dentroDoTanque)
            return; // controle passa para o Tanque

        float delta = Gdx.graphics.getDeltaTime();
        trataMovimentoHorizontal(delta);
        trataAgachar();
        trataPulo();
        aplicaGravidade(delta);
        trataDisparo(delta);
    }

    private void trataMovimentoHorizontal(float delta) {
        float vel = agachado ? 80f : 200f;
        if (Gdx.input.isKeyPressed(Keys.LEFT) || Gdx.input.isKeyPressed(Keys.A)) {
            olhandoDireita = false;
            x -= vel * delta;
        }
        if (Gdx.input.isKeyPressed(Keys.RIGHT) || Gdx.input.isKeyPressed(Keys.D)) {
            olhandoDireita = true;
            x += vel * delta;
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
        if(y<-100){
            y=300; //ele vai subir bastante se o gato cair od telhado
            velocidadeY = 0;
        }
    }
    

private void trataDisparo(float delta) {
    // Detecta se está mirando pra cima
    mirandoCima = Gdx.input.isKeyPressed(Keys.UP) || Gdx.input.isKeyPressed(Keys.W);

    if (Gdx.input.isKeyJustPressed(Keys.L)) {
        float velX, velY, tiroX, tiroY;

        if (mirandoCima) {
            // Tiro reto pra cima
            velX  = 0f;
            velY  = VELOCIDADE_TIRO;
            tiroX = x + getWidth() / 2f - 8;   // centralizado
            tiroY = y + getHeight();             // saindo do topo
        } else {
            // Tiro horizontal normal
            velX  = olhandoDireita ? VELOCIDADE_TIRO : -VELOCIDADE_TIRO;
            velY  = 0f;
            tiroX = olhandoDireita ? x + getWidth() : x - 16;
            tiroY = y + getHeight() / 2f;
        }
        tiros.add(new Tiro(tiroX, tiroY, velX, velY));
    }

    // Remoção de tiros fora da tela (adicione verificação vertical)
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
    // ── Desenho ──────────────────────────────────────────────────────
    public void desenhaGato(SpriteBatch batch) {
        if (dentroDoTanque) return;   // não desenha o gato quando está no tanque
        batch.draw(imagemAtual, x, y, getWidth(), getHeight());
    }

    public void desenhaTiros(SpriteBatch batch) {
        for (Tiro t : tiros) {
            batch.draw(t.textura, t.x, t.y, t.width, t.height);
        }
    }

    // ── Entrar / Sair do tanque ──────────────────────────────────────
    public void entrarNoTanque(Tanque tanque) {
        dentroDoTanque = true;
        tanque.setOcupado(true);
        // Esconde o player dentro do tanque
        x = tanque.getPlayerX();
        y = tanque.getPlayerY();
    }

    public void sairDoTanque(Tanque tanque) {
        dentroDoTanque = false;
        tanque.setOcupado(false);
        // Aparece em cima do tanque
        x = tanque.x + tanque.width / 2f - getWidth() / 2f;
        y = tanque.y + tanque.height + 2;
        velocidadeY = 0f;
        noChao = false;
    }

    // ── Utilitários ──────────────────────────────────────────────────
    public void limite() {
        if (x < 0)
            x = 0;
        float escala = 1950*3.57f;
        if(x > escala)
            x = escala;
    }

    public boolean isDentroDoTanque() {
        return dentroDoTanque;
    }

    public Array<Tiro> getTiros() {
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

    public void fechaimagem() {
        imagemFrente.dispose();
        imagemTras.dispose();
        for (Tiro t : tiros) t.dispose();
    }
    public void checarColisoes(Array<Rectangle> barreiras) {
        if (velocidadeY <= 0) { 
            noChao = false; 
        }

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

    public int getVidas() {
        return vidas;
    }

    public int getPontos() {
        return pontos;
    }
    
    public void setPontos(int pontos) {
        this.pontos = pontos;
    }
}