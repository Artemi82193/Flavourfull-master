package com.newherobrine.flavourfull.procedures;

import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;

public class SoulBreadFoodEatenProcedure {
   public static void execute(LevelAccessor world, Entity entity) {
      if (entity != null) {
         if (world.getDifficulty() != Difficulty.PEACEFUL && entity instanceof LivingEntity _entity) {
            _entity.hurt(new DamageSource("soul").bypassArmor(), 1.0F);
         }
      }
   }
}
