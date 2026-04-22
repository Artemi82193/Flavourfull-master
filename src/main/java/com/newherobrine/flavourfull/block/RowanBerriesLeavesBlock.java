package com.newherobrine.flavourfull.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.Material;

public class RowanBerriesLeavesBlock extends LeavesBlock {
   public RowanBerriesLeavesBlock() {
      super(Properties.of(Material.LEAVES).sound(SoundType.GRASS).strength(0.2F).noOcclusion().randomTicks());
      this.setRegistryName("rowan_berries_leaves");
   }

   public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
      return 1;
   }

   public int getFlammability(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
      return 30;
   }
}
