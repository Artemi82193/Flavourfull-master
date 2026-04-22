package com.newherobrine.flavourfull.procedures;

import javax.annotation.Nullable;
import com.newherobrine.flavourfull.init.FlavourfullModMobEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.PlayerTickEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

@EventBusSubscriber
public class EternalColdAmplyProcedure {
   @SubscribeEvent
   public static void onPlayerTick(PlayerTickEvent event) {
      if (event.phase == Phase.END) {
         Entity entity = event.player;
         execute(event, entity.level, entity.getX(), entity.getY(), entity.getZ(), entity);
      }
   }

   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      execute(null, world, x, y, z, entity);
   }

   private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         double sx = 0.0;
         if (new ResourceLocation("flavourfull:frosty_mountain_valley").equals(world.getBiome(new BlockPos((int)x, (int)y, (int)z)).getRegistryName())) {
            sx = 0.0;
            if ((entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.FEET) : ItemStack.EMPTY).getItem()
               == Items.LEATHER_BOOTS) {
               sx++;
            }

            if ((entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.LEGS) : ItemStack.EMPTY).getItem()
               == Items.LEATHER_LEGGINGS) {
               sx++;
            }

            if ((entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.CHEST) : ItemStack.EMPTY).getItem()
               == Items.LEATHER_CHESTPLATE) {
               sx++;
            }

            if ((entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.HEAD) : ItemStack.EMPTY).getItem()
               == Items.LEATHER_HELMET) {
               sx++;
            }

            if (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(FlavourfullModMobEffects.HEAT_UP)) {
               sx += 2.0;
            }

            if (sx <= 2.0) {
               if (world instanceof Level _lvl && _lvl.isDay()) {
                  if (world.getLevelData().isRaining() || world.getLevelData().isThundering()) {
                     if (entity instanceof LivingEntity _entity) {
                        _entity.addEffect(new MobEffectInstance(FlavourfullModMobEffects.ETERNAL_COLD, 25, 0, true, true));
                     }

                     if (entity.isInWaterOrBubble() && entity instanceof LivingEntity _entity) {
                        _entity.addEffect(new MobEffectInstance(FlavourfullModMobEffects.ETERNAL_COLD, 25, 1, true, true));
                        return;
                     }
                  }

                  return;
               }

               if (entity instanceof LivingEntity _entity) {
                  _entity.addEffect(new MobEffectInstance(FlavourfullModMobEffects.ETERNAL_COLD, 25, 0, true, true));
               }

               if (world.getLevelData().isRaining() || world.getLevelData().isThundering()) {
                  if (entity instanceof LivingEntity _entity) {
                     _entity.addEffect(new MobEffectInstance(FlavourfullModMobEffects.ETERNAL_COLD, 25, 1, true, true));
                  }

                  if (entity.isInWaterOrBubble() && entity instanceof LivingEntity _entity) {
                     _entity.addEffect(new MobEffectInstance(FlavourfullModMobEffects.ETERNAL_COLD, 25, 2, true, true));
                  }
               }
            }
         }
      }
   }
}
