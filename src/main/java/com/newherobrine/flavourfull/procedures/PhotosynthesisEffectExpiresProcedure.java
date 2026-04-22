package com.newherobrine.flavourfull.procedures;

import com.newherobrine.flavourfull.network.FlavourfullModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public class PhotosynthesisEffectExpiresProcedure {
   public static void execute(Entity entity) {
      if (entity != null) {
         if (entity instanceof Player _player) {
            _player.getFoodData()
               .setFoodLevel(
                  (int)(
                     (double)(entity instanceof Player _plr ? _plr.getFoodData().getFoodLevel() : 0)
                        - ((FlavourfullModVariables.PlayerVariables)entity.getCapability(FlavourfullModVariables.PLAYER_VARIABLES_CAPABILITY, null)
                              .orElse(new FlavourfullModVariables.PlayerVariables()))
                           .photosynthesis_debt
                  )
               );
         }

         double _setval = 0.0;
         entity.getCapability(FlavourfullModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
            capability.photosynthesis_debt = _setval;
            capability.syncPlayerVariables(entity);
         });
      }
   }
}
