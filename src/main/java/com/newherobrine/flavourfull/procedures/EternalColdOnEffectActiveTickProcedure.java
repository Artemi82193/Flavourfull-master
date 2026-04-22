package com.newherobrine.flavourfull.procedures;

import com.newherobrine.flavourfull.init.FlavourfullModMobEffects;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class EternalColdOnEffectActiveTickProcedure {
   public static void execute(Entity entity) {
      if (entity != null) {
         entity.setDeltaMovement(entity.getDeltaMovement().x() * 0.8, entity.getDeltaMovement().y(), entity.getDeltaMovement().z() * 0.8);
         entity.getPersistentData().putDouble("eternal_cold", entity.getPersistentData().getDouble("eternal_cold") + 1.0);
         if (entity.getPersistentData().getDouble("eternal_cold") % 40.0 == 0.0) {
            int var10004;
            label17: {
               if (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(FlavourfullModMobEffects.ETERNAL_COLD)) {
                  var10004 = _livEnt.getEffect(FlavourfullModMobEffects.ETERNAL_COLD).getAmplifier();
                  break label17;
               }

               var10004 = 0;
            }

            entity.hurt(DamageSource.FREEZE, (float)(1 * (1 + var10004)));
         }
      }
   }
}
