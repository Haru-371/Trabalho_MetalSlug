package com.badlogic.metalSlug.objetos.inimigos;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Array;

public class GerenciadorInimigo {
    private Array<Soldado> inimigos;
    private int fase;

    public GerenciadorInimigo(int fase) {
        this.fase = fase;
        inimigos = new Array<>();
        preencherArrayInimigos();
        
    }

    public void preencherArrayInimigos(){
        int chao = 75;
        int plataformaMadeira = 200;
        int plataformasBaixas = 230;
        int plataformasAltas = 370;

        //plataforma 1 - 4
        for(int i=0; i<4; i++){
            inimigos.add(new Soldado(1700 + i*200, plataformaMadeira, fase));
        }
        //plataformas 2
        inimigos.add(new Soldado(3150, plataformasBaixas, fase));
        for(int i=0; i<3; i++){
            inimigos.add(new Soldado(3400 + i*200, plataformasAltas, fase));
        }

        //chão abixo
        for(int i=0; i<2; i++){
            inimigos.add(new Soldado(3500 + i*100, chao, fase));
        }
        

        //plataformas 3
        inimigos.add(new Soldado(4040, plataformasBaixas, fase));
        for(int i=0; i<5; i++){
            inimigos.add(new Soldado(4300 + i*270, plataformasAltas, fase));
        }
        inimigos.add(new Soldado(5550, plataformasBaixas, fase));
        //chão abaixo
        for(int i=0; i<4; i++){
            inimigos.add(new Soldado(4400 + i*250, chao, fase));
        }
        
        
        //ultimos chão
        for(int i=0; i<2; i++){
            inimigos.add(new Soldado(6000 + i*100, chao, fase));
        }
    }

    public void desenha(SpriteBatch batch){
        for (Soldado inimigo : inimigos) {
            inimigo.desenha(batch);
        }
    }

    
    public void remove(){
        for (int i = inimigos.size - 1; i >= 0; i--) {
            if(!inimigos.get(i).getestaVivo()){
                inimigos.get(i).dispose();
                inimigos.removeIndex(i);

            }
        }
        
    }

    public Array<Soldado> getArrayInimigos() {
        return inimigos;
    }

    public int quantInimigosVivos(){
        int quant =0;
        for (Soldado inimigo : inimigos) {
            if(inimigo.getestaVivo()){
                quant++;
            }
        }
        return quant;
    }
}
