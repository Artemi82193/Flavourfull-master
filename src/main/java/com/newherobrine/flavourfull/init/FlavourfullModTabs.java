package com.newherobrine.flavourfull.init;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class FlavourfullModTabs {
   public static CreativeModeTab TAB_FLAVOURFULL;

   public static void load() {
      TAB_FLAVOURFULL = new CreativeModeTab("tabflavourfull") {
         public ItemStack makeIcon() {
            return new ItemStack(FlavourfullModItems.CORN);
         }

         @OnlyIn(Dist.CLIENT)
         public boolean hasSearchBar() {
            return false;
         }
      };
   }
}
