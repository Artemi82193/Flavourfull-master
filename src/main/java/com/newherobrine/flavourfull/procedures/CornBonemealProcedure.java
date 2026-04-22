package com.newherobrine.flavourfull.procedures;

import com.google.common.collect.UnmodifiableIterator;
import java.util.Map.Entry;
import javax.annotation.Nullable;
import com.newherobrine.flavourfull.init.FlavourfullModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.material.Material;
import net.minecraftforge.event.entity.player.PlayerInteractEvent.RightClickBlock;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.registries.ForgeRegistries;

@EventBusSubscriber
public class CornBonemealProcedure {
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
         if (ItemTags.getAllTags()
            .getTagOrEmpty(new ResourceLocation("forge:fertilizer"))
            .contains((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem())) {
            if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.CORN_STAGE_4_BOTTOM) {
               if (Math.random() < 0.7
                  && world.getBlockState(new BlockPos((int)x, (int)(y + 1.0), (int)z)).getBlock() == FlavourfullModBlocks.CORN_STAGE_5_MIDDLE) {
                  if (world instanceof ServerLevel _level) {
                     _level.sendParticles(ParticleTypes.HAPPY_VILLAGER, x, y, z, 5, 0.5, 0.5, 0.5, 0.1);
                  }

                  BlockPos _bp = new BlockPos((int)x, (int)(y + 1.0), (int)z);
                  BlockState _bs = FlavourfullModBlocks.CORN_STAGE_6_MIDDLE.defaultBlockState();
                  BlockState _bso = world.getBlockState(_bp);
                  UnmodifiableIterator var13 = _bso.getValues().entrySet().iterator();

                  while (var13.hasNext()) {
                     Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var13.next();
                     Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                     if (_property != null && _bs.getValue(_property) != null) {
                        try {
                           _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                        } catch (Exception var19) {
                        }
                     }
                  }

                  world.setBlock(_bp, _bs, 3);
                  (entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY).shrink(1);
                  if (entity instanceof LivingEntity _entity) {
                     _entity.swing(InteractionHand.MAIN_HAND, true);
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
               }

               if (Math.random() < 0.7
                  && world.getBlockState(new BlockPos((int)x, (int)(y + 1.0), (int)z)).getBlock() == FlavourfullModBlocks.CORN_STAGE_4_MIDDLE) {
                  if (world instanceof ServerLevel _levelx) {
                     _levelx.sendParticles(ParticleTypes.HAPPY_VILLAGER, x, y, z, 5, 0.5, 0.5, 0.5, 0.1);
                  }

                  BlockPos _bp = new BlockPos((int)x, (int)(y + 1.0), (int)z);
                  BlockState _bs = FlavourfullModBlocks.CORN_STAGE_5_MIDDLE.defaultBlockState();
                  BlockState _bso = world.getBlockState(_bp);
                  UnmodifiableIterator var50 = _bso.getValues().entrySet().iterator();

                  while (var50.hasNext()) {
                     Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var50.next();
                     Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                     if (_property != null && _bs.getValue(_property) != null) {
                        try {
                           _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                        } catch (Exception var18) {
                        }
                     }
                  }

                  world.setBlock(_bp, _bs, 3);
                  (entity instanceof LivingEntity _livEntxx ? _livEntxx.getMainHandItem() : ItemStack.EMPTY).shrink(1);
                  if (entity instanceof LivingEntity _entity) {
                     _entity.swing(InteractionHand.MAIN_HAND, true);
                  }

                  if (world instanceof Level _levelx) {
                     if (!_levelx.isClientSide()) {
                        _levelx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.bone_meal.use")),
                           SoundSource.PLAYERS,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelx.playLocalSound(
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
               }
            }

            if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.CORN_STAGE_3_BOTTOM) {
               (entity instanceof LivingEntity _livEntxxx ? _livEntxxx.getMainHandItem() : ItemStack.EMPTY).shrink(1);
               if (entity instanceof LivingEntity _entity) {
                  _entity.swing(InteractionHand.MAIN_HAND, true);
               }

               if (Math.random() < 0.4 && world.getBlockState(new BlockPos((int)x, (int)(y + 2.0), (int)z)).getMaterial() == Material.AIR) {
                  if (world instanceof ServerLevel _serverworld) {
                     StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("flavourfull", "corn_stage4"));
                     if (template != null) {
                        template.placeInWorld(
                           _serverworld,
                           new BlockPos((int)x, (int)y, (int)z),
                           new BlockPos((int)x, (int)y, (int)z),
                           new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
                           _serverworld.random,
                           3
                        );
                     }
                  }

                  if (world instanceof ServerLevel _levelxx) {
                     _levelxx.sendParticles(ParticleTypes.HAPPY_VILLAGER, x, y, z, 5, 0.5, 0.5, 0.5, 0.1);
                  }

                  if (world instanceof Level _levelxx) {
                     if (!_levelxx.isClientSide()) {
                        _levelxx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.bone_meal.use")),
                           SoundSource.PLAYERS,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelxx.playLocalSound(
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
               }
            }

            if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.CORN_STAGE_2) {
               (entity instanceof LivingEntity _livEntxxxx ? _livEntxxxx.getMainHandItem() : ItemStack.EMPTY).shrink(1);
               if (entity instanceof LivingEntity _entity) {
                  _entity.swing(InteractionHand.MAIN_HAND, true);
               }

               if (Math.random() < 0.4 && world.getBlockState(new BlockPos((int)x, (int)(y + 1.0), (int)z)).getMaterial() == Material.AIR) {
                  if (world instanceof ServerLevel _serverworldx) {
                     StructureTemplate template = _serverworldx.getStructureManager().getOrCreate(new ResourceLocation("flavourfull", "corn_stage3"));
                     if (template != null) {
                        template.placeInWorld(
                           _serverworldx,
                           new BlockPos((int)x, (int)y, (int)z),
                           new BlockPos((int)x, (int)y, (int)z),
                           new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
                           _serverworldx.random,
                           3
                        );
                     }
                  }

                  if (world instanceof ServerLevel _levelxxx) {
                     _levelxxx.sendParticles(ParticleTypes.HAPPY_VILLAGER, x, y, z, 5, 0.5, 0.5, 0.5, 0.1);
                  }

                  if (world instanceof Level _levelxxx) {
                     if (!_levelxxx.isClientSide()) {
                        _levelxxx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.bone_meal.use")),
                           SoundSource.PLAYERS,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelxxx.playLocalSound(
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
               }
            }

            if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.CORN_STAGE_1) {
               (entity instanceof LivingEntity _livEntxxxxx ? _livEntxxxxx.getMainHandItem() : ItemStack.EMPTY).shrink(1);
               if (entity instanceof LivingEntity _entity) {
                  _entity.swing(InteractionHand.MAIN_HAND, true);
               }

               if (Math.random() < 0.4) {
                  BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
                  BlockState _bs = FlavourfullModBlocks.CORN_STAGE_2.defaultBlockState();
                  BlockState _bso = world.getBlockState(_bp);
                  UnmodifiableIterator var51 = _bso.getValues().entrySet().iterator();

                  while (var51.hasNext()) {
                     Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var51.next();
                     Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                     if (_property != null && _bs.getValue(_property) != null) {
                        try {
                           _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                        } catch (Exception var17) {
                        }
                     }
                  }

                  world.setBlock(_bp, _bs, 3);
                  if (world instanceof ServerLevel _levelxxxx) {
                     _levelxxxx.sendParticles(ParticleTypes.HAPPY_VILLAGER, x, y, z, 5, 0.5, 0.5, 0.5, 0.1);
                  }

                  if (world instanceof Level _levelxxxx) {
                     if (!_levelxxxx.isClientSide()) {
                        _levelxxxx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.bone_meal.use")),
                           SoundSource.PLAYERS,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelxxxx.playLocalSound(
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
               }
            }
         }
      }
   }
}
