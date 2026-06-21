package com.badlogic.metalSlug;


import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.metalSlug.inimigo.Inimigo;
import com.badlogic.metalSlug.inimigo.TexturaInimigo;


public class SimpleGame extends ApplicationAdapter {
  

   private OrthographicCamera camera;
   private Player gato;
   public SpriteBatch batch;
   public Texture imagemGatoFrente;
   public Texture imagemGatoTras;
   public Inimigo inimigo;
   public TexturaInimigo texturaInimigo;
   public float tempo;

   @Override
   public void create() {
      camera = new OrthographicCamera();
      camera.setToOrtho(false, 800, 480);
      gato = new Player(800/2-64/2, 20, 64, 64);
      batch = new SpriteBatch();
      imagemGatoFrente = new Texture("assets/gatoFrente.png");
      imagemGatoTras = new Texture("assets/gatoTras.png");
      inimigo = new Inimigo(100, 100, 64, 64);
      texturaInimigo = new TexturaInimigo();
      tempo = 0f;
   }


   @Override
   public void render() {

      Gdx.gl.glClearColor(0, 0, 0.2f, 1);
      Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

      camera.update();

      batch.setProjectionMatrix(camera.combined);
      tempo += Gdx.graphics.getDeltaTime();
      TextureRegion texturaatual = texturaInimigo.getAnimacaoAndando().getKeyFrame(tempo, true);

      batch.begin();
      
      gato.desenhaGato(batch);

      inimigo.desenhaInimigo(batch, texturaatual);
      inimigo.setX(inimigo.getX() + 1.0f);
      batch.end();

      if(Gdx.input.isTouched()) {
         Vector3 touchPos = new Vector3();
         touchPos.set(Gdx.input.getX(), Gdx.input.getY(), 0);
         camera.unproject(touchPos);
         gato.x = touchPos.x - 64 / 2;
      }
      if(Gdx.input.isKeyPressed(Keys.LEFT) || Gdx.input.isKeyPressed(Keys.A)){
         gato.setImagem(imagemGatoTras);
         gato.x -= 200 * Gdx.graphics.getDeltaTime();
      } 

      if(Gdx.input.isKeyPressed(Keys.RIGHT) || Gdx.input.isKeyPressed(Keys.D)){
         gato.setImagem(imagemGatoFrente);
         gato.x += 200 * Gdx.graphics.getDeltaTime();
      } 

      if(Gdx.input.isKeyPressed(Keys.UP) || Gdx.input.isKeyPressed(Keys.W)){
         gato.y += 200 * Gdx.graphics.getDeltaTime();
      }

      if(Gdx.input.isKeyPressed(Keys.DOWN) || Gdx.input.isKeyPressed(Keys.S)){
         gato.y -= 200 * Gdx.graphics.getDeltaTime();
      }

      gato.limite();
   }

   @Override
   public void dispose() {
      gato.fechaimagem();
      batch.dispose();
   }

   @Override
   public void resize(int width, int height) {
      batch.getProjectionMatrix().setToOrtho2D(0, 0, width, height);
   }
}
