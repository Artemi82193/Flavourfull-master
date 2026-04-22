package com.newherobrine.flavourfull.procedures;

import javax.annotation.Nullable;
import com.newherobrine.flavourfull.init.FlavourfullModMobEffects;
import com.newherobrine.flavourfull.network.FlavourfullModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent.Finish;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

@EventBusSubscriber
public class PhotosynthesisDebtShrinkProcedure {
   @SubscribeEvent
   public static void onUseItemStart(Finish event) {
      if (event != null && event.getEntity() != null) {
         Entity entity = event.getEntity();
         execute(event, entity, event.getItem());
      }
   }

   public static void execute(Entity entity, ItemStack itemstack) {
      execute(null, entity, itemstack);
   }

   private static void execute(@Nullable Event event, Entity entity, ItemStack itemstack) {
      if (entity != null) {
         if (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(FlavourfullModMobEffects.PHOTOSYNTHESIS) && itemstack.getItem().isEdible()) {
            double _setval = ((FlavourfullModVariables.PlayerVariables)entity.getCapability(FlavourfullModVariables.PLAYER_VARIABLES_CAPABILITY, null)
                     .orElse(new FlavourfullModVariables.PlayerVariables()))
                  .photosynthesis_debt
               - (double)(itemstack.getItem().isEdible() ? itemstack.getItem().getFoodProperties().getNutrition() : 0);
            entity.getCapability(FlavourfullModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
               capability.photosynthesis_debt = _setval;
               capability.syncPlayerVariables(entity);
            });
         }
      }
   }
}
