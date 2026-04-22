package com.newherobrine.flavourfull.procedures;

import com.newherobrine.flavourfull.init.FlavourfullModMobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

public class CookedEggFoodEatenProcedure {
   public static void execute(LevelAccessor world, Entity entity) {
      if (entity != null) {
         if (world instanceof Level _lvl && _lvl.isDay() && entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(FlavourfullModMobEffects.PROTEIN, 200, 0));
         }
      }
   }
}
