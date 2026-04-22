package com.newherobrine.flavourfull.procedures;

import com.google.common.collect.UnmodifiableIterator;
import java.util.Map.Entry;
import com.newherobrine.flavourfull.init.FlavourfullModBlocks;
import com.newherobrine.flavourfull.init.FlavourfullModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.registries.ForgeRegistries;

public class CornStage6MiddleOnBlockRightClickedProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
      BlockState _bs = FlavourfullModBlocks.CORN_STAGE_4_MIDDLE.defaultBlockState();
      BlockState _bso = world.getBlockState(_bp);
      UnmodifiableIterator var10 = _bso.getValues().entrySet().iterator();

      while (var10.hasNext()) {
         Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var10.next();
         Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
         if (_property != null && _bs.getValue(_property) != null) {
            try {
               _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
            } catch (Exception var14) {
            }
         }
      }

      world.setBlock(_bp, _bs, 3);
      if (world instanceof Level _level) {
         if (!_level.isClientSide()) {
            _level.playSound(
               null,
               new BlockPos((int)x, (int)y, (int)z),
               (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.big_dripleaf.break")),
               SoundSource.BLOCKS,
               1.0F,
               1.0F
            );
         } else {
            _level.playLocalSound(
               x,
               y,
               z,
               (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.big_dripleaf.break")),
               SoundSource.BLOCKS,
               1.0F,
               1.0F,
               false
            );
         }
      }

      if (world instanceof Level _levelx && !_levelx.isClientSide()) {
         ItemEntity entityToSpawn = new ItemEntity(_levelx, x + 0.5, y + 0.5, z + 0.5, new ItemStack(FlavourfullModItems.CORN));
         entityToSpawn.setPickUpDelay(10);
         _levelx.addFreshEntity(entityToSpawn);
      }

      if (world instanceof Level _levelx && !_levelx.isClientSide()) {
         ItemEntity entityToSpawn = new ItemEntity(_levelx, x + 0.5, y + 0.5, z + 0.5, new ItemStack(FlavourfullModItems.CORN));
         entityToSpawn.setPickUpDelay(10);
         _levelx.addFreshEntity(entityToSpawn);
      }

      if (Math.random() <= 0.5 && world instanceof Level _levelx && !_levelx.isClientSide()) {
         ItemEntity entityToSpawn = new ItemEntity(_levelx, x + 0.5, y + 0.5, z + 0.5, new ItemStack(FlavourfullModItems.CORN));
         entityToSpawn.setPickUpDelay(10);
         _levelx.addFreshEntity(entityToSpawn);
      }

      if (Math.random() <= 0.5 && world instanceof Level _levelx && !_levelx.isClientSide()) {
         ItemEntity entityToSpawn = new ItemEntity(_levelx, x + 0.5, y + 0.5, z + 0.5, new ItemStack(FlavourfullModItems.CORN));
         entityToSpawn.setPickUpDelay(10);
         _levelx.addFreshEntity(entityToSpawn);
      }

      if (Math.random() <= 0.03 && world instanceof Level _levelx && !_levelx.isClientSide()) {
         ItemEntity entityToSpawn = new ItemEntity(_levelx, x + 0.5, y + 0.5, z + 0.5, new ItemStack(FlavourfullModItems.POISONOUS_CORN));
         entityToSpawn.setPickUpDelay(10);
         _levelx.addFreshEntity(entityToSpawn);
      }
   }
}
