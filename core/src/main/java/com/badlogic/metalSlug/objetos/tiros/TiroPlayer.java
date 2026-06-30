package com.badlogic.metalSlug.objetos.tiros;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.metalSlug.objetos.player.Player;

public class TiroPlayer extends Tiro{

    public float velocidadeX;
    public float velocidadeY;

    public TiroPlayer(float x, float y, float velocidadeX, float velocidadeY) {
        
        this.velocidadeX = velocidadeX;
        this.velocidadeY = velocidadeY; // NOVO
        textura = new Texture("rasengan.png");
        hitbox= new Rectangle(x, y, 40, 40);
    }
    

    @Override
    public void atualiza(float delta, Player player) {
        hitbox.x += velocidadeX * delta;
        hitbox.y += velocidadeY * delta; // NOVO
    }



}