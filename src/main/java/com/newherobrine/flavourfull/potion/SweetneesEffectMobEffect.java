package com.newherobrine.flavourfull.potion;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class SweetneesEffectMobEffect extends MobEffect {
   public SweetneesEffectMobEffect() {
      super(MobEffectCategory.BENEFICIAL, -103);
      this.setRegistryName("sweetness");
   }

   public String getDescriptionId() {
      return "effect.flavourfull.sweetness";
   }

   public boolean isDurationEffectTick(int duration, int amplifier) {
      return true;
   }
}
