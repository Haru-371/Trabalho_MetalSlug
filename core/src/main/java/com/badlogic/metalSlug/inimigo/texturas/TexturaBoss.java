package com.badlogic.metalSlug.inimigo.texturas;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.graphics.g2d.Animation;

public class TexturaBoss {

   public Texture bossImagem;

   private Array<TextureRegion> helices;
   private Array<TextureRegion> bombas;
   private Array<TextureRegion> helicoptero;

   private Animation<TextureRegion> animacaoHelices;
   private Animation<TextureRegion> animacaoBombas;
   private Animation<TextureRegion> animacaoHelicoptero;

   public TexturaBoss() {

      bossImagem = new Texture("helicopter.png");

      helices = new Array<>();
      bombas = new Array<>();
      helicoptero = new Array<>();

      adicionaTexturaHelicoptero();
      adicionaTexturaBombas();
      adicionaTexturaHelices();

      animacaoHelicoptero =new Animation<TextureRegion>(0.15f, helicoptero);
      animacaoBombas = new Animation<>(0.08f, bombas);
      animacaoHelices = new Animation<>(0.03f, helices);
   }

   public Animation<TextureRegion> getAnimacaoHelicoptero() {
      return animacaoHelicoptero;
   }
   public Animation<TextureRegion> getAnimacaoHelices() {
      return animacaoHelices;
   }
   public Animation<TextureRegion> getAnimacaoBombas() {
      return animacaoBombas;
   }

   public void adicionaTexturaHelicoptero(){
    helicoptero.add(new TextureRegion(bossImagem, 184, 2, 89, 59));
    helicoptero.add(new TextureRegion(bossImagem, 275, 2, 89, 60));
    helicoptero.add(new TextureRegion(bossImagem, 366, 64, 89, 62));
    helicoptero.add(new TextureRegion(bossImagem, 275, 64, 89, 62));
    helicoptero.add(new TextureRegion(bossImagem, 184, 63, 89, 63));
    helicoptero.add(new TextureRegion(bossImagem, 93, 62, 89, 64));
    helicoptero.add(new TextureRegion(bossImagem, 2, 60, 89, 66));
   }
   public void adicionaTexturaBombas(){
    bombas.add(new TextureRegion(bossImagem, 148, 35, 14, 25));
    bombas.add(new TextureRegion(bossImagem, 100, 35, 14, 25));
    bombas.add(new TextureRegion(bossImagem, 519, 33, 14, 25));
}

   public void adicionaTexturaHelices(){
    helices.add(new TextureRegion(bossImagem, 2, 41, 80, 17));
    helices.add(new TextureRegion(bossImagem, 2, 22, 80, 17));
    helices.add(new TextureRegion(bossImagem, 2, 2, 74, 18));
    helices.add(new TextureRegion(bossImagem, 448, 44, 69, 17));
    helices.add(new TextureRegion(bossImagem, 457, 91, 78, 16));
   }


   public void fechaTextura() {
      bossImagem.dispose();
   }
}