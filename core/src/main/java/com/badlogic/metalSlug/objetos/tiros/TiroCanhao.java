package com.badlogic.metalSlug.objetos.tiros;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.metalSlug.objetos.player.Player;

public class TiroCanhao extends Tiro{

    public float velocidadeX;

    public TiroCanhao(float x, float y, float velocidadeX) {
        hitbox= new Rectangle(x, y, 24, 12);   // bala de canhão maior que a bala normal
        this.velocidadeX = velocidadeX;

        
        textura = criaTextura();
        
    }

    private Texture criaTextura(){
        // Bola laranja/vermelha
        Pixmap pm = new Pixmap(24, 12, Pixmap.Format.RGBA8888);
        pm.setColor(Color.ORANGE);
        pm.fillCircle(12, 6, 6);
        textura = new Texture(pm);
        pm.dispose();

        return textura;
    }

    @Override
    public void atualiza(float delta, Player player) {
        hitbox.x += velocidadeX * delta;
    }
    

}