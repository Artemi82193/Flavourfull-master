package com.newherobrine.flavourfull.block;

import com.newherobrine.flavourfull.init.FlavourfullModBlocks;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.material.MaterialColor;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class FrozenTallGrassBlock extends FlowerBlock {
   public FrozenTallGrassBlock() {
      super(MobEffects.MOVEMENT_SPEED, 100, Properties.of(Material.PLANT, MaterialColor.SNOW).noCollission().sound(SoundType.GLASS).instabreak().noDrops());
      this.setRegistryName("frozen_grass");
   }

   public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
      return box(2.0, 0.0, 2.0, 14.0, 14.0, 14.0);
   }

   public int getEffectDuration() {
      return 100;
   }

   public boolean canBeReplaced(BlockState state, BlockPlaceContext useContext) {
      return useContext.getItemInHand().getItem() != this.asItem();
   }

   public boolean mayPlaceOn(BlockState groundState, BlockGetter worldIn, BlockPos pos) {
      return groundState.is(Blocks.SNOW_BLOCK)
         || groundState.is(Blocks.POWDER_SNOW)
         || groundState.is(Blocks.ICE)
         || groundState.is(Blocks.PACKED_ICE)
         || groundState.is(Blocks.BLUE_ICE);
   }

   public boolean canSurvive(BlockState blockstate, LevelReader worldIn, BlockPos pos) {
      BlockPos blockpos = pos.below();
      BlockState groundState = worldIn.getBlockState(blockpos);
      return this.mayPlaceOn(groundState, worldIn, blockpos);
   }

   @OnlyIn(Dist.CLIENT)
   public static void registerRenderLayer() {
      ItemBlockRenderTypes.setRenderLayer(FlavourfullModBlocks.FROZEN_GRASS, renderType -> renderType == RenderType.cutout());
   }
}
