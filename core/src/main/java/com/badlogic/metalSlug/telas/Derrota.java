package com.badlogic.metalSlug.telas;

import com.badlogic.gdx.Gdx;
import com.badlogic.metalSlug.MetalSlugGame;

public class Derrota extends TelaBase {
    public Derrota(){
        super("derrota.PNG", "restart.PNG");
    }
    @Override
    public void funcaoBotao() {
        ((MetalSlugGame) Gdx.app.getApplicationListener()).setScreen(new Menu());
    }
} 
    

