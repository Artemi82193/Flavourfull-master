package com.newherobrine.flavourfull.potion;

import com.newherobrine.flavourfull.procedures.SpicyOnEffectActiveTickProcedure;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

public class SpicyMobEffect extends MobEffect {
   public SpicyMobEffect() {
      super(MobEffectCategory.NEUTRAL, -6750157);
      this.setRegistryName("spicy");
   }

   public String getDescriptionId() {
      return "effect.flavourfull.spicy";
   }

   public void applyEffectTick(LivingEntity entity, int amplifier) {
      Level world = entity.level;
      double x = entity.getX();
      double y = entity.getY();
      double z = entity.getZ();
      SpicyOnEffectActiveTickProcedure.execute(world, entity);
   }

   public boolean isDurationEffectTick(int duration, int amplifier) {
      return true;
   }
}
