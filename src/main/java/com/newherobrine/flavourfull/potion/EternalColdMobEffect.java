package com.newherobrine.flavourfull.potion;

import com.newherobrine.flavourfull.procedures.EternalColdOnEffectActiveTickProcedure;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

public class EternalColdMobEffect extends MobEffect {
   public EternalColdMobEffect() {
      super(MobEffectCategory.HARMFUL, -3368449);
      this.setRegistryName("eternal_cold");
   }

   public String getDescriptionId() {
      return "effect.flavourfull.eternal_cold";
   }

   public void applyEffectTick(LivingEntity entity, int amplifier) {
      Level world = entity.level;
      double x = entity.getX();
      double y = entity.getY();
      double z = entity.getZ();
      EternalColdOnEffectActiveTickProcedure.execute(entity);
   }

   public boolean isDurationEffectTick(int duration, int amplifier) {
      return true;
   }
}
