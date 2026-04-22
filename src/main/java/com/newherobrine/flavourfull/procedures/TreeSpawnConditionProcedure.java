package com.newherobrine.flavourfull.procedures;

import java.util.Locale;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class TreeSpawnConditionProcedure {
   public static boolean execute(LevelAccessor world, double x, double y, double z) {
      ItemStack UnderSoil = ItemStack.EMPTY;
      ItemStack Air = ItemStack.EMPTY;
      ItemStack TopSoil = ItemStack.EMPTY;
      String AirTagName = "";
      String TopSoilTagName = "";
      String UnderSoilTagName = "";
      boolean EnableSoilReplacement = false;
      boolean DontSpawnStructure = false;
      boolean EnableTagSupport = false;
      double PositionX2 = 0.0;
      double PositionZ = 0.0;
      double PositionOffsetZ = 0.0;
      double PositionOffsetX = 0.0;
      double StructureSizeZ = 0.0;
      double StructureSizeX = 0.0;
      double PositionX = 0.0;
      EnableSoilReplacement = true;
      EnableTagSupport = true;
      AirTagName = "flavourfull:air";
      UnderSoilTagName = "flavourfull:top_soil";
      TopSoilTagName = "flavourfull:soil";
      TopSoil = new ItemStack(Blocks.GRASS_BLOCK);
      new ItemStack(Blocks.DIRT);
      UnderSoil = new ItemStack(Blocks.AIR);
      PositionOffsetX = x + 0.0;
      PositionOffsetZ = z + 0.0;
      StructureSizeX = 0.0;
      StructureSizeZ = 0.0;
      PositionX = 0.0;
      PositionZ = 0.0;
      PositionX2 = PositionX;
      DontSpawnStructure = false;

      for (int index0 = 0; index0 < (int)StructureSizeZ; index0++) {
         for (int index1 = 0; index1 < (int)StructureSizeX; index1++) {
            if (EnableTagSupport) {
               if ((
                     !BlockTags.getAllTags()
                           .getTagOrEmpty(new ResourceLocation(AirTagName.toLowerCase(Locale.ENGLISH)))
                           .contains(
                              world.getBlockState(new BlockPos((int)(PositionOffsetX + PositionX), (int)(y + 1.0), (int)(PositionOffsetZ + PositionZ)))
                                 .getBlock()
                           )
                        || !BlockTags.getAllTags()
                           .getTagOrEmpty(new ResourceLocation(TopSoilTagName.toLowerCase(Locale.ENGLISH)))
                           .contains(
                              world.getBlockState(new BlockPos((int)(PositionOffsetX + PositionX), (int)y, (int)(PositionOffsetZ + PositionZ))).getBlock()
                           )
                        || !BlockTags.getAllTags()
                           .getTagOrEmpty(new ResourceLocation(UnderSoilTagName.toLowerCase(Locale.ENGLISH)))
                           .contains(
                              world.getBlockState(new BlockPos((int)(PositionOffsetX + PositionX), (int)(y - 1.0), (int)(PositionOffsetZ + PositionZ)))
                                 .getBlock()
                           )
                  )
                  && (
                     !BlockTags.getAllTags()
                           .getTagOrEmpty(new ResourceLocation(AirTagName.toLowerCase(Locale.ENGLISH)))
                           .contains(
                              world.getBlockState(new BlockPos((int)(PositionOffsetX + PositionX), (int)(y + 1.0), (int)(PositionOffsetZ + PositionZ)))
                                 .getBlock()
                           )
                        || !BlockTags.getAllTags()
                           .getTagOrEmpty(new ResourceLocation(AirTagName.toLowerCase(Locale.ENGLISH)))
                           .contains(
                              world.getBlockState(new BlockPos((int)(PositionOffsetX + PositionX), (int)y, (int)(PositionOffsetZ + PositionZ))).getBlock()
                           )
                        || !BlockTags.getAllTags()
                           .getTagOrEmpty(new ResourceLocation(TopSoilTagName.toLowerCase(Locale.ENGLISH)))
                           .contains(
                              world.getBlockState(new BlockPos((int)(PositionOffsetX + PositionX), (int)(y - 1.0), (int)(PositionOffsetZ + PositionZ)))
                                 .getBlock()
                           )
                  )
                  && (
                     !BlockTags.getAllTags()
                           .getTagOrEmpty(new ResourceLocation(TopSoilTagName.toLowerCase(Locale.ENGLISH)))
                           .contains(
                              world.getBlockState(new BlockPos((int)(PositionOffsetX + PositionX), (int)(y + 1.0), (int)(PositionOffsetZ + PositionZ)))
                                 .getBlock()
                           )
                        || !BlockTags.getAllTags()
                           .getTagOrEmpty(new ResourceLocation(UnderSoilTagName.toLowerCase(Locale.ENGLISH)))
                           .contains(
                              world.getBlockState(new BlockPos((int)(PositionOffsetX + PositionX), (int)y, (int)(PositionOffsetZ + PositionZ))).getBlock()
                           )
                        || !BlockTags.getAllTags()
                           .getTagOrEmpty(new ResourceLocation(UnderSoilTagName.toLowerCase(Locale.ENGLISH)))
                           .contains(
                              world.getBlockState(new BlockPos((int)(PositionOffsetX + PositionX), (int)(y - 1.0), (int)(PositionOffsetZ + PositionZ)))
                                 .getBlock()
                           )
                  )) {
                  DontSpawnStructure = true;
                  break;
               }

               DontSpawnStructure = false;
            } else {
               if ((
                     world.getBlockState(new BlockPos((int)(PositionOffsetX + PositionX), (int)(y + 1.0), (int)(PositionOffsetZ + PositionZ))).getBlock()
                           != (Air.getItem() instanceof BlockItem _bixxxxxxxx ? _bixxxxxxxx.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState())
                              .getBlock()
                        || world.getBlockState(new BlockPos((int)(PositionOffsetX + PositionX), (int)y, (int)(PositionOffsetZ + PositionZ))).getBlock()
                           != (TopSoil.getItem() instanceof BlockItem _bixxxxxxx ? _bixxxxxxx.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState())
                              .getBlock()
                        || world.getBlockState(new BlockPos((int)(PositionOffsetX + PositionX), (int)(y - 1.0), (int)(PositionOffsetZ + PositionZ))).getBlock()
                           != (UnderSoil.getItem() instanceof BlockItem _bixxxxxx ? _bixxxxxx.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState())
                              .getBlock()
                  )
                  && (
                     world.getBlockState(new BlockPos((int)(PositionOffsetX + PositionX), (int)(y + 1.0), (int)(PositionOffsetZ + PositionZ))).getBlock()
                           != (Air.getItem() instanceof BlockItem _bixxxxx ? _bixxxxx.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState())
                              .getBlock()
                        || world.getBlockState(new BlockPos((int)(PositionOffsetX + PositionX), (int)y, (int)(PositionOffsetZ + PositionZ))).getBlock()
                           != (Air.getItem() instanceof BlockItem _bixxxx ? _bixxxx.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState()).getBlock()
                        || world.getBlockState(new BlockPos((int)(PositionOffsetX + PositionX), (int)(y - 1.0), (int)(PositionOffsetZ + PositionZ))).getBlock()
                           != (TopSoil.getItem() instanceof BlockItem _bixxx ? _bixxx.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState())
                              .getBlock()
                  )
                  && (
                     world.getBlockState(new BlockPos((int)(PositionOffsetX + PositionX), (int)(y + 1.0), (int)(PositionOffsetZ + PositionZ))).getBlock()
                           != (TopSoil.getItem() instanceof BlockItem _bixx ? _bixx.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState()).getBlock()
                        || world.getBlockState(new BlockPos((int)(PositionOffsetX + PositionX), (int)y, (int)(PositionOffsetZ + PositionZ))).getBlock()
                           != (UnderSoil.getItem() instanceof BlockItem _bix ? _bix.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState()).getBlock()
                        || world.getBlockState(new BlockPos((int)(PositionOffsetX + PositionX), (int)(y - 1.0), (int)(PositionOffsetZ + PositionZ))).getBlock()
                           != (UnderSoil.getItem() instanceof BlockItem _bi ? _bi.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState()).getBlock()
                  )) {
                  DontSpawnStructure = true;
                  break;
               }

               DontSpawnStructure = false;
            }

            PositionX++;
         }

         if (DontSpawnStructure) {
            break;
         }

         PositionX = PositionX2;
         PositionZ++;
      }

      if (DontSpawnStructure) {
         return false;
      } else {
         PositionX = 0.0;
         PositionZ = 0.0;

         for (int index2 = 0; index2 < (int)StructureSizeZ; index2++) {
            for (int index3 = 0; index3 < (int)StructureSizeX; index3++) {
               if (EnableTagSupport) {
                  if (world.getBlockState(new BlockPos((int)(PositionOffsetX + PositionX), (int)(y - 1.0), (int)(PositionOffsetZ + PositionZ))).getBlock()
                     == (TopSoil.getItem() instanceof BlockItem _bi ? _bi.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState()).getBlock()) {
                     BlockPos _bp = new BlockPos((int)(PositionOffsetX + PositionX), (int)(y - 1.0), (int)(PositionOffsetZ + PositionZ));
                     BlockState _bs = UnderSoil.getItem() instanceof BlockItem _bix ? _bix.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState();
                     world.setBlock(_bp, _bs, 3);
                  }
               } else if (BlockTags.getAllTags()
                  .getTagOrEmpty(new ResourceLocation(TopSoilTagName.toLowerCase(Locale.ENGLISH)))
                  .contains(
                     world.getBlockState(new BlockPos((int)(PositionOffsetX + PositionX), (int)(y - 1.0), (int)(PositionOffsetZ + PositionZ))).getBlock()
                  )) {
                  BlockPos _bp = new BlockPos((int)(PositionOffsetX + PositionX), (int)(y - 1.0), (int)(PositionOffsetZ + PositionZ));
                  BlockState _bs = UnderSoil.getItem() instanceof BlockItem _bi ? _bi.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState();
                  world.setBlock(_bp, _bs, 3);
               }

               PositionX++;
            }

            if (DontSpawnStructure) {
               break;
            }

            PositionX = PositionX2;
            PositionZ++;
         }

         return true;
      }
   }
}
