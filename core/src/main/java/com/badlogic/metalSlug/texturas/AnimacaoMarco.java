package com.badlogic.metalSlug.texturas;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class AnimacaoMarco {

    private final TexturaMarco textura;
    private TextureRegion pernasAtual;
    private TextureRegion troncoAtual;

    private TextureRegion texturaAtual;

    private float tempoAcao;

    public AnimacaoMarco() {
        textura = new TexturaMarco();
        texturaAtual = textura.getParado().getKeyFrame(0, true);
        parado();
    }

    public TextureRegion getPernas() {
        return pernasAtual;
    }

    public TextureRegion getTronco() {
        return troncoAtual;
    }

    public TextureRegion getFrame() {
        return texturaAtual;
    }

    public void parado() {
        tempoAcao += Gdx.graphics.getDeltaTime();

        pernasAtual = textura.getIdleLegs(); // frame único
        troncoAtual = textura.getParado().getKeyFrame(tempoAcao, true);
    }

    public void andar() {
        tempoAcao += Gdx.graphics.getDeltaTime();
        pernasAtual = textura.getAndandoPernas().getKeyFrame(tempoAcao, true);
        troncoAtual = textura.getAndandoTronco().getKeyFrame(tempoAcao, true);
    }

    public void pular() {
        tempoAcao += Gdx.graphics.getDeltaTime();
        pernasAtual = textura.getPuloPernas().getKeyFrame(tempoAcao, true);
        troncoAtual = textura.getPuloTronco().getKeyFrame(tempoAcao, true);
    }

    public void atirar() {
        tempoAcao += Gdx.graphics.getDeltaTime();

        pernasAtual = textura.getIdleLegs();
        troncoAtual = textura.getTiroFrente().getKeyFrame(tempoAcao, false);
    }

    public void atirarCima() {
        tempoAcao += Gdx.graphics.getDeltaTime();

        pernasAtual = textura.getIdleLegs();
        troncoAtual = textura.getTiroCima().getKeyFrame(tempoAcao, false);
    }

    public boolean morreu() {
        tempoAcao += Gdx.graphics.getDeltaTime();
        texturaAtual = textura.getMorte().getKeyFrame(tempoAcao, false);

        return textura.getMorte().isAnimationFinished(tempoAcao);
    }

    public void resetTempo() {
        tempoAcao = 0;
    }

    public void dispose() {
        textura.dispose();
    }
}