package com.badlogic.metalSlug.objetos.inimigos;

import java.util.Iterator;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.TimeUtils;
import com.badlogic.metalSlug.objetos.player.Player;
import com.badlogic.metalSlug.objetos.tiros.TiroBoss;

public class GerenciaTiro{
    private Array<TiroBoss> tiros;
    private float ultimabomba;
    private int tempoDefinido;

    public GerenciaTiro(Rectangle rect, int fase){
        if(fase==1){
            tempoDefinido = 1000000000;
        }else{
            tempoDefinido = 800000000;
        }
        tiros = new Array<TiroBoss>();
        spawnTiros(rect);
    }

    public void spawnTiros(Rectangle rect) {
        Rectangle tiro = new Rectangle();
        tiro.x = MathUtils.random(0, 800 - 64);
        tiro.y = 480;
        tiro.width = 64;
        tiro.height = 64;
        tiros.add(new TiroBoss(rect.x+rect.getWidth()/2, rect.y));
        ultimabomba = TimeUtils.nanoTime();
    }

    public void desenha(SpriteBatch batch){
        for (TiroBoss tiro : tiros) {
            tiro.desenha(batch);
        }
    }

    public void atualiza(Boss boss){
        if(boss.getHitbox().y<=500){
            if (boss.getestaVivo() && TimeUtils.nanoTime() - ultimabomba > tempoDefinido) {
                spawnTiros(boss.getHitbox());

            }

        }
        
        if (!boss.getestaVivo()) {
            tiros.clear();
        }

    }

    public void dispode(){
        for (TiroBoss tiro : tiros) {
            tiro.dispose();
        }
    }

    public void soltarBomba(Player player, Boss boss) {
        if (boss.getHitbox().y <= 500) {
            for (Iterator<TiroBoss> iter = tiros.iterator(); iter.hasNext();) {
                TiroBoss tiro = iter.next();

                tiro.moveY(-1 * Gdx.graphics.getDeltaTime(), player);

                // O teste para retirar a gota vai para a gota.
                if (tiro.saiuDaTela() == true) {
                    iter.remove();
                }
                if (tiro.getHitbox().overlaps(player.getHitbox())) {
                    boss.darDano(player);
                    iter.remove();
                }
            }
        }
    }
}
