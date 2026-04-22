package com.newherobrine.flavourfull.block;

import com.newherobrine.flavourfull.procedures.EnchantedSnowEntityWalksOnTheBlockProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.material.MaterialColor;

public class EnchantedSnowBlock extends Block {
   public EnchantedSnowBlock() {
      super(Properties.of(Material.POWDER_SNOW).sound(SoundType.SNOW).strength(0.2F).requiresCorrectToolForDrops());
      this.setRegistryName("enchanted_snow");
   }

   public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
      return 15;
   }

   public MaterialColor defaultMaterialColor() {
      return MaterialColor.SNOW;
   }

   public boolean canHarvestBlock(BlockState state, BlockGetter world, BlockPos pos, Player player) {
      return player.getInventory().getSelected().getItem() instanceof TieredItem tieredItem ? tieredItem.getTier().getLevel() >= 0 : false;
   }

   public void entityInside(BlockState blockstate, Level world, BlockPos pos, Entity entity) {
      super.entityInside(blockstate, world, pos, entity);
      EnchantedSnowEntityWalksOnTheBlockProcedure.execute(world, (double)pos.getX(), (double)pos.getY(), (double)pos.getZ());
   }

   public void stepOn(Level world, BlockPos pos, BlockState blockstate, Entity entity) {
      super.stepOn(world, pos, blockstate, entity);
      EnchantedSnowEntityWalksOnTheBlockProcedure.execute(world, (double)pos.getX(), (double)pos.getY(), (double)pos.getZ());
   }
}
