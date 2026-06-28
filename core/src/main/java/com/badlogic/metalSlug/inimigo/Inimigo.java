package com.badlogic.metalSlug.inimigo;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.metalSlug.jogador.Player;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class Inimigo extends Rectangle {
    private TexturaInimigo texturaespecifica;
    private TextureRegion texturaInimigo;

    private boolean estaVivo;
    private int vida;

    private boolean assustou = false;
    private float tempoAcao = 0;
    private boolean morrendo = false;
    private float xInicial;
    float deslocamento =0;

    private boolean direita = false;
    

    public Inimigo(int x, int y, int w, int h) {
        

        texturaespecifica = new TexturaInimigo();
        texturaInimigo = texturaespecifica.getAnimacaoParado().getKeyFrame(0, true);

        estaVivo = true;
        vida = 1;

        setX(x);
        setY(y);
        setWidth(texturaInimigo.getRegionWidth()*1.5f);
        setHeight(texturaInimigo.getRegionHeight()*1.5f);
        xInicial = x;
    }

    public void desenha(SpriteBatch batch) {
       boolean virado = !direita;

        if (texturaInimigo.isFlipX() != virado) {
            texturaInimigo.flip(true, false);
        }

        batch.draw(texturaInimigo, x, y, texturaInimigo.getRegionWidth() * 1.5f, texturaInimigo.getRegionHeight() * 1.5f);
    }

    public void atualiza(Player player, Array<Rectangle> barreiras){
        float distancia = Math.abs(player.x - x);
        float distanciay = Math.abs(player.y - y);
        if (morrendo) {
            morrer();
            return;
        }
        if(distancia  < 200 && distanciay<50 && !assustou){
            assustar();
            if(texturaespecifica.getAnimacaoAsustados().isAnimationFinished(tempoAcao)){
                assustou = true;
                tempoAcao =0;
            }
        }
        if(assustou){
            if(distancia<3){
                atacar();
            }else if(x<player.x){
                andar(1);
            }else if (x>player.x){
                andar(-1);
            }
            
        }
        
    }

    

    public void recebeDano() {
        if (morrendo){
            return;
        }

        vida--;

        if (vida <= 0) {
            morrendo = true;
            tempoAcao = 0;
        }

    }

    // animações do inimigo
    public void andar(int direcao) {
       tempoAcao += Gdx.graphics.getDeltaTime();
        texturaInimigo = texturaespecifica.getAnimacaoAndando().getKeyFrame(tempoAcao, true);

        float novoX = x + 2.0f * direcao;

        if (Math.abs(novoX - xInicial) <= 50) {
            x = novoX;
            if(direcao==-1){
                direita = false;
            }else{
                direita = true;
            }
        }else{
            parado();
        }
    }
    public void atacar() {
        tempoAcao += Gdx.graphics.getDeltaTime();
        texturaInimigo = texturaespecifica.getAnimacaoAtaque().getKeyFrame(tempoAcao, true);
    }
    public void parado() {
        tempoAcao += Gdx.graphics.getDeltaTime();
        texturaInimigo = texturaespecifica.getAnimacaoParado().getKeyFrame(tempoAcao, true);
    }
    public void assustar() {
        tempoAcao += Gdx.graphics.getDeltaTime();
        texturaInimigo = texturaespecifica.getAnimacaoAsustados().getKeyFrame(tempoAcao, false);
    }
    public void morrer() {
        tempoAcao += Gdx.graphics.getDeltaTime();
        texturaInimigo = texturaespecifica.getAnimacaoMorte().getKeyFrame(tempoAcao, false);

        if (texturaespecifica.getAnimacaoMorte().isAnimationFinished(tempoAcao)) {
            estaVivo = false;
        }
    }

    public void dispose() {
        texturaespecifica.fechaTextura();
    }

    public boolean getestaVivo() {
        return estaVivo;
    }

}