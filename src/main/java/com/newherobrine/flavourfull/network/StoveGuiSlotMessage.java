package com.newherobrine.flavourfull.network;

import java.util.HashMap;
import java.util.function.Supplier;
import com.newherobrine.flavourfull.FlavourfullMod;
import com.newherobrine.flavourfull.procedures.ResetReadyProcedure;
import com.newherobrine.flavourfull.world.inventory.StoveGuiMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fmllegacy.network.NetworkEvent.Context;

@EventBusSubscriber(
   bus = Bus.MOD
)
public class StoveGuiSlotMessage {
   private final int slotID;
   private final int x;
   private final int y;
   private final int z;
   private final int changeType;
   private final int meta;

   public StoveGuiSlotMessage(int slotID, int x, int y, int z, int changeType, int meta) {
      this.slotID = slotID;
      this.x = x;
      this.y = y;
      this.z = z;
      this.changeType = changeType;
      this.meta = meta;
   }

   public StoveGuiSlotMessage(FriendlyByteBuf buffer) {
      this.slotID = buffer.readInt();
      this.x = buffer.readInt();
      this.y = buffer.readInt();
      this.z = buffer.readInt();
      this.changeType = buffer.readInt();
      this.meta = buffer.readInt();
   }

   public static void buffer(StoveGuiSlotMessage message, FriendlyByteBuf buffer) {
      buffer.writeInt(message.slotID);
      buffer.writeInt(message.x);
      buffer.writeInt(message.y);
      buffer.writeInt(message.z);
      buffer.writeInt(message.changeType);
      buffer.writeInt(message.meta);
   }

   public static void handler(StoveGuiSlotMessage message, Supplier<Context> contextSupplier) {
      Context context = contextSupplier.get();
      context.enqueueWork(() -> {
         Player entity = context.getSender();
         int slotID = message.slotID;
         int changeType = message.changeType;
         int meta = message.meta;
         int x = message.x;
         int y = message.y;
         int z = message.z;
         handleSlotAction(entity, slotID, changeType, meta, x, y, z);
      });
      context.setPacketHandled(true);
   }

   public static void handleSlotAction(Player entity, int slotID, int changeType, int meta, int x, int y, int z) {
      Level world = entity.level;
      HashMap guistate = StoveGuiMenu.guistate;
      if (world.hasChunkAt(new BlockPos(x, y, z))) {
         if (slotID == 0 && changeType == 1) {
            ResetReadyProcedure.execute(world, (double)x, (double)y, (double)z);
         }

         if (slotID == 0 && changeType == 2) {
            ResetReadyProcedure.execute(world, (double)x, (double)y, (double)z);
         }

         if (slotID == 1 && changeType == 1) {
            ResetReadyProcedure.execute(world, (double)x, (double)y, (double)z);
         }

         if (slotID == 1 && changeType == 2) {
            ResetReadyProcedure.execute(world, (double)x, (double)y, (double)z);
         }

         if (slotID == 2 && changeType == 1) {
            ResetReadyProcedure.execute(world, (double)x, (double)y, (double)z);
         }

         if (slotID == 2 && changeType == 2) {
            ResetReadyProcedure.execute(world, (double)x, (double)y, (double)z);
         }

         if (slotID == 3 && changeType == 1) {
            ResetReadyProcedure.execute(world, (double)x, (double)y, (double)z);
         }

         if (slotID == 3 && changeType == 2) {
            ResetReadyProcedure.execute(world, (double)x, (double)y, (double)z);
         }

         if (slotID == 4 && changeType == 1) {
            ResetReadyProcedure.execute(world, (double)x, (double)y, (double)z);
         }

         if (slotID == 4 && changeType == 2) {
            ResetReadyProcedure.execute(world, (double)x, (double)y, (double)z);
         }

         if (slotID == 5 && changeType == 1) {
            ResetReadyProcedure.execute(world, (double)x, (double)y, (double)z);
         }

         if (slotID == 5 && changeType == 2) {
            ResetReadyProcedure.execute(world, (double)x, (double)y, (double)z);
         }

         if (slotID == 6 && changeType == 1) {
            ResetReadyProcedure.execute(world, (double)x, (double)y, (double)z);
         }

         if (slotID == 6 && changeType == 2) {
            ResetReadyProcedure.execute(world, (double)x, (double)y, (double)z);
         }

         if (slotID == 7 && changeType == 1) {
            ResetReadyProcedure.execute(world, (double)x, (double)y, (double)z);
         }

         if (slotID == 7 && changeType == 2) {
            ResetReadyProcedure.execute(world, (double)x, (double)y, (double)z);
         }
      }
   }

   @SubscribeEvent
   public static void registerMessage(FMLCommonSetupEvent event) {
      FlavourfullMod.addNetworkMessage(StoveGuiSlotMessage.class, StoveGuiSlotMessage::buffer, StoveGuiSlotMessage::new, StoveGuiSlotMessage::handler);
   }
}
