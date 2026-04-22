package com.newherobrine.flavourfull.procedures;

import javax.annotation.Nullable;
import com.newherobrine.flavourfull.init.FlavourfullModMobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent.Finish;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

@EventBusSubscriber
public class SweetnessActiveProcedure {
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
         if (entity instanceof LivingEntity _livEnt
            && _livEnt.hasEffect(FlavourfullModMobEffects.SWEETNESS)
            && itemstack.getItem().isEdible()
            && entity instanceof Player _player) {
            FoodData var10000;
            int var10001;
            int var10002;
            label24: {
               var10000 = _player.getFoodData();
               var10001 = entity instanceof Player _plr ? _plr.getFoodData().getFoodLevel() : 0;
               if (entity instanceof LivingEntity _livEntx && _livEntx.hasEffect(FlavourfullModMobEffects.SWEETNESS)) {
                  var10002 = _livEntx.getEffect(FlavourfullModMobEffects.SWEETNESS).getAmplifier();
                  break label24;
               }

               var10002 = 0;
            }

            var10000.setFoodLevel(var10001 + var10002 + 1);
         }
      }
   }
}
