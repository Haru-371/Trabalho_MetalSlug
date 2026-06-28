package com.badlogic.metalSlug.telas;

import com.badlogic.gdx.Gdx;
import com.badlogic.metalSlug.MetalSlugGame;

public class VitoriaFinal extends TelaBase{
    public VitoriaFinal(){
        super("vitoria.PNG", "restart.PNG");
    }
    @Override
    public void funcaoBotao() {
        ((MetalSlugGame) Gdx.app.getApplicationListener()).setScreen(new Menu());
    }
}
