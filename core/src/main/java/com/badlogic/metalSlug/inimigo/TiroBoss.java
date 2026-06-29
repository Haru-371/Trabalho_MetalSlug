package com.badlogic.metalSlug.inimigo;


import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.metalSlug.Tiro;
import com.badlogic.metalSlug.jogador.Player;

public class TiroBoss extends Tiro{
    public float velocidadeY =200f;

    public TiroBoss(float x, float y) {
        textura = new Texture("assets/bomb.png");
        hitbox= new Rectangle(x, y, textura.getWidth(), textura.getHeight());
        
    }

    @Override
    public void atualiza(float delta, Player player) {
        hitbox.y += velocidadeY * delta;    
    }

    public boolean saiuDaTela() {
        return hitbox.y + 60 < 0;
    }

    public void moveY(float deltaTime, Player player) {        
        atualiza(deltaTime, player);
    }


}
