package com.newherobrine.flavourfull.item;

import com.newherobrine.flavourfull.init.FlavourfullModTabs;
import com.newherobrine.flavourfull.procedures.SoapStickRightClickedInAirProcedure;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.Level;

public class SoapBottleItem extends Item {
   public SoapBottleItem() {
      super(new Properties().tab(FlavourfullModTabs.TAB_FLAVOURFULL).stacksTo(1).rarity(Rarity.COMMON));
      this.setRegistryName("soap_bottle");
   }

   public int getUseDuration(ItemStack itemstack) {
      return 0;
   }

   public InteractionResultHolder<ItemStack> use(Level world, Player entity, InteractionHand hand) {
      InteractionResultHolder<ItemStack> ar = super.use(world, entity, hand);
      ItemStack itemstack = (ItemStack)ar.getObject();
      double x = entity.getX();
      double y = entity.getY();
      double z = entity.getZ();
      SoapStickRightClickedInAirProcedure.execute(world, x, y, z, entity);
      return ar;
   }
}
