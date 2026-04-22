package com.newherobrine.flavourfull.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.material.MaterialColor;

public class WolffirLeavesBlock extends LeavesBlock {
   public WolffirLeavesBlock() {
      super(Properties.of(Material.LEAVES).sound(SoundType.GRASS).strength(0.2F).noOcclusion().randomTicks());
      this.setRegistryName("wolffir_leaves");
   }

   public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
      return 1;
   }

   public int getFlammability(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
      return 30;
   }

   public int getFireSpreadSpeed(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
      return 60;
   }

   public MaterialColor defaultMaterialColor() {
      return MaterialColor.PLANT;
   }
}
