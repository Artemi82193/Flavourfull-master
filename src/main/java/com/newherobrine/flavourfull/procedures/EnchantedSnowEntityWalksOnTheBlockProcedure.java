package com.newherobrine.flavourfull.procedures;

import com.google.common.collect.UnmodifiableIterator;
import java.util.Map.Entry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.registries.ForgeRegistries;

public class EnchantedSnowEntityWalksOnTheBlockProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
      BlockState _bs = Blocks.POWDER_SNOW.defaultBlockState();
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
      if (world instanceof ServerLevel _level) {
         _level.sendParticles(ParticleTypes.SNOWFLAKE, x, 1.0 + y, z, 8, 0.0, 0.0, 0.0, 0.18);
      }

      if (world instanceof Level _level) {
         if (!_level.isClientSide()) {
            _level.playSound(
               null,
               new BlockPos((int)x, (int)y, (int)z),
               (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.snow.break")),
               SoundSource.PLAYERS,
               1.0F,
               1.0F
            );
         } else {
            _level.playLocalSound(
               x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.snow.break")), SoundSource.PLAYERS, 1.0F, 1.0F, false
            );
         }
      }

      if (world instanceof Level _levelx) {
         if (!_levelx.isClientSide()) {
            _levelx.playSound(
               null,
               new BlockPos((int)x, (int)y, (int)z),
               (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("flavourfull:ice_crack")),
               SoundSource.PLAYERS,
               1.0F,
               1.0F
            );
         } else {
            _levelx.playLocalSound(
               x,
               y,
               z,
               (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("flavourfull:ice_crack")),
               SoundSource.PLAYERS,
               1.0F,
               1.0F,
               false
            );
         }
      }
   }
}
