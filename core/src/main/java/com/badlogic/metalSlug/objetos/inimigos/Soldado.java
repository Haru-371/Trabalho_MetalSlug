package com.badlogic.metalSlug.objetos.inimigos;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.metalSlug.objetos.player.Player;
import com.badlogic.metalSlug.texturas.TexturaInimigo;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Soldado extends Inimigo{
    private TexturaInimigo texturaespecifica;

    private boolean assustou = false;
    private boolean morrendo = false;
    private float xInicial;
    private float velocidade;

    private boolean direita = false;
    private boolean causouDano = false;
    

    public Soldado(int x, int y, int fase) {
        super(fase == 1 ? 1 : 2);
        if(fase==1){
            velocidade = 2;
        }else{
            velocidade = 4;
        }
        texturaespecifica = new TexturaInimigo();
        texturaCorpo = texturaespecifica.getAnimacaoParado().getKeyFrame(0, true);
        hitbox = new Rectangle(x, y, texturaCorpo.getRegionWidth()*1.5f, texturaCorpo.getRegionHeight()*1.5f);
        xInicial = x;
    }

    @Override
    public void desenha(SpriteBatch batch) {
       boolean virado = !direita;

        if (texturaCorpo.isFlipX() != virado) {
            texturaCorpo.flip(true, false);
        }

        batch.draw(texturaCorpo, hitbox.x, hitbox.y, texturaCorpo.getRegionWidth() * 1.5f, texturaCorpo.getRegionHeight() * 1.5f);
    }

    @Override
    public void atualiza(float delta, Player player){
        float distancia = Math.abs(player.getHitbox().x - hitbox.x);
        float distanciay = Math.abs(player.getHitbox().y - hitbox.y);
        if (morrendo) {
            morrer();
            return;
        }
        if(distancia  < 400 && distanciay<50 && !assustou){
            assustar();
            if(texturaespecifica.getAnimacaoAsustados().isAnimationFinished(tempoAcao)){
                assustou = true;
                tempoAcao =0;
            }
        }
        if(assustou){
            if(distancia<3){
                atacar(player);
                
            }else if(hitbox.x<player.getHitbox().x){
                andar(1);
            }else if (hitbox.x>player.getHitbox().x){
                andar(-1);
            }
            
        }
        
    }

    @Override
    public void dispose() {
        texturaespecifica.fechaTextura();
    }

    @Override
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
    private void andar(int direcao) {
       tempoAcao += Gdx.graphics.getDeltaTime();
        texturaCorpo = texturaespecifica.getAnimacaoAndando().getKeyFrame(tempoAcao, true);

        float novoX = hitbox.x + velocidade * direcao;

        if (Math.abs(novoX - xInicial) <= 50) {
            hitbox.x = novoX;
            if(direcao==-1){
                direita = false;
            }else{
                direita = true;
            }
        }else{
            parado();
        }
    }
    private void atacar(Player player) {
    tempoAcao += Gdx.graphics.getDeltaTime();
    texturaCorpo = texturaespecifica.getAnimacaoAtaque().getKeyFrame(tempoAcao, false);

    if (texturaespecifica.getAnimacaoAtaque().isAnimationFinished(tempoAcao)) {
        if (!causouDano) {
            darDano(player);
            causouDano = true;
        }

        tempoAcao = 0;
        causouDano = false;
    }
}
    private void parado() {
        tempoAcao += Gdx.graphics.getDeltaTime();
        texturaCorpo = texturaespecifica.getAnimacaoParado().getKeyFrame(tempoAcao, true);
    }
    private void assustar() {
        tempoAcao += Gdx.graphics.getDeltaTime();
        texturaCorpo = texturaespecifica.getAnimacaoAsustados().getKeyFrame(tempoAcao, false);
    }
    private void morrer() {
        tempoAcao += Gdx.graphics.getDeltaTime();
        texturaCorpo = texturaespecifica.getAnimacaoMorte().getKeyFrame(tempoAcao, false);

        if (texturaespecifica.getAnimacaoMorte().isAnimationFinished(tempoAcao)) {
            estaVivo = false;
        }
    }
}