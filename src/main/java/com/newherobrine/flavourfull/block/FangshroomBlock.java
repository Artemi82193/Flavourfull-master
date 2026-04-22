package com.newherobrine.flavourfull.block;

import java.util.Collections;
import java.util.List;
import com.newherobrine.flavourfull.init.FlavourfullModBlocks;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.material.MaterialColor;
import net.minecraft.world.level.storage.loot.LootContext.Builder;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class FangshroomBlock extends FlowerBlock {
   public FangshroomBlock() {
      super(
         MobEffects.CONFUSION,
         100,
         Properties.of(Material.PLANT, MaterialColor.COLOR_LIGHT_BLUE)
            .noCollission()
            .sound(SoundType.GRASS)
            .instabreak()
            .hasPostProcess((bs, br, bp) -> true)
            .emissiveRendering((bs, br, bp) -> true)
            .lightLevel(s -> 4)
      );
      this.setRegistryName("fangshroom");
   }

   public int getEffectDuration() {
      return 100;
   }

   public int getFlammability(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
      return 100;
   }

   public int getFireSpreadSpeed(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
      return 60;
   }

   public List<ItemStack> getDrops(BlockState state, Builder builder) {
      List<ItemStack> dropsOriginal = super.getDrops(state, builder);
      return !dropsOriginal.isEmpty() ? dropsOriginal : Collections.singletonList(new ItemStack(this, 1));
   }

   public boolean mayPlaceOn(BlockState groundState, BlockGetter worldIn, BlockPos pos) {
      return groundState.is(FlavourfullModBlocks.WOLF_MYCELIUM_DAY)
         || groundState.is(FlavourfullModBlocks.WOLF_MYCELIUM_NIGHT)
         || groundState.is(Blocks.MYCELIUM);
   }

   public boolean canSurvive(BlockState blockstate, LevelReader worldIn, BlockPos pos) {
      BlockPos blockpos = pos.below();
      BlockState groundState = worldIn.getBlockState(blockpos);
      return this.mayPlaceOn(groundState, worldIn, blockpos);
   }

   @OnlyIn(Dist.CLIENT)
   public static void registerRenderLayer() {
      ItemBlockRenderTypes.setRenderLayer(FlavourfullModBlocks.FANGSHROOM, renderType -> renderType == RenderType.cutout());
   }
}
