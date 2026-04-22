package com.newherobrine.flavourfull.procedures;

import java.util.Random;
import javax.annotation.Nullable;
import com.newherobrine.flavourfull.init.FlavourfullModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.world.BlockEvent.BreakEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

@EventBusSubscriber
public class RowanLeavesBrokenProcedure {
   @SubscribeEvent
   public static void onBlockBreak(BreakEvent event) {
      execute(event, event.getWorld(), (double)event.getPos().getX(), (double)event.getPos().getY(), (double)event.getPos().getZ(), event.getPlayer());
   }

   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      execute(null, world, x, y, z, entity);
   }

   private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.ROWAN_LEAVES
            && (
               ItemTags.getAllTags()
                     .getTagOrEmpty(new ResourceLocation("forge:shears"))
                     .contains((entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY).getItem())
                  || EnchantmentHelper.getItemEnchantmentLevel(
                        Enchantments.SILK_TOUCH, entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY
                     )
                     != 0
            )) {
            BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
            BlockState _bs = Blocks.AIR.defaultBlockState();
            world.setBlock(_bp, _bs, 3);
            if (world instanceof Level _level && !_level.isClientSide()) {
               ItemEntity entityToSpawn = new ItemEntity(_level, x + 0.5, y + 0.5, z + 0.5, new ItemStack(FlavourfullModBlocks.ROWAN_LEAVES));
               entityToSpawn.setPickUpDelay(10);
               _level.addFreshEntity(entityToSpawn);
            }

            ItemStack _ist = entity instanceof LivingEntity _livEntxx ? _livEntxx.getMainHandItem() : ItemStack.EMPTY;
            if (_ist.hurt(1, new Random(), null)) {
               _ist.shrink(1);
               _ist.setDamageValue(0);
            }

            if (event != null && event.isCancelable()) {
               event.setCanceled(true);
            }
         }

         if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.ROWAN_BERRIES_LEAVES
            && (
               ItemTags.getAllTags()
                     .getTagOrEmpty(new ResourceLocation("forge:shears"))
                     .contains((entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY).getItem())
                  || EnchantmentHelper.getItemEnchantmentLevel(
                        Enchantments.SILK_TOUCH, entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY
                     )
                     != 0
            )) {
            BlockPos _bpx = new BlockPos((int)x, (int)y, (int)z);
            BlockState _bsx = Blocks.AIR.defaultBlockState();
            world.setBlock(_bpx, _bsx, 3);
            if (world instanceof Level _level && !_level.isClientSide()) {
               ItemEntity entityToSpawn = new ItemEntity(_level, x + 0.5, y + 0.5, z + 0.5, new ItemStack(FlavourfullModBlocks.ROWAN_BERRIES_LEAVES));
               entityToSpawn.setPickUpDelay(10);
               _level.addFreshEntity(entityToSpawn);
            }

            ItemStack _istx = entity instanceof LivingEntity _livEntxxx ? _livEntxxx.getMainHandItem() : ItemStack.EMPTY;
            if (_istx.hurt(1, new Random(), null)) {
               _istx.shrink(1);
               _istx.setDamageValue(0);
            }

            if (event != null && event.isCancelable()) {
               event.setCanceled(true);
            }
         }
      }
   }
}
