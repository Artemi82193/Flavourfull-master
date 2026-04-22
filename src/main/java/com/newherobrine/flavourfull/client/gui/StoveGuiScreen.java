package com.newherobrine.flavourfull.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.newherobrine.flavourfull.procedures.ArrowDisplayCondition10Procedure;
import com.newherobrine.flavourfull.procedures.ArrowDisplayCondition11Procedure;
import com.newherobrine.flavourfull.procedures.ArrowDisplayCondition12Procedure;
import com.newherobrine.flavourfull.procedures.ArrowDisplayCondition1Procedure;
import com.newherobrine.flavourfull.procedures.ArrowDisplayCondition2Procedure;
import com.newherobrine.flavourfull.procedures.ArrowDisplayCondition3Procedure;
import com.newherobrine.flavourfull.procedures.ArrowDisplayCondition4Procedure;
import com.newherobrine.flavourfull.procedures.ArrowDisplayCondition5Procedure;
import com.newherobrine.flavourfull.procedures.ArrowDisplayCondition6Procedure;
import com.newherobrine.flavourfull.procedures.ArrowDisplayCondition7Procedure;
import com.newherobrine.flavourfull.procedures.ArrowDisplayCondition8Procedure;
import com.newherobrine.flavourfull.procedures.ArrowDisplayCondition9Procedure;
import com.newherobrine.flavourfull.procedures.FireDisplayProcedure;
import com.newherobrine.flavourfull.world.inventory.StoveGuiMenu;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class StoveGuiScreen extends AbstractContainerScreen<StoveGuiMenu> {
   private final Level world;
   private final int x;
   private final int y;
   private final int z;
   private final Player entity;

   public StoveGuiScreen(StoveGuiMenu container, Inventory inventory, Component text) {
      super(container, inventory, text);
      this.world = container.world;
      this.x = container.x;
      this.y = container.y;
      this.z = container.z;
      this.entity = container.entity;
      this.imageWidth = 176;
      this.imageHeight = 166;
   }

   public void render(PoseStack ms, int mouseX, int mouseY, float partialTicks) {
      this.renderBackground(ms);
      super.render(ms, mouseX, mouseY, partialTicks);
      this.renderTooltip(ms, mouseX, mouseY);
   }

   protected void renderBg(PoseStack ms, float partialTicks, int gx, int gy) {
      RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
      RenderSystem.enableBlend();
      RenderSystem.defaultBlendFunc();
      RenderSystem.setShaderTexture(0, new ResourceLocation("flavourfull:textures/stove_gui1.png"));
      blit(ms, this.leftPos + 0, this.topPos + -5, 0.0F, 0.0F, 176, 174, 176, 174);
      if (FireDisplayProcedure.execute(this.world, (double)this.x, (double)this.y, (double)this.z)) {
         RenderSystem.setShaderTexture(0, new ResourceLocation("flavourfull:textures/stove_fire.png"));
         blit(ms, this.leftPos + 57, this.topPos + 50, 0.0F, 0.0F, 14, 14, 14, 14);
      }

      if (ArrowDisplayCondition1Procedure.execute(this.world, (double)this.x, (double)this.y, (double)this.z)) {
         RenderSystem.setShaderTexture(0, new ResourceLocation("flavourfull:textures/arrow1.png"));
         blit(ms, this.leftPos + 97, this.topPos + 37, 0.0F, 0.0F, 26, 17, 26, 17);
      }

      if (ArrowDisplayCondition2Procedure.execute(this.world, (double)this.x, (double)this.y, (double)this.z)) {
         RenderSystem.setShaderTexture(0, new ResourceLocation("flavourfull:textures/arrow2.png"));
         blit(ms, this.leftPos + 97, this.topPos + 37, 0.0F, 0.0F, 26, 17, 26, 17);
      }

      if (ArrowDisplayCondition3Procedure.execute(this.world, (double)this.x, (double)this.y, (double)this.z)) {
         RenderSystem.setShaderTexture(0, new ResourceLocation("flavourfull:textures/arrow3.png"));
         blit(ms, this.leftPos + 97, this.topPos + 37, 0.0F, 0.0F, 26, 17, 26, 17);
      }

      if (ArrowDisplayCondition4Procedure.execute(this.world, (double)this.x, (double)this.y, (double)this.z)) {
         RenderSystem.setShaderTexture(0, new ResourceLocation("flavourfull:textures/arrow4.png"));
         blit(ms, this.leftPos + 97, this.topPos + 37, 0.0F, 0.0F, 26, 17, 26, 17);
      }

      if (ArrowDisplayCondition5Procedure.execute(this.world, (double)this.x, (double)this.y, (double)this.z)) {
         RenderSystem.setShaderTexture(0, new ResourceLocation("flavourfull:textures/arrow5.png"));
         blit(ms, this.leftPos + 97, this.topPos + 37, 0.0F, 0.0F, 26, 17, 26, 17);
      }

      if (ArrowDisplayCondition6Procedure.execute(this.world, (double)this.x, (double)this.y, (double)this.z)) {
         RenderSystem.setShaderTexture(0, new ResourceLocation("flavourfull:textures/arrow6.png"));
         blit(ms, this.leftPos + 97, this.topPos + 37, 0.0F, 0.0F, 26, 17, 26, 17);
      }

      if (ArrowDisplayCondition7Procedure.execute(this.world, (double)this.x, (double)this.y, (double)this.z)) {
         RenderSystem.setShaderTexture(0, new ResourceLocation("flavourfull:textures/arrow7.png"));
         blit(ms, this.leftPos + 97, this.topPos + 37, 0.0F, 0.0F, 26, 17, 26, 17);
      }

      if (ArrowDisplayCondition8Procedure.execute(this.world, (double)this.x, (double)this.y, (double)this.z)) {
         RenderSystem.setShaderTexture(0, new ResourceLocation("flavourfull:textures/arrow8.png"));
         blit(ms, this.leftPos + 97, this.topPos + 37, 0.0F, 0.0F, 26, 17, 26, 17);
      }

      if (ArrowDisplayCondition9Procedure.execute(this.world, (double)this.x, (double)this.y, (double)this.z)) {
         RenderSystem.setShaderTexture(0, new ResourceLocation("flavourfull:textures/arrow9.png"));
         blit(ms, this.leftPos + 97, this.topPos + 37, 0.0F, 0.0F, 26, 17, 26, 17);
      }

      if (ArrowDisplayCondition10Procedure.execute(this.world, (double)this.x, (double)this.y, (double)this.z)) {
         RenderSystem.setShaderTexture(0, new ResourceLocation("flavourfull:textures/arrow10.png"));
         blit(ms, this.leftPos + 97, this.topPos + 37, 0.0F, 0.0F, 26, 17, 26, 17);
      }

      if (ArrowDisplayCondition11Procedure.execute(this.world, (double)this.x, (double)this.y, (double)this.z)) {
         RenderSystem.setShaderTexture(0, new ResourceLocation("flavourfull:textures/arrow11.png"));
         blit(ms, this.leftPos + 97, this.topPos + 37, 0.0F, 0.0F, 26, 17, 26, 17);
      }

      if (ArrowDisplayCondition12Procedure.execute(this.world, (double)this.x, (double)this.y, (double)this.z)) {
         RenderSystem.setShaderTexture(0, new ResourceLocation("flavourfull:textures/arrow22.png"));
         blit(ms, this.leftPos + 97, this.topPos + 37, 0.0F, 0.0F, 26, 17, 26, 17);
      }

      RenderSystem.disableBlend();
   }

   public boolean keyPressed(int key, int b, int c) {
      if (key == 256) {
         this.minecraft.player.closeContainer();
         return true;
      } else {
         return super.keyPressed(key, b, c);
      }
   }

   public void containerTick() {
      super.containerTick();
   }

   protected void renderLabels(PoseStack poseStack, int mouseX, int mouseY) {
   }

   public void onClose() {
      super.onClose();
      Minecraft.getInstance().keyboardHandler.setSendRepeatsToGui(false);
   }

   public void init() {
      super.init();
      this.minecraft.keyboardHandler.setSendRepeatsToGui(true);
   }
}
