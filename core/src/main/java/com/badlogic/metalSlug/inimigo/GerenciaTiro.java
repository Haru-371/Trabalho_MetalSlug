package com.badlogic.metalSlug.inimigo;

import java.util.Iterator;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.TimeUtils;
import com.badlogic.metalSlug.jogador.Player;

public class GerenciaTiro {
    private Array<TiroBoss> tiros;
    private float ultimabomba;
    private int tempoDefinido = 1000000000;

    public GerenciaTiro(boss boss){
        tiros = new Array<TiroBoss>();
        spawnTiros(boss);
    }

    public void spawnTiros(boss boss) {
        Rectangle tiro = new Rectangle();
        tiro.x = MathUtils.random(0, 800 - 64);
        tiro.y = 480;
        tiro.width = 64;
        tiro.height = 64;
        tiros.add(new TiroBoss(boss.x+boss.getWidth()/2, boss.y));
        ultimabomba = TimeUtils.nanoTime();
    }

    public void desenha(SpriteBatch batch){
        for (TiroBoss tiro : tiros) {
            tiro.desenha(batch);
        }
    }

    public void atualiza(boss boss){
        if(boss.y<=500){
            if (boss.getEstaVivo() && TimeUtils.nanoTime() - ultimabomba > tempoDefinido) {
                spawnTiros(boss);

            }

        }
        
        if (!boss.getEstaVivo()) {
            tiros.clear();
        }

    }

    public void dispode(){
        for (TiroBoss tiro : tiros) {
            tiro.dispose();
        }
    }

    public void soltarBomba(Player player, boss boss) {
        if (boss.y <= 500) {
            for (Iterator<TiroBoss> iter = tiros.iterator(); iter.hasNext();) {
                TiroBoss gota = iter.next();

                gota.moveY(-1 * Gdx.graphics.getDeltaTime());

                // O teste para retirar a gota vai para a gota.
                if (gota.saiuDaTela() == true) {
                    iter.remove();
                }
                if (gota.overlaps(player)) {
                    iter.remove();
                }
            }
        }
    }
}
