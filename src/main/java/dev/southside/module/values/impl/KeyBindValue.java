package dev.southside.module.values.impl;

import cc.polyfrost.oneconfig.config.data.OptionType;
import dev.southside.module.values.Value;
import dev.southside.utils.OneKeyBind;
import org.jetbrains.annotations.NotNull;

public class KeyBindValue extends Value<OneKeyBind> {
   private final String description;
   private final int size;

   @Override
   public OptionType getOptionType() {
      return OptionType.KEYBIND;
   }

   public String getDescription() {
      return this.description;
   }

   public KeyBindValue(@NotNull String text, String text2, int n, @NotNull OneKeyBind oneKeyBind) {
      super(text, oneKeyBind);
      this.description = text2;
      this.size = n;
   }

   public int getSize() {
      return this.size;
   }
}
