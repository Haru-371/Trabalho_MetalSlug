package com.badlogic.metalSlug.inimigo;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.metalSlug.jogador.Player;

public class boss extends Rectangle {
    private int vida;
    private TexturaBoss texturas;
    private TextureRegion texturaCorpo;
    private TextureRegion texturaHelice;
    private boolean estaVivo;

    private TexturaExplosao esplosao;
    private float tempoAcao = 0;
    private boolean morreu = false;
    private boolean removido = false;

    private GerenciaTiro tiros;

    public boss(int x, int y, int w, int h) {
        vida = 30;
        texturas = new TexturaBoss();
        esplosao = new TexturaExplosao();
        texturaCorpo = texturas.getAnimacaoHelicoptero().getKeyFrame(0, estaVivo);
        texturaHelice = texturas.getAnimacaoHelices().getKeyFrame(0, estaVivo);
        setX(x);
        setY(y);
        setWidth(texturaCorpo.getRegionWidth() * 1.5f);
        setHeight(texturaCorpo.getRegionHeight() * 1.5f);
        estaVivo = true;
        tiros = new GerenciaTiro(this);
    }

    

    public void desenha(SpriteBatch batch) {
        if (removido) {
            return;
        }

        batch.draw(texturaCorpo, x, y, texturaCorpo.getRegionWidth() * 1.5f, texturaCorpo.getRegionHeight() * 1.5f);

        if (estaVivo) {
            batch.draw(texturaHelice, x, y + texturaCorpo.getRegionHeight() * 1.5f - 20,
                    texturaHelice.getRegionWidth() * 1.5f, texturaHelice.getRegionHeight() * 1.5f);
        }

        tiros.desenha(batch);
        
    }

    public void atualiza(SpriteBatch batch, Player player) {
        if (!estaVivo) {
            if (!morreu) {
                tempoAcao = 0;
                morreu = true;
            }
            texturaCorpo = esplosao.getAnimacao().getKeyFrame(tempoAcao, false);
            if (esplosao.getAnimacao().isAnimationFinished(tempoAcao)) {
                removido = true;
            }
        } else {
            if (y <= 500) {
                if (x + getWidth() / 2 < player.x) {
                    x++;
                }
                if (x + getWidth() / 2 > player.x) {
                    x--;
                }
            }

            texturaCorpo = texturas.getAnimacaoHelicoptero().getKeyFrame(tempoAcao, true);
            texturaHelice = texturas.getAnimacaoHelices().getKeyFrame(tempoAcao, true);

        }

        tempoAcao += Gdx.graphics.getDeltaTime();

        tiros.atualiza(this);
    }

    public void dispose() {
        texturas.fechaTextura();

        dispose();

    }

    public void recebeDano() {
        if (vida > 0) {
            vida--;
        } else {
            estaVivo = false;
        }
    }

    public void soltarBomba(Player player) {
        tiros.soltarBomba(player, this);
    }

    public void aparecer() {
        if (y > 500) {
            y -= 1;
        }
    }



    public boolean getEstaVivo() {
        return estaVivo;
    }

    

}
