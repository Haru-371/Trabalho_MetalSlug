package com.badlogic.metalSlug.telas;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.metalSlug.MetalSlugGame;

public class Menu extends TelaBase {
    private BitmapFont fonte;
    private Music musica;
    public Menu(){
        super("MetalSlugMenu.jpg", "BotaoStart.png");
        musica = Gdx.audio.newMusic(Gdx.files.internal("SoundTrack.mp3"));
        musica.setLooping(true);
        musica.setVolume(0.5f);
        musica.play();
        fonte = new BitmapFont();
        fonte.getData().setScale(1.5f);
        fonte.setColor(Color.YELLOW);
    }
    @Override
    public void funcaoBotao() {
        ((MetalSlugGame) Gdx.app.getApplicationListener()).setScreen(new Jogo1(1));
    }
    @Override
    public void DesenhaHud(SpriteBatch batch) {
        float inicialX = 30;
        float inicialY = 220; 
        float espacamentoLinhas = 30;

        fonte.draw(batch, "CONTROLES:", inicialX, inicialY);
        fonte.draw(batch, "A / D ou <-/->: Mover", inicialX, inicialY - espacamentoLinhas);
        fonte.draw(batch, "Espaço: Pular", inicialX, inicialY - (espacamentoLinhas * 2));
        fonte.draw(batch, "S ou Seta Baixo: Agachar", inicialX, inicialY - (espacamentoLinhas * 3));
        fonte.draw(batch, "L: Atirar", inicialX, inicialY - (espacamentoLinhas * 4));
        fonte.draw(batch, "E: Entrar / Sair do Tanque", inicialX, inicialY - (espacamentoLinhas * 5));
    }
    @Override
    public void dispose(){
        super.dispose();
        fonte.dispose();
    }
    
} 
    

