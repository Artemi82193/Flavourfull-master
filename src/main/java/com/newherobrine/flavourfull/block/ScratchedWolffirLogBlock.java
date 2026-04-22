package com.newherobrine.flavourfull.block;

import java.util.Collections;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.StateDefinition.Builder;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.material.MaterialColor;

public class ScratchedWolffirLogBlock extends Block {
   public static final EnumProperty<Axis> AXIS = BlockStateProperties.AXIS;

   public ScratchedWolffirLogBlock() {
      super(Properties.of(Material.WOOD).sound(SoundType.WOOD).strength(3.0F));
      this.registerDefaultState((BlockState)((BlockState)this.stateDefinition.any()).setValue((Property)AXIS, (Comparable)Axis.Y));
      this.setRegistryName("scratched_wolffir_log");
   }

   public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
      return 15;
   }

   protected void createBlockStateDefinition(Builder<Block, BlockState> builder) {
      builder.add(new Property[]{AXIS});
   }

   public BlockState rotate(BlockState state, Rotation rot) {
      if (rot == Rotation.CLOCKWISE_90 || rot == Rotation.COUNTERCLOCKWISE_90) {
         if ((Axis)state.getValue(AXIS) == Axis.X) {
            return (BlockState)state.setValue((Property)AXIS, (Comparable)Axis.Z);
         }

         if ((Axis)state.getValue(AXIS) == Axis.Z) {
            return (BlockState)state.setValue((Property)AXIS, (Comparable)Axis.X);
         }
      }

      return state;
   }

   public BlockState getStateForPlacement(BlockPlaceContext context) {
      Axis axis = context.getClickedFace().getAxis();
      return (BlockState)this.defaultBlockState().setValue((Property)AXIS, (Comparable)axis);
   }

   public int getFlammability(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
      return 5;
   }

   public MaterialColor defaultMaterialColor() {
      return MaterialColor.COLOR_MAGENTA;
   }

   public List<ItemStack> getDrops(BlockState state, net.minecraft.world.level.storage.loot.LootContext.Builder builder) {
      List<ItemStack> dropsOriginal = super.getDrops(state, builder);
      return !dropsOriginal.isEmpty() ? dropsOriginal : Collections.singletonList(new ItemStack(this, 1));
   }
}
