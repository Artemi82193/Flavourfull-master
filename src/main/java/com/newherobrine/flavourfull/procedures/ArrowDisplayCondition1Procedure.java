package com.newherobrine.flavourfull.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.BlockEntity;

public class ArrowDisplayCondition1Procedure {
    public static boolean execute(LevelAccessor world, double x, double y, double z) {
        BlockPos pos = new BlockPos((int) x, (int) y, (int) z);
        BlockEntity blockEntity = world.getBlockEntity(pos);
        return blockEntity != null
                && blockEntity.getTileData().contains("ready")
                && blockEntity.getTileData().getDouble("ready") == 1.0;
    }
}
