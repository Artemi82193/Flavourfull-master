package com.newherobrine.flavourfull.procedures;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.LevelAccessor;

public class PeccatumCarduusUpdateTickProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      if (world instanceof ServerLevel _level) {
         _level.sendParticles(ParticleTypes.SOUL, x + 0.5, y, z + 0.5, 5, 0.0, 1.0, 0.0, 0.1);
      }
   }
}
