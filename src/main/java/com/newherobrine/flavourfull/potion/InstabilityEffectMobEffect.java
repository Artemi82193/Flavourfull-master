package com.newherobrine.flavourfull.potion;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class InstabilityEffectMobEffect extends MobEffect {
   public InstabilityEffectMobEffect() {
      super(MobEffectCategory.BENEFICIAL, -6749953);
      this.setRegistryName("instability");
   }

   public String getDescriptionId() {
      return "effect.flavourfull.instability";
   }

   public boolean isDurationEffectTick(int duration, int amplifier) {
      return true;
   }
}
