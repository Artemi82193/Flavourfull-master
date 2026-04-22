package com.newherobrine.flavourfull.procedures;

import com.newherobrine.flavourfull.init.FlavourfullModMobEffects;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;

public class SpicyOnEffectActiveTickProcedure {
   public static void execute(LevelAccessor world, Entity entity) {
      if (entity != null) {
         if (!world.isClientSide()) {
            if (entity instanceof LivingEntity _entity) {
               _entity.removeEffect(MobEffects.MOVEMENT_SLOWDOWN);
            }

            if (entity instanceof LivingEntity _entity) {
               _entity.removeEffect(MobEffects.DIG_SLOWDOWN);
            }

            if (entity instanceof LivingEntity _entity) {
               _entity.removeEffect(MobEffects.CONFUSION);
            }

            if (entity instanceof LivingEntity _entity) {
               _entity.removeEffect(MobEffects.BLINDNESS);
            }

            if (entity instanceof LivingEntity _entity) {
               _entity.removeEffect(MobEffects.HUNGER);
            }

            if (entity instanceof LivingEntity _entity) {
               _entity.removeEffect(MobEffects.WEAKNESS);
            }

            if (entity instanceof LivingEntity _entity) {
               _entity.removeEffect(MobEffects.POISON);
            }

            if (entity instanceof LivingEntity _entity) {
               _entity.removeEffect(MobEffects.UNLUCK);
            }

            double var10000;
            int var10002;
            label55: {
               entity.getPersistentData().putDouble("spicyHit", entity.getPersistentData().getDouble("spicyHit") + 1.0);
               var10000 = entity.getPersistentData().getDouble("spicyHit");
               if (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(FlavourfullModMobEffects.SPICY)) {
                  var10002 = _livEnt.getEffect(FlavourfullModMobEffects.SPICY).getAmplifier();
                  break label55;
               }

               var10002 = 0;
            }

            if (var10000 % (double)(80 / (var10002 + 1)) == 0.0) {
               if (world.getDifficulty() == Difficulty.EASY && entity instanceof LivingEntity _entity) {
                  _entity.hurt(new DamageSource("spicy").bypassArmor(), 1.0F);
               }

               if (world.getDifficulty() == Difficulty.NORMAL && entity instanceof LivingEntity _entity) {
                  _entity.hurt(new DamageSource("spicy").bypassArmor(), 1.0F);
               }

               if (world.getDifficulty() == Difficulty.HARD && entity instanceof LivingEntity _entity) {
                  _entity.hurt(new DamageSource("spicy").bypassArmor(), 2.0F);
               }
            }
         }
      }
   }
}
