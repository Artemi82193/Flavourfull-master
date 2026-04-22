package com.newherobrine.flavourfull.procedures;

import javax.annotation.Nullable;
import com.newherobrine.flavourfull.init.FlavourfullModMobEffects;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent.Finish;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

@EventBusSubscriber
public class SweetnessAplyProcedure {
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
         if (ItemTags.getAllTags().getTagOrEmpty(new ResourceLocation("forge:sweet_food")).contains(itemstack.getItem())) {
            if (entity instanceof LivingEntity _entity) {
               _entity.addEffect(new MobEffectInstance(FlavourfullModMobEffects.SWEETNESS, 200, 0, false, true));
            }
         } else if (ItemTags.getAllTags().getTagOrEmpty(new ResourceLocation("forge:very_sweet_food")).contains(itemstack.getItem())
            && entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(FlavourfullModMobEffects.SWEETNESS, 400, 1, false, true));
         }
      }
   }
}
