package com.newherobrine.flavourfull.potion;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class HeatUpMobEffect extends MobEffect {
   public HeatUpMobEffect() {
      super(MobEffectCategory.BENEFICIAL, -13159);
      this.setRegistryName("heat_up");
   }

   public String getDescriptionId() {
      return "effect.flavourfull.heat_up";
   }

   public boolean isDurationEffectTick(int duration, int amplifier) {
      return true;
   }
}
