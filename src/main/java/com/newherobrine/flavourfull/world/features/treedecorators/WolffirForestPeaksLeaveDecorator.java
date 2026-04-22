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
import net.minecraft.world.level.levelgen.feature.treedecorators.LeaveVineDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.minecraftforge.registries.ForgeRegistries;

public class WolffirForestPeaksLeaveDecorator extends LeaveVineDecorator {
   public static final WolffirForestPeaksLeaveDecorator INSTANCE = new WolffirForestPeaksLeaveDecorator();
   public static Codec<LeaveVineDecorator> codec = Codec.unit(() -> INSTANCE);
   public static TreeDecoratorType<?> tdt = new TreeDecoratorType(codec);

   protected TreeDecoratorType<?> type() {
      return tdt;
   }

   public void place(
      LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> biConsumer, Random random, List<BlockPos> listBlockPos, List<BlockPos> listBlockPos2
   ) {
      listBlockPos2.forEach(blockpos -> {
         if (random.nextInt(4) == 0) {
            BlockPos bp = blockpos.below();
            if (Feature.isAir(level, bp)) {
               addVine(level, bp, biConsumer);
            }
         }
      });
   }

   private static void addVine(LevelSimulatedReader levelReader, BlockPos blockPos, BiConsumer<BlockPos, BlockState> biConsumer) {
      biConsumer.accept(blockPos, Blocks.AIR.defaultBlockState());
      int i = 4;

      for (BlockPos blockpos = blockPos.below(); Feature.isAir(levelReader, blockpos) && i > 0; i--) {
         biConsumer.accept(blockpos, Blocks.AIR.defaultBlockState());
         blockpos = blockpos.below();
      }
   }

   static {
      tdt.setRegistryName("wolffir_forest_peaks_tree_leave_decorator");
      ForgeRegistries.TREE_DECORATOR_TYPES.register(tdt);
   }
}
