package com.newherobrine.flavourfull.procedures;

import com.newherobrine.flavourfull.init.FlavourfullModMobEffects;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class WeirdSandwichFoodEatenProcedure {
   public static void execute(Entity entity) {
      if (entity != null) {
         if (entity instanceof LivingEntity _entity) {
            _entity.hurt(new DamageSource("soul").bypassArmor(), 8.0F);
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(FlavourfullModMobEffects.PROTEIN, 600, 0));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(FlavourfullModMobEffects.INSTABILITY, 2400, 0));
         }
      }
   }
}
