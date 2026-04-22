package com.newherobrine.flavourfull.procedures;

import javax.annotation.Nullable;
import com.newherobrine.flavourfull.init.FlavourfullModBlocks;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.material.Material;
import net.minecraftforge.event.entity.player.PlayerInteractEvent.RightClickBlock;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.registries.ForgeRegistries;

@EventBusSubscriber
public class WolffirBonemealProcedure {
   @SubscribeEvent
   public static void onRightClickBlock(RightClickBlock event) {
      Player entity = event.getPlayer();
      if (event.getHand() == entity.getUsedItemHand()) {
         execute(event, event.getWorld(), (double)event.getPos().getX(), (double)event.getPos().getY(), (double)event.getPos().getZ(), entity);
      }
   }

   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      execute(null, world, x, y, z, entity);
   }

   private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         double randomChance = 0.0;
         double sx = 0.0;
         double sy = 0.0;
         double sz = 0.0;
         double randomchancee = 0.0;
         double good = 0.0;
         if (!world.isClientSide()
            && world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.WOLFFIR_SAPLING
            && ItemTags.getAllTags()
               .getTagOrEmpty(new ResourceLocation("forge:fertilizer"))
               .contains((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem())) {
            if (world instanceof ServerLevel _level) {
               _level.sendParticles(ParticleTypes.HAPPY_VILLAGER, x, y, z, 5, 0.5, 0.5, 0.5, 0.1);
            }

            if (entity instanceof LivingEntity _entity) {
               _entity.swing(InteractionHand.MAIN_HAND, true);
            }

            if (!(new Object() {
                  public boolean checkGamemode(Entity _ent) {
                     if (_ent instanceof ServerPlayer _serverPlayer) {
                        return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                     } else {
                        return _ent.level.isClientSide() && _ent instanceof Player _player
                           ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                              && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode() == GameType.CREATIVE
                           : false;
                     }
                  }
               })
               .checkGamemode(entity)) {
               (entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY).shrink(1);
            }

            if (world instanceof Level _level) {
               if (!_level.isClientSide()) {
                  _level.playSound(
                     null,
                     new BlockPos((int)x, (int)y, (int)z),
                     (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.bone_meal.use")),
                     SoundSource.PLAYERS,
                     1.0F,
                     1.0F
                  );
               } else {
                  _level.playLocalSound(
                     x,
                     y,
                     z,
                     (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.bone_meal.use")),
                     SoundSource.PLAYERS,
                     1.0F,
                     1.0F,
                     false
                  );
               }
            }

            if (Math.random() < 0.3) {
               good = 0.0;
               sx = -3.0;

               for (int index0 = 0; index0 < 6; index0++) {
                  sy = 1.0;

                  for (int index1 = 0; index1 < 12; index1++) {
                     sz = -3.0;

                     for (int index2 = 0; index2 < 6; index2++) {
                        if (world.getBlockState(new BlockPos((int)(x + sx), (int)(y + sy), (int)(z + sz))).getMaterial() == Material.AIR
                           || world.getBlockState(new BlockPos((int)(x + sx), (int)(y + sy), (int)(z + sz))).getMaterial() == Material.PLANT
                           || world.getBlockState(new BlockPos((int)(x + sx), (int)(y + sy), (int)(z + sz))).getMaterial() == Material.FIRE
                           || world.getBlockState(new BlockPos((int)(x + sx), (int)(y + sy), (int)(z + sz))).getMaterial() == Material.STRUCTURAL_AIR
                           || world.getBlockState(new BlockPos((int)(x + sx), (int)(y + sy), (int)(z + sz))).getMaterial() == Material.LEAVES
                           || world.getBlockState(new BlockPos((int)(x + sx), (int)(y + sy), (int)(z + sz))).getMaterial()
                              == Material.REPLACEABLE_FIREPROOF_PLANT
                           || world.getBlockState(new BlockPos((int)(x + sx), (int)(y + sy), (int)(z + sz))).getMaterial() == Material.SNOW) {
                           good++;
                        }

                        sz++;
                     }

                     sy++;
                  }

                  sx++;
               }

               if (good == 432.0) {
                  randomchancee = Math.random();
                  if (randomchancee <= 0.2 && world instanceof ServerLevel _serverworld) {
                     StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("flavourfull", "wolffir_normal_big"));
                     if (template != null) {
                        template.placeInWorld(
                           _serverworld,
                           new BlockPos((int)(x - 2.0), (int)y, (int)(z - 2.0)),
                           new BlockPos((int)(x - 2.0), (int)y, (int)(z - 2.0)),
                           new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
                           _serverworld.random,
                           3
                        );
                     }
                  }

                  if (randomchancee > 0.2 && randomchancee <= 0.4 && world instanceof ServerLevel _serverworldx) {
                     StructureTemplate template = _serverworldx.getStructureManager().getOrCreate(new ResourceLocation("flavourfull", "wolffir_normal_small"));
                     if (template != null) {
                        template.placeInWorld(
                           _serverworldx,
                           new BlockPos((int)(x - 2.0), (int)y, (int)(z - 2.0)),
                           new BlockPos((int)(x - 2.0), (int)y, (int)(z - 2.0)),
                           new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
                           _serverworldx.random,
                           3
                        );
                     }
                  }

                  if (randomchancee > 0.4 && randomchancee <= 0.6 && world instanceof ServerLevel _serverworldxx) {
                     StructureTemplate template = _serverworldxx.getStructureManager().getOrCreate(new ResourceLocation("flavourfull", "wolffir_twisted_big"));
                     if (template != null) {
                        template.placeInWorld(
                           _serverworldxx,
                           new BlockPos((int)(x - 2.0), (int)y, (int)(z - 2.0)),
                           new BlockPos((int)(x - 2.0), (int)y, (int)(z - 2.0)),
                           new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
                           _serverworldxx.random,
                           3
                        );
                     }
                  }

                  if (randomchancee > 0.6 && randomchancee <= 0.8 && world instanceof ServerLevel _serverworldxxx) {
                     StructureTemplate template = _serverworldxxx.getStructureManager()
                        .getOrCreate(new ResourceLocation("flavourfull", "wolffir_twisted_small"));
                     if (template != null) {
                        template.placeInWorld(
                           _serverworldxxx,
                           new BlockPos((int)(x - 2.0), (int)y, (int)(z - 2.0)),
                           new BlockPos((int)(x - 2.0), (int)y, (int)(z - 2.0)),
                           new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
                           _serverworldxxx.random,
                           3
                        );
                     }
                  }

                  if (randomchancee > 0.8 && world instanceof ServerLevel _serverworldxxxx) {
                     StructureTemplate template = _serverworldxxxx.getStructureManager()
                        .getOrCreate(new ResourceLocation("flavourfull", "wolffir_weird_small"));
                     if (template != null) {
                        template.placeInWorld(
                           _serverworldxxxx,
                           new BlockPos((int)(x - 2.0), (int)y, (int)(z - 2.0)),
                           new BlockPos((int)(x - 2.0), (int)y, (int)(z - 2.0)),
                           new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
                           _serverworldxxxx.random,
                           3
                        );
                     }
                  }
               }
            }
         }
      }
   }
}
