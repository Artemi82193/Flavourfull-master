package com.newherobrine.flavourfull.block;

import java.util.Collections;
import java.util.List;
import com.newherobrine.flavourfull.init.FlavourfullModBlocks;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.material.MaterialColor;
import net.minecraft.world.level.storage.loot.LootContext.Builder;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class CinnamonDoorBlock extends DoorBlock {
   public CinnamonDoorBlock() {
      super(Properties.of(Material.WOOD).sound(SoundType.WOOD).strength(3.0F).noOcclusion().isRedstoneConductor((bs, br, bp) -> false));
      this.setRegistryName("cinnamon_door");
   }

   public int getFlammability(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
      return 5;
   }

   public MaterialColor defaultMaterialColor() {
      return MaterialColor.TERRACOTTA_ORANGE;
   }

   public List<ItemStack> getDrops(BlockState state, Builder builder) {
      if (state.getValue(BlockStateProperties.DOUBLE_BLOCK_HALF) != DoubleBlockHalf.LOWER) {
         return Collections.emptyList();
      } else {
         List<ItemStack> dropsOriginal = super.getDrops(state, builder);
         return !dropsOriginal.isEmpty() ? dropsOriginal : Collections.singletonList(new ItemStack(this, 1));
      }
   }

   @OnlyIn(Dist.CLIENT)
   public static void registerRenderLayer() {
      ItemBlockRenderTypes.setRenderLayer(FlavourfullModBlocks.CINNAMON_DOOR, renderType -> renderType == RenderType.cutout());
   }
}
