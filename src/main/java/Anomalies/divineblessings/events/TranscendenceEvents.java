package Anomalies.divineblessings.events;

import Anomalies.divineblessings.buildingpieces.StructureBuilder;
import Anomalies.divineblessings.gui.AbilityMenu;
import Anomalies.divineblessings.gui.AbilityScreen;
import Anomalies.divineblessings.items.ModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.telemetry.TelemetryProperty;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.Vec3i;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Ravager;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.block.AirBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.trialspawner.TrialSpawner;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.util.TriState;
import net.neoforged.neoforge.event.ServerChatEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.EntityMobGriefingEvent;
import net.neoforged.neoforge.event.entity.living.LivingChangeTargetEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.entity.player.ItemEntityPickupEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.level.ExplosionEvent;
import net.neoforged.neoforge.event.level.PistonEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.items.ItemStackHandler;

import javax.management.Attribute;
import java.util.*;

import static Anomalies.divineblessings.events.AbilitiesVariables.*;
import static net.minecraft.world.entity.ai.attributes.Attributes.*;

public class TranscendenceEvents {
    public TranscendenceEvents(IEventBus modBus) {
        NeoForge.EVENT_BUS.register(this);
    }
    @SubscribeEvent
    public void onChatEvent(ServerChatEvent e) {
        ServerPlayer p = e.getPlayer();
        UUID uuid = p.getUUID();
        Level level=p.level();
        if(level.isClientSide) return;
        ServerLevel serverlevel=p.serverLevel();
        Registry<EntityType<?>> entityRegistry= serverlevel.registryAccess().registryOrThrow(Registries.ENTITY_TYPE);
        Registry<Block> blockRegistry= serverlevel.registryAccess().registryOrThrow(Registries.BLOCK);
        Registry<Item> itemRegistry= serverlevel.registryAccess().registryOrThrow(Registries.ITEM);
        String msg=e.getMessage().getString().toLowerCase().trim();
        BlockPos pos = new BlockPos(p.blockPosition().above(1));
        if(msg.equals("apothesis")){
            p.setData(Transcendent,"Apothesis");

        }
        if(msg.equals("poiesis")){
            p.setData(Transcendent,"Poiesis");

        }
        if(msg.equals("chronos")){
            p.setData(Transcendent,"Chronos");

        }
        if(msg.equals("chorasis")){
            p.setData(Transcendent,"Chorasis");

        }

        if(p.isHolding(ModItems.ESSENCE_OF_TRANSPORTATION.asItem())){
            ItemStack stack = p.getItemInHand(InteractionHand.MAIN_HAND);
            stack.set(DataComponents.CUSTOM_NAME, Component.literal(msg));
            e.setCanceled(true);

        }
        else if(p.getData(Transcendent).equals("Poiesis")){
            HitResult hit= p.pick(3,0.0F,false);
            BlockPos sightpos=new BlockPos(0,0,0);
            if(hit.getType() == HitResult.Type.MISS||hit.getType() == HitResult.Type.BLOCK){
                sightpos=new BlockPos(BlockPos.containing(hit.getLocation()));

            }
            if(p.isHolding(Items.WOODEN_SWORD)){
                for(var item:itemRegistry){
                    ItemStack stack = new ItemStack(item,64);
                    ItemStack single = new ItemStack(item,1);
                    ResourceLocation id = itemRegistry.getKey(item);
                    if (id == null) continue;
                    String itemName = id.getPath();
                    if(itemName.contains(msg)||msg.contains(itemName)){
                        if(item.getDefaultInstance().isStackable()){
                            p.getInventory().add(stack);
                        }
                        else {
                            p.getInventory().add(single);
                        }

                    }
                }
            }
            else if(p.isHolding(Items.SHIELD)){
                for(var entity:entityRegistry){
                    ResourceLocation id = entityRegistry.getKey(entity);
                    if (id == null) continue;
                    String entityName = id.getPath();
                    if(entityName.contains(msg)||msg.contains(entityName)){
                        entity.spawn(serverlevel,pos, MobSpawnType.TRIGGERED);

                    }
                }
            }
            else if(p.isHolding(Items.TRIDENT)){
                for(var block:blockRegistry){
                    ResourceLocation id = blockRegistry.getKey(block);
                    if (id == null) continue;
                    String blockName = id.getPath();
                    if(blockName.contains(msg)||msg.contains(blockName)){
                        level.setBlock(sightpos,block.defaultBlockState(),3);
                    }
                }
            }



            if(msg.equals("floor")){
                new StructureBuilder(level,p).buildFloor(80,8,Blocks.AMETHYST_BLOCK);
            }
            if(msg.equals("wall")){
                new StructureBuilder(level,p).buildWall(80,8,Blocks.AMETHYST_BLOCK);
            }
            if(msg.equals("ceiling")){
                new StructureBuilder(level,p).buildCeiling(8,8,Blocks.AMETHYST_BLOCK);
            }
        }

        else if (p.getData(Transcendent).equals("Chorasis")){
            if(msg.equals("wraith")){
                if(!p.gameMode.getGameModeForPlayer().isSurvival()&&!p.gameMode.getGameModeForPlayer().isCreative()){
                    p.setGameMode(GameType.SURVIVAL);
                }
                e.setCanceled(true);

            }
        }
    }
    @SubscribeEvent
    public void ExplosionEvent(ExplosionEvent.Detonate e){
        Iterator<BlockPos> it=e.getAffectedBlocks().iterator();
        while(it.hasNext()){
            BlockPos pos=it.next();
            if(AbilitiesVariables.ParadoxInducedBlocks.containsKey(pos)&&AbilitiesVariables.ParadoxInducedBlocks.get(pos)==1){
                it.remove();
            }
        }



    }
    @SubscribeEvent
    public void onBlockPlace(BlockEvent.EntityPlaceEvent e) {
        if(e.getLevel().isClientSide()){
            return;
        }
        if(e.getEntity() instanceof ServerPlayer){
            ServerPlayer player=(ServerPlayer)e.getEntity();
            ServerLevel serverLevel=player.serverLevel();
            if(!serverLevel.dimension().equals(PARALLELISM)){
                return;
            }

            MinecraftServer mc=player.getServer();
            ChunkPos chunkPos= new ChunkPos(e.getPos());
            ServerLevel overworld=mc.getLevel(Level.OVERWORLD);
            if(overworld!=null){
                overworld.setChunkForced(chunkPos.x, chunkPos.z, true);
                overworld.setBlock(e.getPos(),e.getPlacedBlock(),3);
                overworld.setChunkForced(chunkPos.x, chunkPos.z, false);
            }

        }
    }
    @SubscribeEvent
    public void PushedByPiston(PistonEvent.Pre e){
        BlockPos pos=e.getFaceOffsetPos();
        if(AbilitiesVariables.ParadoxInducedBlocks.containsKey(pos)&&AbilitiesVariables.ParadoxInducedBlocks.get(pos)==1){
            e.setCanceled(true);
        }

    }
    @SubscribeEvent
    public void EntityGriefing(EntityMobGriefingEvent e){
        Entity entity=e.getEntity();
        if(AbilitiesVariables.ParadoxInducedEntities.containsKey(entity)&&AbilitiesVariables.ParadoxInducedEntities.get(entity)==1){
            e.setCanGrief(false);
        }

    }
    @SubscribeEvent
    public void EntityPickupEvent(ItemEntityPickupEvent.Pre e){
        Entity entity=e.getPlayer();
        if(AbilitiesVariables.ParadoxInducedEntities.containsKey(entity)&&AbilitiesVariables.ParadoxInducedEntities.get(entity)==1){
            e.setCanPickup(TriState.FALSE);
        }
    }
    @SubscribeEvent
    public void onPlayerAttackingEntity(AttackEntityEvent e){
        Entity entity=e.getEntity();
        if (entity.getData(Transcendent).equals("Chronos")||entity.getData(Absolute).equals("Tempus")){
            Player p=(Player)e.getEntity();
            if(p.getMainHandItem().is(Items.CLOCK)){
                AbilitiesVariables.OpenEditEntitiesMenu(p,e.getTarget().getUUID().toString());
            }
            return;
        }
        if (entity.getData(Transcendent).equals("Apothesis")){
            Player p=(Player)e.getEntity();

            if(!p.getMainHandItem().is(ModItems.FLESH_OF_UNION)){
                if(!(e.getTarget() instanceof Ravager)){
                    List<UUID> list = p.getData(RoyalSubjectsHandler);
                    if(!list.contains(e.getTarget().getUUID())){
                        ServerLevel serverLevel=(ServerLevel) e.getTarget().level();
                        list.add(e.getTarget().getUUID());
                        if(e.getTarget().isAlive()){
                            ChunkPos chunkPos=new ChunkPos(e.getTarget().blockPosition());
                            serverLevel.setChunkForced(chunkPos.x , chunkPos.z , true);

                        }
                        p.setData(RoyalSubjectsHandler,list);
                    }


                }
            }
            else {
                AbilitiesVariables.OpenEditEntitiesMenu(p,e.getTarget().getUUID().toString());
            }


        }
        if(AbilitiesVariables.ParadoxInducedEntities.containsKey(entity)&&AbilitiesVariables.ParadoxInducedEntities.get(entity)==1){
            e.setCanceled(true);
            return;
        }
    }
    @SubscribeEvent
    public void onEntityTickPre(EntityTickEvent.Pre e) {
        int frozen=e.getEntity().getData(FrozenInTime);
        if(frozen==1){
            e.setCanceled(true);
        }

    }

