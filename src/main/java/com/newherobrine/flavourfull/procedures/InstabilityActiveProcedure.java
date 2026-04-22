package com.newherobrine.flavourfull.procedures;

import javax.annotation.Nullable;
import com.newherobrine.flavourfull.init.FlavourfullModMobEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundGameEventPacket;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerAbilitiesPacket;
import net.minecraft.network.protocol.game.ClientboundUpdateMobEffectPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

@EventBusSubscriber
public class InstabilityActiveProcedure {
   @SubscribeEvent
   public static void onEntityAttacked(LivingAttackEvent event) {
      if (event != null && event.getEntity() != null) {
         Entity entity = event.getEntity();
         execute(event, entity.level, entity);
      }
   }

   public static void execute(LevelAccessor world, Entity entity) {
      execute(null, world, entity);
   }

   private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
      if (entity != null) {
         if (!world.isClientSide() && entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(FlavourfullModMobEffects.INSTABILITY)) {
            if ((world instanceof Level _lvl ? _lvl.dimension() : Level.OVERWORLD) == Level.OVERWORLD) {
               if (entity instanceof ServerPlayer _player && !_player.level.isClientSide()) {
                  ResourceKey<Level> destinationType = Level.NETHER;
                  if (_player.level.dimension() == destinationType) {
                     return;
                  }

                  ServerLevel nextLevel = _player.server.getLevel(destinationType);
                  if (nextLevel != null) {
                     _player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0.0F));
                     _player.teleportTo(
                        nextLevel,
                        (double)nextLevel.getSharedSpawnPos().getX(),
                        (double)(nextLevel.getSharedSpawnPos().getY() + 1),
                        (double)nextLevel.getSharedSpawnPos().getZ(),
                        _player.getYRot(),
                        _player.getXRot()
                     );
                     _player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));

                     for (MobEffectInstance effectinstance : _player.getActiveEffects()) {
                        _player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), effectinstance));
                     }

                     _player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
                  }
               }

               if (entity instanceof LivingEntity _entity) {
                  _entity.removeAllEffects();
               }
            }

            if ((world instanceof Level _lvl ? _lvl.dimension() : Level.OVERWORLD) == Level.NETHER) {
               if (entity instanceof ServerPlayer _player && !_player.level.isClientSide()) {
                  ResourceKey<Level> destinationTypex = Level.OVERWORLD;
                  if (_player.level.dimension() == destinationTypex) {
                     return;
                  }

                  ServerLevel nextLevel = _player.server.getLevel(destinationTypex);
                  if (nextLevel != null) {
                     _player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0.0F));
                     _player.teleportTo(
                        nextLevel,
                        (double)nextLevel.getSharedSpawnPos().getX(),
                        (double)(nextLevel.getSharedSpawnPos().getY() + 1),
                        (double)nextLevel.getSharedSpawnPos().getZ(),
                        _player.getYRot(),
                        _player.getXRot()
                     );
                     _player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));

                     for (MobEffectInstance effectinstance : _player.getActiveEffects()) {
                        _player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), effectinstance));
                     }

                     _player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
                  }
               }

               if (entity instanceof LivingEntity _entity) {
                  _entity.removeAllEffects();
               }
            }
         }
      }
   }
}
