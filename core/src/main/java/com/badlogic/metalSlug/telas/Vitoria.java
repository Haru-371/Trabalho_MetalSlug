package com.badlogic.metalSlug.telas;

import com.badlogic.gdx.Gdx;
import com.badlogic.metalSlug.MetalSlugGame;

public class Vitoria extends TelaBase {
    public Vitoria(){
        super("vitoria.PNG", "next.png");
    }
    @Override
    public void funcaoBotao() {
        //vai levar pra proxima fase quando existir uma
        ((MetalSlugGame) Gdx.app.getApplicationListener()).setScreen(new Jogo1(2));
    }
} 
    

