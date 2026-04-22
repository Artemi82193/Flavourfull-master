package com.newherobrine.flavourfull.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.registries.ForgeRegistries;

public class PeccatumCarduusEntityCollidesInTheBlockProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         if (!world.isClientSide()) {
            BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
            BlockEntity _blockEntity = world.getBlockEntity(_bp);
            BlockState _bs = world.getBlockState(_bp);
            if (_blockEntity != null) {
               _blockEntity.getTileData().putDouble("counter1", (new Object() {
                  public double getValue(LevelAccessor world, BlockPos pos, String tag) {
                     BlockEntity blockEntity = world.getBlockEntity(pos);
                     return blockEntity != null ? blockEntity.getTileData().getDouble(tag) : -1.0;
                  }
               }).getValue(world, new BlockPos((int)x, (int)y, (int)z), "counter1") + 1.0);
            }

            if (world instanceof Level _level) {
               _level.sendBlockUpdated(_bp, _bs, _bs, 3);
            }
         }

         if ((new Object() {
            public double getValue(LevelAccessor world, BlockPos pos, String tag) {
               BlockEntity blockEntity = world.getBlockEntity(pos);
               return blockEntity != null ? blockEntity.getTileData().getDouble(tag) : -1.0;
            }
         }).getValue(world, new BlockPos((int)x, (int)y, (int)z), "counter1") % 20.0 == 0.0) {
            if (world.getDifficulty() == Difficulty.EASY && entity instanceof LivingEntity _entity) {
               _entity.hurt(new DamageSource("soul").bypassArmor(), 1.0F);
            }

            if (world.getDifficulty() == Difficulty.NORMAL && entity instanceof LivingEntity _entity) {
               _entity.hurt(new DamageSource("soul").bypassArmor(), 2.0F);
            }

            if (world.getDifficulty() == Difficulty.HARD && entity instanceof LivingEntity _entity) {
               _entity.hurt(new DamageSource("soul").bypassArmor(), 3.0F);
            }

            if (world instanceof Level _level) {
               if (!_level.isClientSide()) {
                  _level.playSound(
                     null,
                     new BlockPos((int)x, (int)y, (int)z),
                     (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("particle.soul_escape")),
                     SoundSource.BLOCKS,
                     1.0F,
                     1.0F
                  );
               } else {
                  _level.playLocalSound(
                     x,
                     y,
                     z,
                     (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("particle.soul_escape")),
                     SoundSource.BLOCKS,
                     1.0F,
                     1.0F,
                     false
                  );
               }
            }
         }
      }
   }
}