    @SubscribeEvent
    public void onIncomingDamage(LivingIncomingDamageEvent e) {
        Entity attacker=e.getSource().getEntity();
        if(AbilitiesVariables.ParadoxInducedEntities.containsKey(attacker)){
            e.setCanceled(true);
        }
        if(e.getEntity().getData(CURSED)){
            e.getEntity().setData(CURSED, false);
            e.getEntity().hurt(e.getSource(),e.getAmount()*500);
            e.getEntity().setData(CURSED, true);

        }
        if(attacker instanceof Player){
            Player p=(Player)attacker;
            if(p.getData(Transcendent).equals("Chorasis")){
                if(p.getData(BANISH).equals(true)&&!p.isHolding(ModItems.ESSENCE_OF_DIMENSION.asItem())&&!p.isHolding(ModItems.ESSENCE_OF_LOOPING.asItem())&&!p.isHolding(ModItems.ESSENCE_OF_NULLZONE.asItem())&&!p.isHolding(ModItems.ESSENCE_OF_TRANSPORTATION.asItem())){
                    LivingEntity living=e.getEntity();
                    if(!living.equals(p)){
                        living.teleportTo(living.getX(),living.getY()-1000,living.getZ());
                    }

                }



            }
        }

    }
    @SubscribeEvent
    public void PlayerRightClick(PlayerInteractEvent.RightClickItem e){
        BlockPos pos=e.getPos();
        Level level=e.getLevel();
        if(level.isClientSide){
            return;
        }
        ServerPlayer  serverPlayer=(ServerPlayer) e.getEntity();
        ItemStackHandler abilityItems= AbilitiesVariables.buildAbilityItems(serverPlayer);

        if(serverPlayer.getData(Transcendent).equals("Chronos")){
            if(serverPlayer.getMainHandItem().is(Items.CLOCK)){
                serverPlayer.openMenu(new SimpleMenuProvider(
                        (containerId, inventory, p) -> new AbilityMenu(containerId, inventory, abilityItems),
                        Component.literal("Abilities")
                ));
            }
        }
        if (serverPlayer.getData(Absolute).equals("Tempus")){
            if(serverPlayer.getMainHandItem().is(Items.CLOCK)){
                if(serverPlayer.getMainHandItem().is(Items.CLOCK)){
                    AbilitiesVariables.OpenEditEntitiesMenu(serverPlayer,serverPlayer.getUUID().toString());
            }
        }
        }

        if(serverPlayer.getData(Transcendent).equals("Apothesis")){
            if(serverPlayer.getMainHandItem().is(ModItems.FLESH_OF_UNION)){
                serverPlayer.openMenu(new SimpleMenuProvider(
                        (containerId, inventory, p) -> new AbilityMenu(containerId, inventory, abilityItems),
                        Component.literal("Abilities")
                ));
            }
        }

    }

