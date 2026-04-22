package com.newherobrine.flavourfull.potion;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class ProteinEffectMobEffect extends MobEffect {
   public ProteinEffectMobEffect() {
      super(MobEffectCategory.BENEFICIAL, -26266);
      this.setRegistryName("protein");
   }

   public String getDescriptionId() {
      return "effect.flavourfull.protein";
   }

   public boolean isDurationEffectTick(int duration, int amplifier) {
      return true;
   }
}
