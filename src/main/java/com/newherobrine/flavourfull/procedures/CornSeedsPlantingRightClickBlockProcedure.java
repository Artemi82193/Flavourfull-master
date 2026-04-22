package com.newherobrine.flavourfull.procedures;

import javax.annotation.Nullable;
import com.newherobrine.flavourfull.init.FlavourfullModBlocks;
import com.newherobrine.flavourfull.init.FlavourfullModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Material;
import net.minecraftforge.event.entity.player.PlayerInteractEvent.RightClickBlock;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.registries.ForgeRegistries;

@EventBusSubscriber
public class CornSeedsPlantingRightClickBlockProcedure {
   @SubscribeEvent
   public static void onRightClickBlock(RightClickBlock event) {
      Player entity = event.getPlayer();
      if (event.getHand() == entity.getUsedItemHand()) {
         execute(event, event.getWorld(), (double)event.getPos().getX(), (double)event.getPos().getY(), (double)event.getPos().getZ(), event.getFace(), entity);
      }
   }

   public static void execute(LevelAccessor world, double x, double y, double z, Direction direction, Entity entity) {
      execute(null, world, x, y, z, direction, entity);
   }

   private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Direction direction, Entity entity) {
      if (direction != null && entity != null) {
         if (!world.isClientSide()
            && (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == FlavourfullModItems.CORN_SEEDS) {
            if (direction == Direction.UP
               && BlockTags.getAllTags()
                  .getTagOrEmpty(new ResourceLocation("flavourfull:corn_soil"))
                  .contains(world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock())) {
               if (world.getBlockState(new BlockPos((int)x, (int)(y + 1.0), (int)z)).getMaterial() == Material.AIR
                  || world.getBlockState(new BlockPos((int)x, (int)(y + 1.0), (int)z)).getMaterial() == Material.FIRE
                  || world.getBlockState(new BlockPos((int)x, (int)(y + 1.0), (int)z)).getMaterial() == Material.REPLACEABLE_PLANT
                  || world.getBlockState(new BlockPos((int)x, (int)(y + 1.0), (int)z)).getMaterial() == Material.STRUCTURAL_AIR
                  || world.getBlockState(new BlockPos((int)x, (int)(y + 1.0), (int)z)).getMaterial() == Material.SNOW) {
                  if (!(new Object() {
                           public boolean checkGamemode(Entity _ent) {
                              if (_ent instanceof ServerPlayer _serverPlayer) {
                                 return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                              } else {
                                 return _ent.level.isClientSide() && _ent instanceof Player _player
                                    ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                       && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode()
                                          == GameType.CREATIVE
                                    : false;
                              }
                           }
                        })
                        .checkGamemode(entity)
                     && entity instanceof LivingEntity _entity) {
                     ItemStack _setstack = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                     _setstack.setCount((entity instanceof LivingEntity _livEntxx ? _livEntxx.getMainHandItem() : ItemStack.EMPTY).getCount() - 1);
                     _entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
                     if (_entity instanceof ServerPlayer _serverPlayer) {
                        _serverPlayer.getInventory().setChanged();
                     }
                  }

                  BlockPos _bp = new BlockPos((int)x, (int)(y + 1.0), (int)z);
                  BlockState _bs = FlavourfullModBlocks.CORN_STAGE_1.defaultBlockState();
                  world.setBlock(_bp, _bs, 3);
                  if (entity instanceof LivingEntity _entityx) {
                     _entityx.swing(InteractionHand.MAIN_HAND, true);
                  }

                  if (world instanceof Level _level) {
                     if (!_level.isClientSide()) {
                        _level.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.big_dripleaf.place")),
                           SoundSource.NEUTRAL,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _level.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.big_dripleaf.place")),
                           SoundSource.NEUTRAL,
                           1.0F,
                           1.0F,
                           false
                        );
                     }
                  }
               }
            } else if (direction == Direction.DOWN
               && BlockTags.getAllTags()
                  .getTagOrEmpty(new ResourceLocation("flavourfull:corn_soil"))
                  .contains(world.getBlockState(new BlockPos((int)x, (int)(y - 2.0), (int)z)).getBlock())) {
               if (world.getBlockState(new BlockPos((int)x, (int)(y - 1.0), (int)z)).getMaterial() == Material.AIR
                  || world.getBlockState(new BlockPos((int)x, (int)(y - 1.0), (int)z)).getMaterial() == Material.FIRE
                  || world.getBlockState(new BlockPos((int)x, (int)(y - 1.0), (int)z)).getMaterial() == Material.REPLACEABLE_PLANT
                  || world.getBlockState(new BlockPos((int)x, (int)(y - 1.0), (int)z)).getMaterial() == Material.STRUCTURAL_AIR
                  || world.getBlockState(new BlockPos((int)x, (int)(y - 1.0), (int)z)).getMaterial() == Material.SNOW) {
                  if (!(new Object() {
                           public boolean checkGamemode(Entity _ent) {
                              if (_ent instanceof ServerPlayer _serverPlayer) {
                                 return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                              } else {
                                 return _ent.level.isClientSide() && _ent instanceof Player _player
                                    ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                       && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode()
                                          == GameType.CREATIVE
                                    : false;
                              }
                           }
                        })
                        .checkGamemode(entity)
                     && entity instanceof LivingEntity _entityx) {
                     ItemStack _setstack = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                     _setstack.setCount((entity instanceof LivingEntity _livEntxx ? _livEntxx.getMainHandItem() : ItemStack.EMPTY).getCount() - 1);
                     _entityx.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
                     if (_entityx instanceof ServerPlayer _serverPlayer) {
                        _serverPlayer.getInventory().setChanged();
                     }
                  }

                  BlockPos _bpx = new BlockPos((int)x, (int)(y - 1.0), (int)z);
                  BlockState _bsx = FlavourfullModBlocks.CORN_STAGE_1.defaultBlockState();
                  world.setBlock(_bpx, _bsx, 3);
                  if (world instanceof Level _levelx) {
                     if (!_levelx.isClientSide()) {
                        _levelx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.big_dripleaf.place")),
                           SoundSource.NEUTRAL,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelx.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.big_dripleaf.place")),
                           SoundSource.NEUTRAL,
                           1.0F,
                           1.0F,
                           false
                        );
                     }
                  }

                  if (entity instanceof LivingEntity _entityxx) {
                     _entityxx.swing(InteractionHand.MAIN_HAND, true);
                  }
               }
            } else if (direction == Direction.NORTH
               && BlockTags.getAllTags()
                  .getTagOrEmpty(new ResourceLocation("flavourfull:corn_soil"))
                  .contains(world.getBlockState(new BlockPos((int)x, (int)(y - 1.0), (int)(z - 1.0))).getBlock())) {
               if (world.getBlockState(new BlockPos((int)x, (int)y, (int)(z - 1.0))).getMaterial() == Material.AIR
                  || world.getBlockState(new BlockPos((int)x, (int)y, (int)(z - 1.0))).getMaterial() == Material.FIRE
                  || world.getBlockState(new BlockPos((int)x, (int)y, (int)(z - 1.0))).getMaterial() == Material.REPLACEABLE_PLANT
                  || world.getBlockState(new BlockPos((int)x, (int)y, (int)(z - 1.0))).getMaterial() == Material.STRUCTURAL_AIR
                  || world.getBlockState(new BlockPos((int)x, (int)y, (int)(z - 1.0))).getMaterial() == Material.SNOW) {
                  if (!(new Object() {
                           public boolean checkGamemode(Entity _ent) {
                              if (_ent instanceof ServerPlayer _serverPlayer) {
                                 return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                              } else {
                                 return _ent.level.isClientSide() && _ent instanceof Player _player
                                    ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                       && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode()
                                          == GameType.CREATIVE
                                    : false;
                              }
                           }
                        })
                        .checkGamemode(entity)
                     && entity instanceof LivingEntity _entityxx) {
                     ItemStack _setstack = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                     _setstack.setCount((entity instanceof LivingEntity _livEntxx ? _livEntxx.getMainHandItem() : ItemStack.EMPTY).getCount() - 1);
                     _entityxx.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
                     if (_entityxx instanceof ServerPlayer _serverPlayer) {
                        _serverPlayer.getInventory().setChanged();
                     }
                  }

                  BlockPos _bpxx = new BlockPos((int)x, (int)y, (int)(z - 1.0));
                  BlockState _bsxx = FlavourfullModBlocks.CORN_STAGE_1.defaultBlockState();
                  world.setBlock(_bpxx, _bsxx, 3);
                  if (world instanceof Level _levelxx) {
                     if (!_levelxx.isClientSide()) {
                        _levelxx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.big_dripleaf.place")),
                           SoundSource.NEUTRAL,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelxx.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.big_dripleaf.place")),
                           SoundSource.NEUTRAL,
                           1.0F,
                           1.0F,
                           false
                        );
                     }
                  }

                  if (entity instanceof LivingEntity _entityxxx) {
                     _entityxxx.swing(InteractionHand.MAIN_HAND, true);
                  }
               }
            } else if (direction == Direction.EAST
               && BlockTags.getAllTags()
                  .getTagOrEmpty(new ResourceLocation("flavourfull:corn_soil"))
                  .contains(world.getBlockState(new BlockPos((int)(x + 1.0), (int)(y - 1.0), (int)z)).getBlock())) {
               if (world.getBlockState(new BlockPos((int)(x + 1.0), (int)y, (int)z)).getMaterial() == Material.AIR
                  || world.getBlockState(new BlockPos((int)(x + 1.0), (int)y, (int)z)).getMaterial() == Material.FIRE
                  || world.getBlockState(new BlockPos((int)(x + 1.0), (int)y, (int)z)).getMaterial() == Material.REPLACEABLE_PLANT
                  || world.getBlockState(new BlockPos((int)(x + 1.0), (int)y, (int)z)).getMaterial() == Material.STRUCTURAL_AIR
                  || world.getBlockState(new BlockPos((int)(x + 1.0), (int)y, (int)z)).getMaterial() == Material.SNOW) {
                  if (!(new Object() {
                           public boolean checkGamemode(Entity _ent) {
                              if (_ent instanceof ServerPlayer _serverPlayer) {
                                 return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                              } else {
                                 return _ent.level.isClientSide() && _ent instanceof Player _player
                                    ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                       && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode()
                                          == GameType.CREATIVE
                                    : false;
                              }
                           }
                        })
                        .checkGamemode(entity)
                     && entity instanceof LivingEntity _entityxxx) {
                     ItemStack _setstack = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                     _setstack.setCount((entity instanceof LivingEntity _livEntxx ? _livEntxx.getMainHandItem() : ItemStack.EMPTY).getCount() - 1);
                     _entityxxx.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
                     if (_entityxxx instanceof ServerPlayer _serverPlayer) {
                        _serverPlayer.getInventory().setChanged();
                     }
                  }

                  BlockPos _bpxxx = new BlockPos((int)(x + 1.0), (int)y, (int)z);
                  BlockState _bsxxx = FlavourfullModBlocks.CORN_STAGE_1.defaultBlockState();
                  world.setBlock(_bpxxx, _bsxxx, 3);
                  if (world instanceof Level _levelxxx) {
                     if (!_levelxxx.isClientSide()) {
                        _levelxxx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.big_dripleaf.place")),
                           SoundSource.NEUTRAL,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelxxx.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.big_dripleaf.place")),
                           SoundSource.NEUTRAL,
                           1.0F,
                           1.0F,
                           false
                        );
                     }
                  }

                  if (entity instanceof LivingEntity _entityxxxx) {
                     _entityxxxx.swing(InteractionHand.MAIN_HAND, true);
                  }
               }
            } else if (direction == Direction.SOUTH
               && BlockTags.getAllTags()
                  .getTagOrEmpty(new ResourceLocation("flavourfull:corn_soil"))
                  .contains(world.getBlockState(new BlockPos((int)x, (int)(y - 1.0), (int)(z + 1.0))).getBlock())) {
               if (world.getBlockState(new BlockPos((int)x, (int)y, (int)(z + 1.0))).getMaterial() == Material.AIR
                  || world.getBlockState(new BlockPos((int)x, (int)y, (int)(z + 1.0))).getMaterial() == Material.FIRE
                  || world.getBlockState(new BlockPos((int)x, (int)y, (int)(z + 1.0))).getMaterial() == Material.REPLACEABLE_PLANT
                  || world.getBlockState(new BlockPos((int)x, (int)y, (int)(z + 1.0))).getMaterial() == Material.STRUCTURAL_AIR
                  || world.getBlockState(new BlockPos((int)x, (int)y, (int)(z + 1.0))).getMaterial() == Material.SNOW) {
                  if (!(new Object() {
                           public boolean checkGamemode(Entity _ent) {
                              if (_ent instanceof ServerPlayer _serverPlayer) {
                                 return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                              } else {
                                 return _ent.level.isClientSide() && _ent instanceof Player _player
                                    ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                       && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode()
                                          == GameType.CREATIVE
                                    : false;
                              }
                           }
                        })
                        .checkGamemode(entity)
                     && entity instanceof LivingEntity _entityxxxx) {
                     ItemStack _setstack = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                     _setstack.setCount((entity instanceof LivingEntity _livEntxx ? _livEntxx.getMainHandItem() : ItemStack.EMPTY).getCount() - 1);
                     _entityxxxx.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
                     if (_entityxxxx instanceof ServerPlayer _serverPlayer) {
                        _serverPlayer.getInventory().setChanged();
                     }
                  }

                  BlockPos _bpxxxx = new BlockPos((int)x, (int)y, (int)(z + 1.0));
                  BlockState _bsxxxx = FlavourfullModBlocks.CORN_STAGE_1.defaultBlockState();
                  world.setBlock(_bpxxxx, _bsxxxx, 3);
                  if (world instanceof Level _levelxxxx) {
                     if (!_levelxxxx.isClientSide()) {
                        _levelxxxx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.big_dripleaf.place")),
                           SoundSource.NEUTRAL,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelxxxx.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.big_dripleaf.place")),
                           SoundSource.NEUTRAL,
                           1.0F,
                           1.0F,
                           false
                        );
                     }
                  }

                  if (entity instanceof LivingEntity _entityxxxxx) {
                     _entityxxxxx.swing(InteractionHand.MAIN_HAND, true);
                  }
               }
            } else if (direction == Direction.WEST
               && BlockTags.getAllTags()
                  .getTagOrEmpty(new ResourceLocation("flavourfull:corn_soil"))
                  .contains(world.getBlockState(new BlockPos((int)(x - 1.0), (int)(y - 1.0), (int)z)).getBlock())
               && (
                  world.getBlockState(new BlockPos((int)(x - 1.0), (int)y, (int)z)).getMaterial() == Material.AIR
                     || world.getBlockState(new BlockPos((int)(x - 1.0), (int)y, (int)z)).getMaterial() == Material.FIRE
                     || world.getBlockState(new BlockPos((int)(x - 1.0), (int)y, (int)z)).getMaterial() == Material.REPLACEABLE_PLANT
                     || world.getBlockState(new BlockPos((int)(x - 1.0), (int)y, (int)z)).getMaterial() == Material.STRUCTURAL_AIR
                     || world.getBlockState(new BlockPos((int)(x - 1.0), (int)y, (int)z)).getMaterial() == Material.SNOW
               )) {
               if (!(new Object() {
                        public boolean checkGamemode(Entity _ent) {
                           if (_ent instanceof ServerPlayer _serverPlayer) {
                              return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                           } else {
                              return _ent.level.isClientSide() && _ent instanceof Player _player
                                 ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                    && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode()
                                       == GameType.CREATIVE
                                 : false;
                           }
                        }
                     })
                     .checkGamemode(entity)
                  && entity instanceof LivingEntity _entityxxxxx) {
                  ItemStack _setstack = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                  _setstack.setCount((entity instanceof LivingEntity _livEntxx ? _livEntxx.getMainHandItem() : ItemStack.EMPTY).getCount() - 1);
                  _entityxxxxx.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
                  if (_entityxxxxx instanceof ServerPlayer _serverPlayer) {
                     _serverPlayer.getInventory().setChanged();
                  }
               }

               BlockPos _bpxxxxx = new BlockPos((int)(x - 1.0), (int)y, (int)z);
               BlockState _bsxxxxx = FlavourfullModBlocks.CORN_STAGE_1.defaultBlockState();
               world.setBlock(_bpxxxxx, _bsxxxxx, 3);
               if (world instanceof Level _levelxxxxx) {
                  if (!_levelxxxxx.isClientSide()) {
                     _levelxxxxx.playSound(
                        null,
                        new BlockPos((int)x, (int)y, (int)z),
                        (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.big_dripleaf.place")),
                        SoundSource.NEUTRAL,
                        1.0F,
                        1.0F
                     );
                  } else {
                     _levelxxxxx.playLocalSound(
                        x,
                        y,
                        z,
                        (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.big_dripleaf.place")),
                        SoundSource.NEUTRAL,
                        1.0F,
                        1.0F,
                        false
                     );
                  }
               }

               if (entity instanceof LivingEntity _entityxxxxxx) {
                  _entityxxxxxx.swing(InteractionHand.MAIN_HAND, true);
               }
            }
         }
      }
   }
}
