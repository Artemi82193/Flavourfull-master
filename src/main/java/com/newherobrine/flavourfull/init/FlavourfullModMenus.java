package com.newherobrine.flavourfull.init;

import java.util.ArrayList;
import java.util.List;
import com.newherobrine.flavourfull.world.inventory.StoveGuiMenu;
import com.newherobrine.flavourfull.world.inventory.TubMenu;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.event.RegistryEvent.Register;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import net.minecraftforge.fmllegacy.network.IContainerFactory;

@EventBusSubscriber(
   bus = Bus.MOD
)
public class FlavourfullModMenus {
   private static final List<MenuType<?>> REGISTRY = new ArrayList<>();
   public static final MenuType<TubMenu> TUB = register("tub", (id, inv, extraData) -> new TubMenu(id, inv, extraData));
   public static final MenuType<StoveGuiMenu> STOVE_GUI = register("stove_gui", (id, inv, extraData) -> new StoveGuiMenu(id, inv, extraData));

   private static <T extends AbstractContainerMenu> MenuType<T> register(String registryname, IContainerFactory<T> containerFactory) {
      MenuType<T> menuType = new MenuType(containerFactory);
      menuType.setRegistryName(registryname);
      REGISTRY.add(menuType);
      return menuType;
   }

   @SubscribeEvent
   public static void registerContainers(Register<MenuType<?>> event) {
      event.getRegistry().registerAll((MenuType[])REGISTRY.toArray(new MenuType[0]));
   }
}