    @SubscribeEvent
    public void PlayerLeftClick(PlayerInteractEvent.LeftClickBlock e){
        Level level =e.getLevel();
        Player player=e.getEntity();
        BlockPos pos=e.getPos();
        if(AbilitiesVariables.ParadoxInducedBlocks.containsKey(pos)&&AbilitiesVariables.ParadoxInducedBlocks.get(pos)==1){
            e.setCanceled(true);
        }
        if(player.getData(Transcendent).equals("Apothesis")){
            if(player.getData(ERASE).equals(true)){
                level.setBlock(e.getPos(), Blocks.AIR.defaultBlockState(),3);
            }


        }
        Entity entity=e.getEntity();
        if(AbilitiesVariables.ParadoxInducedEntities.containsKey(entity)&&AbilitiesVariables.ParadoxInducedEntities.get(entity)==1){
            e.setCanceled(true);
        }

    }
    @SubscribeEvent
    public void onLivingEntityTick(EntityTickEvent.Post e) {
        if ((e.getEntity() instanceof Player)) {
            Player player = (Player) e.getEntity();
            UUID uuid = player.getUUID();
            if(!player.getData(Transcendent).isEmpty()){
                player.clearFire();
                player.removeEffect(MobEffects.DARKNESS);
                player.removeEffect(MobEffects.LEVITATION);
                player.removeEffect(MobEffects.JUMP);
                player.removeEffect(MobEffects.HUNGER);
                player.setRemainingFireTicks(0);
                player.getFoodData().setFoodLevel(20);
                if(divineBlessingsGifted.containsKey(uuid)){
                    AbilitiesVariables.divineBlessingsGifted.get(uuid).clear();
                }
                if (!player.getData(Absolute).equals("RoyalHandler")&&!player.getData(Transcendent).equals("Apothesis")) {
                    player.setData(RoyalSubjectsHandler,new ArrayList<>());

                }


            }
            if(player.getData(Transcendent).equals("Apothesis")){
                if(player.level().dimension().equals(PARALLELISM)){
                    if(!player.getAbilities().flying&&!player.getAbilities().instabuild){
                        player.getAbilities().flying=true;
                        player.getAbilities().mayfly=true;
                        player.getAbilities().instabuild=true;
                        player.onUpdateAbilities();

                    }
                    player.resetFallDistance();
                }
                else{
                    if(player.getAbilities().flying&&player.getAbilities().instabuild){
                        player.getAbilities().flying=false;
                        player.getAbilities().mayfly=false;
                        player.getAbilities().instabuild=false;
                        player.onUpdateAbilities();
                    }
                }
            }


        }





    }


    @SubscribeEvent
    public void onDamage(LivingIncomingDamageEvent e)
    {
        Entity entity=e.getEntity();
        if(!(entity instanceof Player)){
            if(AbilitiesVariables.ParadoxInducedEntities.containsKey(entity)){
                e.setCanceled(true);
            }
        }

        if(entity instanceof Player){
            Player player = (Player) entity;
            if(AbilitiesVariables.ParadoxInducedEntities.containsKey(player)&&!player.getData(Transcendent).isEmpty()){
                e.setCanceled(true);
            }
            else if (player.getData(Transcendent).equals("Poiesis")){
                e.setAmount(e.getAmount()*0.0008F);
            }
            else if(player.getData(Transcendent).equals("Chronos")){
                e.setAmount(e.getAmount()*0.002F);
            }
            else if (player.getData(Transcendent).equals("Chorasis")) {
                e.setAmount(e.getAmount()*0.001F);

            }
            else if (player.getData(Transcendent).equals("Apothesis")) {
                e.setAmount(e.getAmount()*0.001F);

            }

        }

    }
}
