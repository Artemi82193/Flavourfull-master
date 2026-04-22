package com.newherobrine.flavourfull.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;

public class SilkSkinOnEffectActiveTickProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         if (world instanceof Level _lvl
            && _lvl.isDay()
            && world.canSeeSkyFromBelowWater(new BlockPos((int)x, (int)(y + 1.0), (int)z))
            && !entity.isInWaterRainOrBubble()
            && (entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.HEAD) : ItemStack.EMPTY).getItem()
               == Blocks.AIR.asItem()) {
            entity.setSecondsOnFire(1);
         }
      }
   }
}
