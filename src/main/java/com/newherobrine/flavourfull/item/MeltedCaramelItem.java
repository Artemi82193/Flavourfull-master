package com.newherobrine.flavourfull.item;

import com.newherobrine.flavourfull.init.FlavourfullModTabs;
import com.newherobrine.flavourfull.procedures.MeltedCaramelItemInInventoryTickProcedure;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.food.FoodProperties.Builder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.Level;

public class MeltedCaramelItem extends Item {
   public MeltedCaramelItem() {
      super(
         new Properties()
            .tab(FlavourfullModTabs.TAB_FLAVOURFULL)
            .stacksTo(64)
            .rarity(Rarity.COMMON)
            .food(new Builder().nutrition(1).saturationMod(0.5F).build())
      );
      this.setRegistryName("melted_caramel");
   }

   public int getUseDuration(ItemStack stack) {
      return 24;
   }

   public void inventoryTick(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
      super.inventoryTick(itemstack, world, entity, slot, selected);
      MeltedCaramelItemInInventoryTickProcedure.execute(world, entity);
   }
}
