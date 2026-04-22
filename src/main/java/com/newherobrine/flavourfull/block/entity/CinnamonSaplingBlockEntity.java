package com.newherobrine.flavourfull.block.entity;

import com.newherobrine.flavourfull.init.FlavourfullModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class CinnamonSaplingBlockEntity extends BlockEntity {
   public CinnamonSaplingBlockEntity(BlockPos pos, BlockState state) {
      super(FlavourfullModBlockEntities.CINNAMON_SAPLING, pos, state);
   }

   public void onDataPacket(Connection net, ClientboundBlockEntityDataPacket pkt) {
      this.load(pkt.getTag());
   }

   public ClientboundBlockEntityDataPacket getUpdatePacket() {
      return new ClientboundBlockEntityDataPacket(this.worldPosition, 0, this.getUpdateTag());
   }

   public CompoundTag getUpdateTag() {
      return this.save(new CompoundTag());
   }
}
