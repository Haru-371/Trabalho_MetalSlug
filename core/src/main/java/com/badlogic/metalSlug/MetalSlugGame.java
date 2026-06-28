package com.badlogic.metalSlug;


import com.badlogic.gdx.Game;
import com.badlogic.metalSlug.telas.Menu;


public class MetalSlugGame extends Game {
  
   @Override
   public void create() {
      this.setScreen(new Menu());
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
