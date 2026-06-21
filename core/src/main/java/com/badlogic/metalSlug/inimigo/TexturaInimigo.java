package com.badlogic.metalSlug.inimigo;


import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer.ShapeType;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.graphics.g2d.Animation;

public class TexturaInimigo {

   public Texture soldadoImagem;
   
   private Array<TextureRegion> morteInimigos;
   private Array<TextureRegion> paradoInimigos;
   private Array<TextureRegion> ataqueInimigos;
   private Array<TextureRegion> andandoInimigos;
   private Array<TextureRegion> assustadosInimigos;

   private Animation<TextureRegion> AnimacaoMorte;
   private Animation<TextureRegion> AnimacaoParado;
   private Animation<TextureRegion> AnimacaoAtaque;
   private Animation<TextureRegion> AnimacaoAndando;
   private Animation<TextureRegion> AnimacaoAsustados;
   
   public ShapeRenderer shapeRenderer;



   public void adicionaTexturaMorteInimigos() {
      morteInimigos.add(new TextureRegion(soldadoImagem, 502, 51, 24, 35));
      morteInimigos.add(new TextureRegion(soldadoImagem, 336, 52, 27, 34));
      morteInimigos.add(new TextureRegion(soldadoImagem, 365, 53, 27, 33));
      morteInimigos.add(new TextureRegion(soldadoImagem, 528, 55, 27, 31));
      morteInimigos.add(new TextureRegion(soldadoImagem, 866, 55, 27, 27));
      morteInimigos.add(new TextureRegion(soldadoImagem, 895, 60, 26, 22));
      morteInimigos.add(new TextureRegion(soldadoImagem, 954, 64, 28, 18));
   }

   public void adicionaTexturaParadoInimigos() {
      paradoInimigos.add(new TextureRegion(soldadoImagem, 307, 51, 27, 35));
   }

   public void adicionaTexturaAtaqueInimigos() {
      ataqueInimigos.add(new TextureRegion(soldadoImagem, 608, 50, 23, 36));
      ataqueInimigos.add(new TextureRegion(soldadoImagem, 583, 51, 23, 35));
      ataqueInimigos.add(new TextureRegion(soldadoImagem, 557, 52, 24, 34));
      ataqueInimigos.add(new TextureRegion(soldadoImagem, 394, 53, 26, 33));
      ataqueInimigos.add(new TextureRegion(soldadoImagem, 276, 54, 29, 32));
      ataqueInimigos.add(new TextureRegion(soldadoImagem, 1997, 94, 31, 32));
      ataqueInimigos.add(new TextureRegion(soldadoImagem, 1964, 94, 31, 32));
      ataqueInimigos.add(new TextureRegion(soldadoImagem, 1930, 94, 32, 32));
      ataqueInimigos.add(new TextureRegion(soldadoImagem, 1170, 94, 45, 32));
      ataqueInimigos.add(new TextureRegion(soldadoImagem, 180, 94, 51, 32));
      ataqueInimigos.add(new TextureRegion(soldadoImagem, 233, 92, 48, 34));
   }

   public void adicionaTexturaAndandoInimigos() {
      andandoInimigos.add(new TextureRegion(soldadoImagem, 844, 46, 20, 41));
      andandoInimigos.add(new TextureRegion(soldadoImagem, 801, 45, 20, 41));
      andandoInimigos.add(new TextureRegion(soldadoImagem, 754, 45, 22, 41));
      andandoInimigos.add(new TextureRegion(soldadoImagem, 189, 51, 26, 41));
      andandoInimigos.add(new TextureRegion(soldadoImagem, 219, 10, 24, 41));
      andandoInimigos.add(new TextureRegion(soldadoImagem, 730, 45, 22, 41));
   }

   public void adicionaTexturaAssustadosInimigos() {
      assustadosInimigos.add(new TextureRegion(soldadoImagem, 139, 3, 28, 38));
      assustadosInimigos.add(new TextureRegion(soldadoImagem, 877, 84, 41, 42));
      assustadosInimigos.add(new TextureRegion(soldadoImagem, 2, 83, 43, 43));
      assustadosInimigos.add(new TextureRegion(soldadoImagem, 2, 2, 43, 35));
   }


   public TexturaInimigo() {
      soldadoImagem = new Texture("assets/soldier.png");

      morteInimigos = new Array<TextureRegion>();
      paradoInimigos = new Array<TextureRegion>();
      ataqueInimigos = new Array<TextureRegion>();
      andandoInimigos = new Array<TextureRegion>();
      assustadosInimigos = new Array<TextureRegion>();

      adicionaTexturaMorteInimigos();
      adicionaTexturaParadoInimigos();
      adicionaTexturaAtaqueInimigos();
      adicionaTexturaAndandoInimigos();
      adicionaTexturaAssustadosInimigos();

      AnimacaoMorte = new Animation<TextureRegion>(0.15f, morteInimigos);
      AnimacaoAtaque = new Animation<TextureRegion>(0.15f, ataqueInimigos);
      AnimacaoAndando = new Animation<TextureRegion>(0.15f, andandoInimigos);
      AnimacaoAsustados = new Animation<TextureRegion>(0.15f, assustadosInimigos);
      AnimacaoParado = new Animation<TextureRegion>(0.15f, paradoInimigos);

      shapeRenderer = new ShapeRenderer();
   }

   public Animation<TextureRegion> getAnimacaoMorte() {
    return AnimacaoMorte;
   }

   public Animation<TextureRegion> getAnimacaoParado() {
    return AnimacaoParado;
   }

   public Animation<TextureRegion> getAnimacaoAtaque() {
    return AnimacaoAtaque;
   }

   public Animation<TextureRegion> getAnimacaoAndando() {
    return AnimacaoAndando;
   }

   public Animation<TextureRegion> getAnimacaoAsustados() {
    return AnimacaoAsustados;
   }

   public void fechaTextura() {
      soldadoImagem.dispose();
      shapeRenderer.dispose();
   }
   
   //Parte cinza na textura(visual)
   public void desenhachaperender( float x, float y, float width, float height) {
      shapeRenderer.begin(ShapeType.Line);

      shapeRenderer.rect(
         x,
         y,
         width,
         height
      );

      shapeRenderer.end();
   }


}
