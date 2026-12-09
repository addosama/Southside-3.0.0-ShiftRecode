package dev.southside.module.impl.render;

import cc.polyfrost.oneconfig.config.core.OneColor;
import dev.southside.module.Category;
import dev.southside.module.Module;
import dev.southside.module.values.impl.ColorValue;
import dev.southside.module.values.impl.StringValue;

public class NameProtect extends Module {
   public final StringValue replacementName = new StringValue("Name", "请输入文本", false, false, "", 1, "Hidden");
   public final ColorValue replacementColor = new ColorValue("Color", new OneColor(-10878977));

   public NameProtect() {
      super(Category.Render, "NameProtect", "Protects your name from being seen by yourself");
   }
}
