package com.newherobrine.flavourfull.procedures;

import net.minecraft.world.level.LevelAccessor;

public class WolffirSmallNormalAdditionalGenerationConditionProcedure {
   public static boolean execute(LevelAccessor world, double x, double y, double z) {
      boolean cangrow = false;
      double randomChance = 0.0;
      double sx = 0.0;
      double sy = 0.0;
      double sz = 0.0;
      double randomchancee = 0.0;
      double good = 0.0;
      if (TreeSpawnConditionProcedure.execute(world, x, y, z)) {
         if (!(y < 70.0)) {
            return true;
         }

         if (Math.random() < 0.2) {
            return true;
         }
      }

      return false;
   }
}
