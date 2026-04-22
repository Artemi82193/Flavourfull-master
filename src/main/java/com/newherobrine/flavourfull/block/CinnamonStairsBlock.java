package com.newherobrine.flavourfull.block;

import java.util.Collections;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.material.MaterialColor;
import net.minecraft.world.level.storage.loot.LootContext.Builder;

public class CinnamonStairsBlock extends StairBlock {
   public CinnamonStairsBlock() {
      super(
         () -> new Block(Properties.of(Material.WOOD).sound(SoundType.WOOD).strength(2.0F, 3.0F).dynamicShape()).defaultBlockState(),
         Properties.of(Material.WOOD).sound(SoundType.WOOD).strength(2.0F, 3.0F).dynamicShape()
      );
      this.setRegistryName("cinnamon_stairs");
   }

   public int getFlammability(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
      return 5;
   }

   public MaterialColor defaultMaterialColor() {
      return MaterialColor.TERRACOTTA_ORANGE;
   }

   public List<ItemStack> getDrops(BlockState state, Builder builder) {
      List<ItemStack> dropsOriginal = super.getDrops(state, builder);
      return !dropsOriginal.isEmpty() ? dropsOriginal : Collections.singletonList(new ItemStack(this, 1));
   }
}
