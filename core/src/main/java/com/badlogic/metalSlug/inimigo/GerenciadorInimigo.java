package com.badlogic.metalSlug.inimigo;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Array;

public class GerenciadorInimigo {
    private Array<Inimigo> inimigos;

    public GerenciadorInimigo() {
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
            inimigos.add(new Inimigo(1700 + i*200, plataformaMadeira, 0, 0));
        }
        //plataformas 2
        inimigos.add(new Inimigo(3150, plataformasBaixas, 0, 0));
        for(int i=0; i<3; i++){
            inimigos.add(new Inimigo(3400 + i*200, plataformasAltas, 0, 0));
        }

        //chão abixo
        for(int i=0; i<2; i++){
            inimigos.add(new Inimigo(3500 + i*100, chao, 0, 0));
        }
        

        //plataformas 3
        inimigos.add(new Inimigo(4040, plataformasBaixas, 0, 0));
        for(int i=0; i<5; i++){
            inimigos.add(new Inimigo(4300 + i*270, plataformasAltas, 0, 0));
        }
        inimigos.add(new Inimigo(5550, plataformasBaixas, 0, 0));
        //chão abaixo
        for(int i=0; i<4; i++){
            inimigos.add(new Inimigo(4400 + i*250, chao, 0, 0));
        }
        
        
        //ultimos chão
        for(int i=0; i<2; i++){
            inimigos.add(new Inimigo(6000 + i*100, chao, 0, 0));
        }
    }

    public void desenha(SpriteBatch batch){
        for (Inimigo inimigo : inimigos) {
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

    public Array<Inimigo> getArrayInimigos() {
        return inimigos;
    }

    public int quantInimigosVivos(){
        int quant =0;
        for (Inimigo inimigo : inimigos) {
            if(inimigo.getestaVivo()){
                quant++;
            }
        }
        return quant;
    }
}
