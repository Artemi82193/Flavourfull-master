package com.newherobrine.flavourfull.block;

import com.newherobrine.flavourfull.init.FlavourfullModBlocks;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.FoliageColor;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.material.MaterialColor;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.ColorHandlerEvent.Block;
import net.minecraftforge.client.event.ColorHandlerEvent.Item;

public class CinnamonLeavesBlock extends LeavesBlock {
   public CinnamonLeavesBlock() {
      super(Properties.of(Material.LEAVES).sound(SoundType.GRASS).strength(0.2F).noOcclusion().randomTicks());
      this.setRegistryName("cinnamon_leaves");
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

   public BlockPathTypes getAiPathNodeType(BlockState state, BlockGetter world, BlockPos pos, Mob entity) {
      return BlockPathTypes.LEAVES;
   }

   @OnlyIn(Dist.CLIENT)
   public static void blockColorLoad(Block event) {
      event.getBlockColors()
         .register(
            (bs, world, pos, index) -> world != null && pos != null ? BiomeColors.getAverageFoliageColor(world, pos) : FoliageColor.getDefaultColor(),
            new net.minecraft.world.level.block.Block[]{FlavourfullModBlocks.CINNAMON_LEAVES}
         );
   }

   @OnlyIn(Dist.CLIENT)
   public static void itemColorLoad(Item event) {
      event.getItemColors().register((stack, index) -> FoliageColor.getDefaultColor(), new ItemLike[]{FlavourfullModBlocks.CINNAMON_LEAVES});
   }
}
