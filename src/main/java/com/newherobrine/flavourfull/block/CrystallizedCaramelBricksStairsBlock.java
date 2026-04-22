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
import net.minecraft.world.level.material.MaterialColor;
import net.minecraft.world.level.storage.loot.LootContext.Builder;

public class CrystallizedCaramelBricksStairsBlock extends StairBlock {
   public CrystallizedCaramelBricksStairsBlock() {
      super(
         () -> new Block(Properties.of(Material.STONE).sound(SoundType.GLASS).strength(2.0F).requiresCorrectToolForDrops().friction(0.98F).dynamicShape())
               .defaultBlockState(),
         Properties.of(Material.STONE).sound(SoundType.GLASS).strength(2.0F).requiresCorrectToolForDrops().friction(0.98F).dynamicShape()
      );
      this.setRegistryName("crystallized_caramel_bricks_stairs");
   }

   public MaterialColor defaultMaterialColor() {
      return MaterialColor.TERRACOTTA_ORANGE;
   }

   public boolean canHarvestBlock(BlockState state, BlockGetter world, BlockPos pos, Player player) {
      return player.getInventory().getSelected().getItem() instanceof TieredItem tieredItem ? tieredItem.getTier().getLevel() >= 1 : false;
   }

   public List<ItemStack> getDrops(BlockState state, Builder builder) {
      List<ItemStack> dropsOriginal = super.getDrops(state, builder);
      return !dropsOriginal.isEmpty() ? dropsOriginal : Collections.singletonList(new ItemStack(this, 1));
   }
}
