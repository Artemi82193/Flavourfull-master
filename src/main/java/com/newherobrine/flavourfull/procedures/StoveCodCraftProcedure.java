package com.newherobrine.flavourfull.procedures;

import com.newherobrine.flavourfull.init.FlavourfullModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.registries.ForgeRegistries;

public class StoveCodCraftProcedure {

    public static void execute(LevelAccessor world, double x, double y, double z) {
        if (world.isClientSide()) return;

        BlockPos stovePos = new BlockPos((int) x, (int) y, (int) z);
        BlockEntity blockEntity = world.getBlockEntity(stovePos);
        if (blockEntity == null) return;

        // Проверяем наличие капабилити
        if (!blockEntity.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY).isPresent()) return;

        IItemHandlerModifiable itemHandler = (IItemHandlerModifiable) blockEntity.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY).resolve().get();

        // Ищем COD и HERBAL_SPICES
        int codSlot = findItem(itemHandler, Items.COD, 0, 6);
        int spiceSlot = findItem(itemHandler, FlavourfullModItems.HERBAL_SPICES, 0, 6);

        if (codSlot == -1 || spiceSlot == -1) return;

        // Проверка масла
        ItemStack oilStack = itemHandler.getStackInSlot(6);
        boolean hasOil = ItemTags.getAllTags().getTagOrEmpty(new ResourceLocation("flavourfull:oil")).contains(oilStack.getItem()) ||
                ItemTags.getAllTags().getTagOrEmpty(new ResourceLocation("flavourfull:bottled_oil")).contains(oilStack.getItem());

        if (!hasOil) return;

        // Выходной слот
        ItemStack output = itemHandler.getStackInSlot(8);
        boolean canOutput = output.isEmpty() || (output.getItem() == Items.COOKED_COD && output.getCount() < 64);

        if (!canOutput) return;

        // Увеличиваем прогресс
        double ready = getReadyValue(blockEntity);
        ready++;
        setReadyValue(blockEntity, ready, world, x, y, z);

        if (ready >= 12.0) {
            // Готовим
            itemHandler.extractItem(codSlot, 1, false);
            itemHandler.extractItem(spiceSlot, 1, false);

            if (ItemTags.getAllTags().getTagOrEmpty(new ResourceLocation("flavourfull:bottled_oil")).contains(oilStack.getItem())) {
                int bottleSlot = findAirOrBottle(itemHandler);
                if (bottleSlot != -1) {
                    ItemStack bottle = itemHandler.getStackInSlot(bottleSlot);
                    if (bottle.isEmpty()) {
                        itemHandler.setStackInSlot(bottleSlot, new ItemStack(Items.GLASS_BOTTLE));
                    } else {
                        bottle.grow(1);
                    }
                }
                itemHandler.extractItem(6, 1, false);
            }

            output.grow(1);
            itemHandler.setStackInSlot(8, output);

            // Звук
            if (world instanceof Level level) {
                SoundEvent sound = ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.brewing_stand.brew"));
                if (sound != null) {
                    level.playSound(null, stovePos, sound, SoundSource.BLOCKS, 1.0f, 1.0f);
                }
            }

            // Сбрасываем прогресс
            setReadyValue(blockEntity, 0.0, world, x, y, z);
        }
    }

    private static int findItem(IItemHandlerModifiable handler, net.minecraft.world.item.Item item, int start, int end) {
        for (int i = start; i < end; i++) {
            if (handler.getStackInSlot(i).is(item)) {
                return i;
            }
        }
        return -1;
    }

    private static int findAirOrBottle(IItemHandlerModifiable handler) {
        for (int i = 0; i < 6; i++) {
            ItemStack stack = handler.getStackInSlot(i);
            if (stack.isEmpty() || stack.is(Items.GLASS_BOTTLE)) {
                return i;
            }
        }
        return -1;
    }

    private static double getReadyValue(BlockEntity blockEntity) {
        return blockEntity.getTileData().contains("ready") ? blockEntity.getTileData().getDouble("ready") : 0.0;
    }

    private static void setReadyValue(BlockEntity blockEntity, double value, LevelAccessor world, double x, double y, double z) {
        blockEntity.getTileData().putDouble("ready", value);
        if (world instanceof Level level) {
            BlockPos pos = new BlockPos((int) x, (int) y, (int) z);
            level.sendBlockUpdated(pos, level.getBlockState(pos), level.getBlockState(pos), 3);
        }
    }
}
