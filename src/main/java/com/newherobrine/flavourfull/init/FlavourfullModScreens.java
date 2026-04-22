package com.newherobrine.flavourfull.init;

import com.newherobrine.flavourfull.client.gui.StoveGuiScreen;
import com.newherobrine.flavourfull.client.gui.TubScreen;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(
   bus = Bus.MOD,
   value = {Dist.CLIENT}
)
public class FlavourfullModScreens {
   @SubscribeEvent
   public static void clientLoad(FMLClientSetupEvent event) {
      event.enqueueWork(() -> {
         MenuScreens.register(FlavourfullModMenus.TUB, TubScreen::new);
         MenuScreens.register(FlavourfullModMenus.STOVE_GUI, StoveGuiScreen::new);
      });
   }
}
