package com.newherobrine.flavourfull.procedures;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;

public class PufferfishSushiFoodEatenProcedure {
   public static void execute(LevelAccessor world, Entity entity) {
      if (entity != null) {
         double randomChance = 0.0;
         if (!world.isClientSide()) {
            if (Math.random() < 0.1) {
               if (entity instanceof LivingEntity _entity) {
                  _entity.removeEffect(MobEffects.DAMAGE_RESISTANCE);
               }

               if (entity instanceof LivingEntity _entity) {
                  _entity.addEffect(new MobEffectInstance(MobEffects.HUNGER, 220, 2));
               }

               if (entity instanceof LivingEntity _entity) {
                  _entity.addEffect(new MobEffectInstance(MobEffects.POISON, 220, 0));
               }

               if (entity instanceof LivingEntity _entity) {
                  _entity.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 600, 0));
               }
            } else if (entity instanceof LivingEntity _entity) {
               _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 600, 2));
            }
         }
      }
   }
}
