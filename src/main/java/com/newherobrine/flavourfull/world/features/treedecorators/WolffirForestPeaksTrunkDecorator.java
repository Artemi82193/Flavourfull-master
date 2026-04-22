package com.newherobrine.flavourfull.world.features.treedecorators;

import com.mojang.serialization.Codec;
import java.util.List;
import java.util.Random;
import java.util.function.BiConsumer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.minecraft.world.level.levelgen.feature.treedecorators.TrunkVineDecorator;
import net.minecraftforge.registries.ForgeRegistries;

public class WolffirForestPeaksTrunkDecorator extends TrunkVineDecorator {
   public static final WolffirForestPeaksTrunkDecorator INSTANCE = new WolffirForestPeaksTrunkDecorator();
   public static Codec<WolffirForestPeaksTrunkDecorator> codec = Codec.unit(() -> INSTANCE);
   public static TreeDecoratorType<?> tdt = new TreeDecoratorType(codec);

   protected TreeDecoratorType<?> type() {
      return tdt;
   }

   public void place(
      LevelSimulatedReader levelReader, BiConsumer<BlockPos, BlockState> biConsumer, Random random, List<BlockPos> listBlockPos, List<BlockPos> listBlockPos2
   ) {
      listBlockPos.forEach(blockpos -> {
         if (random.nextInt(3) > 0) {
            BlockPos bp = blockpos.below();
            if (Feature.isAir(levelReader, bp)) {
               biConsumer.accept(blockpos, Blocks.AIR.defaultBlockState());
            }
         }
      });
   }

   static {
      tdt.setRegistryName("wolffir_forest_peaks_tree_trunk_decorator");
      ForgeRegistries.TREE_DECORATOR_TYPES.register(tdt);
   }
}
