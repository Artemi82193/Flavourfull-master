package com.newherobrine.flavourfull.network;

import java.util.function.Supplier;
import com.newherobrine.flavourfull.FlavourfullMod;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.entity.player.PlayerEvent.Clone;
import net.minecraftforge.event.entity.player.PlayerEvent.PlayerChangedDimensionEvent;
import net.minecraftforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent;
import net.minecraftforge.event.entity.player.PlayerEvent.PlayerRespawnEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fmllegacy.network.PacketDistributor;
import net.minecraftforge.fmllegacy.network.NetworkEvent.Context;

@EventBusSubscriber(
   bus = Bus.MOD
)
public class FlavourfullModVariables {
   public static final Capability<FlavourfullModVariables.PlayerVariables> PLAYER_VARIABLES_CAPABILITY = CapabilityManager.get(
      new CapabilityToken<FlavourfullModVariables.PlayerVariables>() {
      }
   );

   @SubscribeEvent
   public static void init(FMLCommonSetupEvent event) {
      FlavourfullMod.addNetworkMessage(
         FlavourfullModVariables.PlayerVariablesSyncMessage.class,
         FlavourfullModVariables.PlayerVariablesSyncMessage::buffer,
         FlavourfullModVariables.PlayerVariablesSyncMessage::new,
         FlavourfullModVariables.PlayerVariablesSyncMessage::handler
      );
   }

   @SubscribeEvent
   public static void init(RegisterCapabilitiesEvent event) {
      event.register(FlavourfullModVariables.PlayerVariables.class);
   }

   @EventBusSubscriber
   public static class EventBusVariableHandlers {
      @SubscribeEvent
      public static void onPlayerLoggedInSyncPlayerVariables(PlayerLoggedInEvent event) {
         if (!event.getPlayer().level.isClientSide()) {
            ((FlavourfullModVariables.PlayerVariables)event.getPlayer()
                  .getCapability(FlavourfullModVariables.PLAYER_VARIABLES_CAPABILITY, null)
                  .orElse(new FlavourfullModVariables.PlayerVariables()))
               .syncPlayerVariables(event.getPlayer());
         }
      }

      @SubscribeEvent
      public static void onPlayerRespawnedSyncPlayerVariables(PlayerRespawnEvent event) {
         if (!event.getPlayer().level.isClientSide()) {
            ((FlavourfullModVariables.PlayerVariables)event.getPlayer()
                  .getCapability(FlavourfullModVariables.PLAYER_VARIABLES_CAPABILITY, null)
                  .orElse(new FlavourfullModVariables.PlayerVariables()))
               .syncPlayerVariables(event.getPlayer());
         }
      }

      @SubscribeEvent
      public static void onPlayerChangedDimensionSyncPlayerVariables(PlayerChangedDimensionEvent event) {
         if (!event.getPlayer().level.isClientSide()) {
            ((FlavourfullModVariables.PlayerVariables)event.getPlayer()
                  .getCapability(FlavourfullModVariables.PLAYER_VARIABLES_CAPABILITY, null)
                  .orElse(new FlavourfullModVariables.PlayerVariables()))
               .syncPlayerVariables(event.getPlayer());
         }
      }

      @SubscribeEvent
      public static void clonePlayer(Clone event) {
         event.getOriginal().revive();
         FlavourfullModVariables.PlayerVariables original = (FlavourfullModVariables.PlayerVariables)event.getOriginal()
            .getCapability(FlavourfullModVariables.PLAYER_VARIABLES_CAPABILITY, null)
            .orElse(new FlavourfullModVariables.PlayerVariables());
         FlavourfullModVariables.PlayerVariables clone = (FlavourfullModVariables.PlayerVariables)event.getEntity()
            .getCapability(FlavourfullModVariables.PLAYER_VARIABLES_CAPABILITY, null)
            .orElse(new FlavourfullModVariables.PlayerVariables());
         clone.photosynthesis_debt = original.photosynthesis_debt;
         if (!event.isWasDeath()) {
         }
      }
   }

   public static class PlayerVariables {
      public double photosynthesis_debt = 0.0;

      public void syncPlayerVariables(Entity entity) {
         if (entity instanceof ServerPlayer serverPlayer) {
            FlavourfullMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> serverPlayer), new FlavourfullModVariables.PlayerVariablesSyncMessage(this));
         }
      }

      public Tag writeNBT() {
         CompoundTag nbt = new CompoundTag();
         nbt.putDouble("photosynthesis_debt", this.photosynthesis_debt);
         return nbt;
      }

      public void readNBT(Tag Tag) {
         CompoundTag nbt = (CompoundTag)Tag;
         this.photosynthesis_debt = nbt.getDouble("photosynthesis_debt");
      }
   }

   @EventBusSubscriber
   private static class PlayerVariablesProvider implements ICapabilitySerializable<Tag> {
      private final FlavourfullModVariables.PlayerVariables playerVariables = new FlavourfullModVariables.PlayerVariables();
      private final LazyOptional<FlavourfullModVariables.PlayerVariables> instance = LazyOptional.of(() -> this.playerVariables);

      @SubscribeEvent
      public static void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
         if (event.getObject() instanceof Player && !(event.getObject() instanceof FakePlayer)) {
            event.addCapability(new ResourceLocation("flavourfull", "player_variables"), new FlavourfullModVariables.PlayerVariablesProvider());
         }
      }

      public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
         return cap == FlavourfullModVariables.PLAYER_VARIABLES_CAPABILITY ? this.instance.cast() : LazyOptional.empty();
      }

      public Tag serializeNBT() {
         return this.playerVariables.writeNBT();
      }

      public void deserializeNBT(Tag nbt) {
         this.playerVariables.readNBT(nbt);
      }
   }

   public static class PlayerVariablesSyncMessage {
      public FlavourfullModVariables.PlayerVariables data;

      public PlayerVariablesSyncMessage(FriendlyByteBuf buffer) {
         this.data = new FlavourfullModVariables.PlayerVariables();
         this.data.readNBT(buffer.readNbt());
      }

      public PlayerVariablesSyncMessage(FlavourfullModVariables.PlayerVariables data) {
         this.data = data;
      }

      public static void buffer(FlavourfullModVariables.PlayerVariablesSyncMessage message, FriendlyByteBuf buffer) {
         buffer.writeNbt((CompoundTag)message.data.writeNBT());
      }

      public static void handler(FlavourfullModVariables.PlayerVariablesSyncMessage message, Supplier<Context> contextSupplier) {
         Context context = contextSupplier.get();
         context.enqueueWork(
            () -> {
               if (!context.getDirection().getReceptionSide().isServer()) {
                  FlavourfullModVariables.PlayerVariables variables = (FlavourfullModVariables.PlayerVariables)Minecraft.getInstance()
                     .player
                     .getCapability(FlavourfullModVariables.PLAYER_VARIABLES_CAPABILITY, null)
                     .orElse(new FlavourfullModVariables.PlayerVariables());
                  variables.photosynthesis_debt = message.data.photosynthesis_debt;
               }
            }
         );
         context.setPacketHandled(true);
      }
   }
}
