package com.badlogic.metalSlug.telas;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.metalSlug.MetalSlugGame;
import com.badlogic.metalSlug.objetos.player.Player;

public class Vitoria extends TelaBase {
    private BitmapFont fonte;
    private Player gato;
    public Vitoria(BitmapFont fonte, Player gato){
        super("vitoria.PNG", "next.png");
        this.fonte = fonte;
        this.gato = gato;
    }
    @Override
    public void funcaoBotao() {
        //vai levar pra proxima fase quando existir uma
        ((MetalSlugGame) Gdx.app.getApplicationListener()).setScreen(new Jogo1(2));
    }
    @Override
    public void DesenhaHud(SpriteBatch batch) {
        fonte.draw(batch, "pontos: " + gato.getPontos(), (Gdx.graphics.getWidth()/2.0f)-50, Gdx.graphics.getHeight() - 20);
    }
} 
    