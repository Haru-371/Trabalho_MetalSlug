package com.badlogic.metalSlug.jogador;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.Array;

public class TexturaMarco {

    private TextureAtlas atlas;

    private Animation<TextureRegion> parado;
    private Animation<TextureRegion> andandoPernas;
    private Animation<TextureRegion> andandoTronco;
    private Animation<TextureRegion> puloPernas;
    private Animation<TextureRegion> puloTronco;
    private Animation<TextureRegion> tiroFrente;
    private Animation<TextureRegion> tiroCima;
    private Animation<TextureRegion> morte;

    private TextureRegion idleLegs;

    public TexturaMarco() {

        atlas = new TextureAtlas(Gdx.files.internal("player.atlas"));

        System.out.println(atlas.findRegions("idle").size);
        System.out.println(atlas.findRegions("running-legs").size);
        System.out.println(atlas.findRegions("shooting-torso").size);

        idleLegs = atlas.findRegion("idle-legs");

        atlas = new TextureAtlas(Gdx.files.internal("player.atlas"));

        parado = criaAnimacao("idle-torso-pistol", 1, 4, 0.15f);

        andandoPernas = criaAnimacao("running-legs", 1, 11, 0.08f);

        andandoTronco = criaAnimacao("running-torso-pistol", 1, 12, 0.08f);

        puloPernas = criaAnimacao("running-jumping-legs", 1, 6, 0.12f);

        puloTronco = criaAnimacao("running-jumping-torso", 1, 6, 0.12f);

        tiroFrente = criaAnimacao("shooting-torso", 1, 10, 0.05f);

        tiroCima = criaAnimacao("looking-up-shooting-pistol", 1, 10, 0.05f);

        morte = criaAnimacao("dying-1", 1, 19, 0.12f);
    }

    private Animation<TextureRegion> criaAnimacao(String nome, int inicio, int fim, float tempo) {
        Array<TextureRegion> frames = new Array<>();

        for (int i = inicio; i <= fim; i++) {
            TextureRegion regiao = atlas.findRegion(nome + "-" + i);

            if (regiao != null) {
                frames.add(regiao);
            }
        }

        return new Animation<>(tempo, frames);
    }

    public Animation<TextureRegion> getParado() {
        return parado;
    }

    public Animation<TextureRegion> getAndandoPernas() {
        return andandoPernas;
    }

    public Animation<TextureRegion> getAndandoTronco() {
        return andandoTronco;
    }

    public Animation<TextureRegion> getPuloPernas() {
        return puloPernas;
    }

    public Animation<TextureRegion> getPuloTronco() {
        return puloTronco;
    }

    public Animation<TextureRegion> getTiroCima() {
        return tiroCima;
    }

    public Animation<TextureRegion> getTiroFrente() {
        return tiroFrente;
    }

    public Animation<TextureRegion> getMorte() {
        return morte;
    }

    public TextureRegion getIdleLegs() {
        return idleLegs;
    }

    public void dispose() {
        atlas.dispose();
    }
}