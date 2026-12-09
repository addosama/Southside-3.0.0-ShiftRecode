package dev.southside.module.impl.render;

import dev.southside.gui.hud.ScoreBoardHud;
import dev.southside.module.Category;
import dev.southside.module.Module;
import dev.southside.module.values.impl.HudValue;
import dev.southside.module.values.impl.ModeValue;

public class ScoreBoard extends Module {
   public final ModeValue style = new ModeValue("Style", "Modern", "Modern", "Vanilla", "Simple");
   public final HudValue scoreBoard = new HudValue("ScoreBoard", new ScoreBoardHud(20.0F, 20.0F, 1.0F));

   public ScoreBoard() {
      super(Category.Render, "ScoreBoard", "计分板");
   }
}
