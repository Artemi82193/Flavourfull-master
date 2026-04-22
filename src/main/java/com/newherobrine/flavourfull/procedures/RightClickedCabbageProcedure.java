package com.newherobrine.flavourfull.procedures;

import com.google.common.collect.UnmodifiableIterator;
import java.util.Random;
import java.util.Map.Entry;
import javax.annotation.Nullable;
import com.newherobrine.flavourfull.init.FlavourfullModBlocks;
import com.newherobrine.flavourfull.init.FlavourfullModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.event.entity.player.PlayerInteractEvent.RightClickBlock;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.registries.ForgeRegistries;

@EventBusSubscriber
public class RightClickedCabbageProcedure {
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
         if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.CABBAGE_BLOCK
            && ItemTags.getAllTags()
               .getTagOrEmpty(new ResourceLocation("forge:shears"))
               .contains((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem())) {
            if (entity instanceof LivingEntity _entity) {
               _entity.swing(InteractionHand.MAIN_HAND, true);
            }

            BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
            BlockState _bs = FlavourfullModBlocks.CARVED_CABBAGE.defaultBlockState();
            BlockState _bso = world.getBlockState(_bp);
            UnmodifiableIterator _property = _bso.getValues().entrySet().iterator();

            while (_property.hasNext()) {
               Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)_property.next();
               Property _propertyx = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
               if (_propertyx != null && _bs.getValue(_propertyx) != null) {
                  try {
                     _bs = (BlockState)_bs.setValue((Property)_propertyx, (Comparable)entry.getValue());
                  } catch (Exception var17) {
                  }
               }
            }

            label63: {
               world.setBlock(_bp, _bs, 3);
               Direction _dir = entity.getDirection().getOpposite();
               BlockPos _pos = new BlockPos((int)x, (int)y, (int)z);
               _bso = world.getBlockState(_pos);
               if (_bso.getBlock().getStateDefinition().getProperty("facing") instanceof DirectionProperty _dp && _dp.getPossibleValues().contains(_dir)) {
                  world.setBlock(_pos, (BlockState)_bso.setValue((Property)_dp, (Comparable)_dir), 3);
                  break label63;
               }

               if (_bso.getBlock().getStateDefinition().getProperty("axis") instanceof EnumProperty _ap && _ap.getPossibleValues().contains(_dir.getAxis())) {
                  world.setBlock(_pos, (BlockState)_bso.setValue((Property)_ap, (Comparable)_dir.getAxis()), 3);
               }
            }

            if (world instanceof Level _level && !_level.isClientSide()) {
               ItemEntity entityToSpawn = new ItemEntity(_level, x + 0.5, y + 0.5, z + 0.5, new ItemStack(FlavourfullModItems.CABBAGE_SEEDS));
               entityToSpawn.setPickUpDelay(10);
               _level.addFreshEntity(entityToSpawn);
            }

            if (world instanceof Level _level) {
               if (!_level.isClientSide()) {
                  _level.playSound(
                     null,
                     new BlockPos((int)x, (int)y, (int)z),
                     (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.hoe.till")),
                     SoundSource.PLAYERS,
                     1.0F,
                     1.0F
                  );
               } else {
                  _level.playLocalSound(
                     x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.hoe.till")), SoundSource.PLAYERS, 1.0F, 1.0F, false
                  );
               }
            }

            ItemStack _ist = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
            if (_ist.hurt(1, new Random(), null)) {
               _ist.shrink(1);
               _ist.setDamageValue(0);
            }
         }
      }
   }
}
