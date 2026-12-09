package dev.southside.module.values.impl;

import cc.polyfrost.oneconfig.config.data.OptionType;
import dev.southside.module.values.Value;

public class BooleanValue extends Value<Boolean> {
   private final String description;
   private final int size;

   public BooleanValue(String text, boolean flag) {
      this(text, "", 1, flag);
   }

   public BooleanValue(String text, String text2, boolean flag) {
      this(text, text2, 1, flag);
   }

   @Override
   public OptionType getOptionType() {
      return OptionType.SWITCH;
   }

   public BooleanValue(String text, String text2, int n, boolean flag) {
      super(text, flag);
      this.description = text2 != null ? text2 : "";
      this.size = n;
   }

   public String getDescription() {
      return this.description;
   }

   public int getSize() {
      return this.size;
   }
}
