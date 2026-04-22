package com.newherobrine.flavourfull.procedures;

import com.newherobrine.flavourfull.network.FlavourfullModVariables;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;

public class PhotosynthesisOnEffectActiveTickProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         if ((entity instanceof Player _plr ? _plr.getFoodData().getFoodLevel() : 0) < 20
            && (
               world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getLightEmission(world, new BlockPos((int)x, (int)y, (int)z)) >= 7
                  || world.getMaxLocalRawBrightness(new BlockPos((int)x, (int)y, (int)z)) >= 7
            )) {
            if (entity instanceof Player _player) {
               _player.getFoodData().setFoodLevel((entity instanceof Player _plrx ? _plrx.getFoodData().getFoodLevel() : 0) + 1);
            }

            double _setval = ((FlavourfullModVariables.PlayerVariables)entity.getCapability(FlavourfullModVariables.PLAYER_VARIABLES_CAPABILITY, null)
                     .orElse(new FlavourfullModVariables.PlayerVariables()))
                  .photosynthesis_debt
               + 1.0;
            entity.getCapability(FlavourfullModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
               capability.photosynthesis_debt = _setval;
               capability.syncPlayerVariables(entity);
            });
         }

         if (((FlavourfullModVariables.PlayerVariables)entity.getCapability(FlavourfullModVariables.PLAYER_VARIABLES_CAPABILITY, null)
                  .orElse(new FlavourfullModVariables.PlayerVariables()))
               .photosynthesis_debt
            > 20.0) {
            double _setval = 20.0;
            entity.getCapability(FlavourfullModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
               capability.photosynthesis_debt = _setval;
               capability.syncPlayerVariables(entity);
            });
         }

         if (((FlavourfullModVariables.PlayerVariables)entity.getCapability(FlavourfullModVariables.PLAYER_VARIABLES_CAPABILITY, null)
                  .orElse(new FlavourfullModVariables.PlayerVariables()))
               .photosynthesis_debt
            < 0.0) {
            double _setval = 0.0;
            entity.getCapability(FlavourfullModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
               capability.photosynthesis_debt = _setval;
               capability.syncPlayerVariables(entity);
            });
         }
      }
   }
}
