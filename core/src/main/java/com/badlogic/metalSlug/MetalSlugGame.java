package com.badlogic.metalSlug;


import com.badlogic.gdx.Game;
import com.badlogic.metalSlug.telas.Derrota;
import com.badlogic.metalSlug.telas.Menu;
import com.badlogic.metalSlug.telas.Vitoria;


public class MetalSlugGame extends Game {
  
   @Override
   public void create() {
      this.setScreen(new Derrota());
   }

   @Override
   public void render() {
      super.render();
   }

   

   @Override
   public void dispose() {
      super.dispose();
   }
}
