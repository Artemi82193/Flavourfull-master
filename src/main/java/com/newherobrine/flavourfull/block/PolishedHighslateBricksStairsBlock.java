package com.newherobrine.flavourfull.block;

import java.util.Collections;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.storage.loot.LootContext.Builder;

public class PolishedHighslateBricksStairsBlock extends StairBlock {
   public PolishedHighslateBricksStairsBlock() {
      super(
         () -> new Block(Properties.of(Material.STONE).sound(SoundType.STONE).strength(2.0F, 4.0F).requiresCorrectToolForDrops().dynamicShape())
               .defaultBlockState(),
         Properties.of(Material.STONE).sound(SoundType.STONE).strength(2.0F, 4.0F).requiresCorrectToolForDrops().dynamicShape()
      );
      this.setRegistryName("polished_highslate_bricks_stairs");
   }

   public boolean canHarvestBlock(BlockState state, BlockGetter world, BlockPos pos, Player player) {
      return player.getInventory().getSelected().getItem() instanceof TieredItem tieredItem ? tieredItem.getTier().getLevel() >= 0 : false;
   }

   public List<ItemStack> getDrops(BlockState state, Builder builder) {
      List<ItemStack> dropsOriginal = super.getDrops(state, builder);
      return !dropsOriginal.isEmpty() ? dropsOriginal : Collections.singletonList(new ItemStack(this, 1));
   }
}
