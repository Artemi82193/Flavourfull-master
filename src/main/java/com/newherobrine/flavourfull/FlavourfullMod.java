package com.newherobrine.flavourfull;

import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;
import com.newherobrine.flavourfull.init.FlavourfullModTabs;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fmllegacy.network.NetworkRegistry;
import net.minecraftforge.fmllegacy.network.NetworkEvent.Context;
import net.minecraftforge.fmllegacy.network.simple.SimpleChannel;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod("flavourfull")
public class FlavourfullMod {
   public static final Logger LOGGER = LogManager.getLogger(FlavourfullMod.class);
   public static final String MODID = "flavourfull";
   private static final String PROTOCOL_VERSION = "1";
   public static final SimpleChannel PACKET_HANDLER = NetworkRegistry.newSimpleChannel(
      new ResourceLocation("flavourfull", "flavourfull"), () -> "1", "1"::equals, "1"::equals
   );
   private static int messageID = 0;

   public FlavourfullMod() {
      FlavourfullModTabs.load();
   }

   public static <T> void addNetworkMessage(
      Class<T> messageType, BiConsumer<T, FriendlyByteBuf> encoder, Function<FriendlyByteBuf, T> decoder, BiConsumer<T, Supplier<Context>> messageConsumer
   ) {
      PACKET_HANDLER.registerMessage(messageID, messageType, encoder, decoder, messageConsumer);
      messageID++;
   }
}
