package com.newherobrine.flavourfull.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Material;
import net.minecraftforge.registries.ForgeRegistries;

public class BlockOfSaltNeighbourBlockChangesProcedure {

    private static final Direction[] HORIZONTAL_DIRECTIONS = {
            Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST
    };

    public static void execute(LevelAccessor world, double x, double y, double z) {
        BlockPos saltPos = new BlockPos((int) x, (int) y, (int) z);

        // Проверяем все 6 сторон
        for (Direction direction : Direction.values()) {
            BlockPos targetPos = saltPos.relative(direction);
            if (isTargetMaterial(world, targetPos)) {
                processBlock(world, targetPos, x, y, z, direction);
            }
        }
    }

    private static boolean isTargetMaterial(LevelAccessor world, BlockPos pos) {
        Material material = world.getBlockState(pos).getMaterial();
        return material == Material.ICE ||
                material == Material.SNOW ||
                material == Material.TOP_SNOW ||
                material == Material.POWDER_SNOW;
    }

    private static void processBlock(LevelAccessor world, BlockPos pos, double x, double y, double z, Direction fromDirection) {
        // Удаляем блок
        world.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);

        // Звук
        if (world instanceof Level level) {
            SoundEvent sound = ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.candle.extinguish"));
            if (sound != null) {
                level.playSound(null, new BlockPos(x, y, z), sound, SoundSource.NEUTRAL, 1.0f, 1.0f);
            }
        }

        // Частицы
        if (world instanceof ServerLevel serverLevel) {
            double px = pos.getX() + 0.5;
            double py = pos.getY() + 0.5;
            double pz = pos.getZ() + 0.5;
            serverLevel.sendParticles(ParticleTypes.CLOUD, px, py, pz, 5, 0.0, 0.0, 0.0, 0.1);
        }

        // Обновляем соседей только если это не верхняя/нижняя сторона
        if (world instanceof Level level && (fromDirection == Direction.NORTH ||
                fromDirection == Direction.EAST ||
                fromDirection == Direction.SOUTH ||
                fromDirection == Direction.WEST)) {
            BlockPos belowPos = pos.below();
            level.updateNeighborsAt(belowPos, level.getBlockState(belowPos).getBlock());
        }
    }
}
