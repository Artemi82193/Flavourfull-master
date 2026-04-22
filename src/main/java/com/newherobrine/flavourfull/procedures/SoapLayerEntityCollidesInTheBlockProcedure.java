package com.newherobrine.flavourfull.procedures;

import net.minecraft.world.entity.Entity;

public class SoapLayerEntityCollidesInTheBlockProcedure {
   public static void execute(Entity entity) {
      if (entity != null) {
         double chance = 0.0;
         chance = Math.random();
         if (chance < 0.25) {
            entity.setDeltaMovement(entity.getDeltaMovement().x() * 1.06 + 0.02, entity.getDeltaMovement().y(), entity.getDeltaMovement().z() * 1.06 + 0.02);
         }

         if (chance >= 0.25 && chance < 0.5) {
            entity.setDeltaMovement(entity.getDeltaMovement().x() * 1.06 - 0.02, entity.getDeltaMovement().y(), entity.getDeltaMovement().z() * 1.06 - 0.02);
         }

         if (chance >= 0.5 && chance < 0.75) {
            entity.setDeltaMovement(entity.getDeltaMovement().x() * 1.06 - 0.02, entity.getDeltaMovement().y(), entity.getDeltaMovement().z() * 1.06 + 0.02);
         }

         if (chance >= 0.75) {
            entity.setDeltaMovement(entity.getDeltaMovement().x() * 1.06 + 0.02, entity.getDeltaMovement().y(), entity.getDeltaMovement().z() * 1.06 - 0.02);
         }
      }
   }
}
