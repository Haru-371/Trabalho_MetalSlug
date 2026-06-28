package com.badlogic.metalSlug.telas;

import com.badlogic.gdx.Gdx;
import com.badlogic.metalSlug.MetalSlugGame;

public class Menu extends TelaBase {
    public Menu(){
        super("MetalSlugMenu.jpg", "BotaoStart.png");
    }
    @Override
    public void funcaoBotao() {
        ((MetalSlugGame) Gdx.app.getApplicationListener()).setScreen(new Jogo1(1));
    }
    
} 
    

