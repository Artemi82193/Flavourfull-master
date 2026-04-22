package com.newherobrine.flavourfull.world.features.treedecorators;

import com.mojang.serialization.Codec;
import java.util.List;
import java.util.Random;
import java.util.function.BiConsumer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Plane;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.treedecorators.CocoaDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.minecraftforge.registries.ForgeRegistries;

public class WolffirForestPeaksFruitDecorator extends CocoaDecorator {
   public static final WolffirForestPeaksFruitDecorator INSTANCE = new WolffirForestPeaksFruitDecorator();
   public static Codec<WolffirForestPeaksFruitDecorator> codec = Codec.unit(() -> INSTANCE);
   public static TreeDecoratorType<?> tdt = new TreeDecoratorType(codec);

   public WolffirForestPeaksFruitDecorator() {
      super(0.2F);
   }

   protected TreeDecoratorType<?> type() {
      return tdt;
   }

   public void place(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> biConsumer, Random random, List<BlockPos> blocks, List<BlockPos> blocks2) {
      if (!(random.nextFloat() >= 0.2F)) {
         int i = blocks.get(0).getY();
         blocks.stream().filter(p_69980_ -> p_69980_.getY() - i <= 2).forEach(p_161728_ -> {
            for (Direction direction : Plane.HORIZONTAL) {
               if (random.nextFloat() <= 0.25F) {
                  Direction direction1 = direction.getOpposite();
                  BlockPos blockpos = p_161728_.offset(direction1.getStepX(), 0, direction1.getStepZ());
                  if (Feature.isAir(level, blockpos)) {
                     biConsumer.accept(blockpos, Blocks.AIR.defaultBlockState());
                  }
               }
            }
         });
      }
   }

   static {
      tdt.setRegistryName("wolffir_forest_peaks_tree_fruit_decorator");
      ForgeRegistries.TREE_DECORATOR_TYPES.register(tdt);
   }
}
