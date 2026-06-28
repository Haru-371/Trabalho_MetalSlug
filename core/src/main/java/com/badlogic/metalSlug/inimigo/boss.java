package com.badlogic.metalSlug.inimigo;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.metalSlug.inimigo.texturas.TexturaBoss;
import com.badlogic.metalSlug.inimigo.texturas.TexturaExplosao;
import com.badlogic.metalSlug.jogador.Player;

public class Boss extends Inimigo{
    
    private TexturaBoss texturas;
    private TextureRegion texturaHelice;
    private TexturaExplosao esplosao;
    
    private float tempoAcao = 0;
    private boolean morreu = false;
    private boolean removido = false;

    private GerenciaTiro tiros;

    public Boss(int x, int y, int fase) {
        super(fase == 1 ? 20 : 30);

        texturas = new TexturaBoss();
        esplosao = new TexturaExplosao();
        texturaCorpo = texturas.getAnimacaoHelicoptero().getKeyFrame(0, estaVivo);
        texturaHelice = texturas.getAnimacaoHelices().getKeyFrame(0, estaVivo);
        hitbox = new Rectangle(x, y, texturaCorpo.getRegionWidth() * 1.5f, texturaCorpo.getRegionHeight() * 1.5f);
        tiros = new GerenciaTiro(hitbox, fase);
    }

    
    @Override
    public void desenha(SpriteBatch batch) {
        if (removido) {
            return;
        }

        batch.draw(texturaCorpo, hitbox.x, hitbox.y, texturaCorpo.getRegionWidth() * 1.5f, texturaCorpo.getRegionHeight() * 1.5f);
        if (estaVivo) {
            batch.draw(texturaHelice, hitbox.x, hitbox.y + texturaCorpo.getRegionHeight() * 1.5f - 20,
                    texturaHelice.getRegionWidth() * 1.5f, texturaHelice.getRegionHeight() * 1.5f);
        }

        tiros.desenha(batch);
        
    }

    @Override
    public void atualiza(Player player) {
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
            if (hitbox.y <= 500) {
                if (hitbox.x + hitbox.getWidth() / 2 < player.getHitbox().x) {
                    hitbox.x++;
                }
                if (hitbox.x + hitbox.getWidth() / 2 > player.getHitbox().x) {
                    hitbox.x--;
                }
            }

            texturaCorpo = texturas.getAnimacaoHelicoptero().getKeyFrame(tempoAcao, true);
            texturaHelice = texturas.getAnimacaoHelices().getKeyFrame(tempoAcao, true);

        }

        tempoAcao += Gdx.graphics.getDeltaTime();

        tiros.atualiza(this);
    }

    @Override
    public void dispose() {
        texturas.fechaTextura();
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
        if (hitbox.y > 500) {
            hitbox.y -= 1;
        }
    }



    
}
