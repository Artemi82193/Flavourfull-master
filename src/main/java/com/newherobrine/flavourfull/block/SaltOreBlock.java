package com.newherobrine.flavourfull.block;

import com.newherobrine.flavourfull.procedures.SaltOreBlockDestroyedByPlayerProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Material;

public class SaltOreBlock extends Block {
   public SaltOreBlock() {
      super(Properties.of(Material.STONE).sound(SoundType.STONE).strength(3.0F).requiresCorrectToolForDrops());
      this.setRegistryName("salt_ore");
   }

   public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
      return 15;
   }

   public boolean canHarvestBlock(BlockState state, BlockGetter world, BlockPos pos, Player player) {
      return player.getInventory().getSelected().getItem() instanceof TieredItem tieredItem ? tieredItem.getTier().getLevel() >= 0 : false;
   }

   public boolean removedByPlayer(BlockState blockstate, Level world, BlockPos pos, Player entity, boolean willHarvest, FluidState fluid) {
      boolean retval = super.removedByPlayer(blockstate, world, pos, entity, willHarvest, fluid);
      SaltOreBlockDestroyedByPlayerProcedure.execute(world, (double)pos.getX(), (double)pos.getY(), (double)pos.getZ(), entity);
      return retval;
   }
}
