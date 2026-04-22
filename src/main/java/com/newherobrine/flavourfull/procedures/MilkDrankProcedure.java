package com.newherobrine.flavourfull.procedures;

import javax.annotation.Nullable;
import com.newherobrine.flavourfull.init.FlavourfullModItems;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent.Finish;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

@EventBusSubscriber
public class MilkDrankProcedure {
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
         if (itemstack.getItem() == FlavourfullModItems.MILK_BOTTLE && entity instanceof LivingEntity _entity) {
            _entity.removeAllEffects();
         }
      }
   }
}
