package com.newherobrine.flavourfull.block;

import java.util.Collections;
import java.util.List;
import java.util.Random;
import com.newherobrine.flavourfull.procedures.WolfMyceliumNightUpdateTickProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.material.MaterialColor;
import net.minecraft.world.level.storage.loot.LootContext.Builder;

public class WolfMyceliumNightBlock extends Block {
   public WolfMyceliumNightBlock() {
      super(
         Properties.of(Material.DIRT)
            .sound(SoundType.GRAVEL)
            .strength(0.5F, 0.1F)
            .lightLevel(s -> 1)
            .randomTicks()
            .hasPostProcess((bs, br, bp) -> true)
            .emissiveRendering((bs, br, bp) -> true)
      );
      this.setRegistryName("wolf_mycelium_night");
   }

   public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
      return 15;
   }

   public MaterialColor defaultMaterialColor() {
      return MaterialColor.GRASS;
   }

   public List<ItemStack> getDrops(BlockState state, Builder builder) {
      List<ItemStack> dropsOriginal = super.getDrops(state, builder);
      return !dropsOriginal.isEmpty() ? dropsOriginal : Collections.singletonList(new ItemStack(this, 1));
   }

   public void tick(BlockState blockstate, ServerLevel world, BlockPos pos, Random random) {
      super.tick(blockstate, world, pos, random);
      int x = pos.getX();
      int y = pos.getY();
      int z = pos.getZ();
      WolfMyceliumNightUpdateTickProcedure.execute(world, (double)x, (double)y, (double)z);
   }
}
