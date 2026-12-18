package Anomalies.divineblessings.events;

import Anomalies.divineblessings.gui.AbilityMenu;
import Anomalies.divineblessings.gui.EditEntitiesMenu;
import Anomalies.divineblessings.gui.GlobalManipulationMenu;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.UUIDUtil;
import net.minecraft.core.Vec3i;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.TickTask;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.ICancellableEvent;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import qouteall.imm_ptl.core.portal.global_portals.VerticalConnectingPortal;

import javax.management.Attribute;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

import static net.minecraft.world.entity.ai.attributes.Attributes.*;

public class AbilitiesVariables {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, "divineblessings");
    public static final DeferredRegister.DataComponents DATA_COMPONENTS =
            DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, "divineblessings");


    public static final ResourceKey<Level> PARALLELISM=ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("divineblessings", "parallelim"));

    public static final Supplier<AttachmentType<Float>> EVOLUTION_XP =
            ATTACHMENT_TYPES.register("evolution_xp", () ->
                    AttachmentType.builder(() -> 0.0f)
                            .serialize(Codec.FLOAT)
                            .build());

    public static final Supplier<AttachmentType<Set<String>>> EVOLUTION_XP_GRANTED =
            ATTACHMENT_TYPES.register("evolution_xp_granted", () ->
                    AttachmentType.builder((Supplier<Set<String>>) HashSet::new)
                            .serialize(Codec.STRING.listOf().xmap(HashSet::new, ArrayList::new))
                            .build());

    public static final Supplier<AttachmentType<Boolean>> SPACITALOVERRIDE =
            ATTACHMENT_TYPES.register("spacital_override", () ->
                    AttachmentType.builder(() -> false)
                            .serialize(Codec.BOOL)
                            .sync(ByteBufCodecs.BOOL)
                            .build());
    public static final Supplier<AttachmentType<Boolean>> CURSED =
            ATTACHMENT_TYPES.register("cursed", () ->
                    AttachmentType.builder(() -> false)
                            .serialize(Codec.BOOL)
                            .sync(ByteBufCodecs.BOOL)
                            .build());

    public static final Supplier<AttachmentType<Boolean>> IS_HEAT_RELATED =
            ATTACHMENT_TYPES.register("is_heat_related", () ->
                    AttachmentType.builder(() -> false)
                            .serialize(Codec.BOOL)
                            .sync(ByteBufCodecs.BOOL)
                            .build());
    public static final Supplier<AttachmentType<Boolean>> ERASE =
            ATTACHMENT_TYPES.register("erase_blocks", () ->
                    AttachmentType.builder(() -> false)
                            .serialize(Codec.BOOL)
                            .sync(ByteBufCodecs.BOOL)
                            .build());
    public static final Supplier<AttachmentType<Boolean>> BANISH =
            ATTACHMENT_TYPES.register("banish_entity", () ->
                    AttachmentType.builder(() -> false)
                            .serialize(Codec.BOOL)
                            .sync(ByteBufCodecs.BOOL)
                            .build());
    public static final Supplier<AttachmentType<Integer>> FrozenInTime =
            ATTACHMENT_TYPES.register("frozen_in_time", () ->
                    AttachmentType.builder(() -> 0)
                            .serialize(Codec.INT)
                            .build());
    public static final Supplier<AttachmentType<String>> Absolute =
            ATTACHMENT_TYPES.register("absolute", () ->
                    AttachmentType.builder(() -> "")
                            .serialize(Codec.STRING)
                            .build());
    public static final Supplier<AttachmentType<String>> Transcendent =
            ATTACHMENT_TYPES.register("transcendent", () ->
                    AttachmentType.builder(() -> "")
                            .serialize(Codec.STRING)
                            .build());

    public static final Supplier<AttachmentType<List<UUID>>> RoyalSubjectsHandler =
            ATTACHMENT_TYPES.register("royal_subjects", () ->
                    AttachmentType.builder((Supplier<List<UUID>>) ArrayList::new)
                            .serialize(UUIDUtil.CODEC.listOf())
                            .build());



    public static HashMap<BlockPos,Integer> ParadoxInducedBlocks= new HashMap<>();
    public static HashMap<Entity,Integer> ParadoxInducedEntities= new HashMap<>();
    public static HashMap<UUID,ArrayList<Integer>> divineBlessingsGifted= new HashMap<>();
    public static HashMap<Player, BlockPos> RespawnPoint= new HashMap<>();
    public static BlockPos pos;
    public static int n=1;
    public static HashMap<UUID, Integer> PlayerKills= new HashMap<>();
    public static final int RING_SEGMENTS = 32;
    public static final Supplier<AttachmentType<Integer>> WARPSPEEDVALUE =
            ATTACHMENT_TYPES.register("warp_speed", () ->
                    AttachmentType.builder(() -> 0)
                            .build());
    public static final UUID NONE = new UUID(0L, 0L);


    public static HashMap<UUID, SimpleContainer> divineBlessingsContainers = new HashMap<>();
    public static void StopTimeLocal(ServerPlayer serverPlayer, String uuid_str){
        UUID uuid = UUID.fromString(uuid_str);
        ServerLevel serverLevel= (ServerLevel) serverPlayer.level();
        Entity entity= serverLevel.getEntity(uuid);
        if(entity.getData(FrozenInTime) == 0){
            entity.setData(FrozenInTime,1);
        }
        else{
            entity.setData(FrozenInTime,0);
        }

    }
    public static void StopTime(Level level, Player player) {
        player.playSound(SoundEvents.PLAYER_LEVELUP, 1.0F, 1.0F);
        AABB aa = new AABB(player.blockPosition()).inflate(32);
        level.tickRateManager().setFrozen(true);
        player.level().getEntities(player,aa).forEach(entity->{if(entity instanceof Player&&!entity.equals(player)){
            if(!entity.getData(Transcendent).isEmpty()){
                ParadoxInducedEntities.put(entity,1);
            }
        }});
        player.removeEffect(MobEffects.MOVEMENT_SPEED);
        player.getAttribute(ATTACK_SPEED).setBaseValue(4.0);
        player.removeEffect(MobEffects.DIG_SPEED);
    }
    public static void SlowTime(Level level, LivingEntity livingEntity){
        livingEntity.playSound(SoundEvents.PLAYER_LEVELUP, 1.0F, 1.0F);
        MobEffectInstance speed=new MobEffectInstance(MobEffects.MOVEMENT_SPEED,1000000,140,false,false,false);
        MobEffectInstance haste=new MobEffectInstance(MobEffects.DIG_SPEED,1000000,50,false,false,false);
        AABB aa = new AABB(livingEntity.blockPosition()).inflate(32);
        livingEntity.level().getEntities(livingEntity,aa).forEach(entity->{if(entity instanceof Player&&!entity.equals(livingEntity)){
            Player player=(Player)entity;
            if(!entity.getData(Transcendent).isEmpty()){
                ParadoxInducedEntities.remove(player);
            }
        }});
        level.tickRateManager().setFrozen(false);
        float tick=0;
        level.tickRateManager().setTickRate(level.tickRateManager().tickrate()/2);
        tick=level.tickRateManager().tickrate()/2;
        if(tick<0.7){
            livingEntity.addEffect(speed);
            livingEntity.addEffect(haste);
            livingEntity.getAttribute(ATTACK_SPEED).setBaseValue(100.0);
        }
        livingEntity.sendSystemMessage(Component.literal(level.tickRateManager().tickrate()/2+" ticks"));
    }
    public static void SetNormalTime(Level level, LivingEntity livingEntity){
        livingEntity.playSound(SoundEvents.PLAYER_LEVELUP, 1.0F, 1.0F);
        AABB aa = new AABB(livingEntity.blockPosition()).inflate(32);
        livingEntity.level().getEntities(livingEntity,aa).forEach(entity->{if(entity instanceof Player&&!entity.equals(livingEntity)){
            Player player=(Player)entity;
            if(!player.getData(Transcendent).isEmpty()){
                ParadoxInducedEntities.remove(player);
            }
        }});
        level.tickRateManager().setFrozen(false);
        level.tickRateManager().setTickRate(20);
        livingEntity.removeEffect(MobEffects.MOVEMENT_SPEED);
        livingEntity.removeEffect(MobEffects.DIG_SPEED);
        livingEntity.getAttribute(ATTACK_SPEED).setBaseValue(4.0);
    }
    public static void SpeedUpTime(Level level, LivingEntity livingEntity){
        livingEntity.playSound(SoundEvents.PLAYER_LEVELUP, 1.0F, 1.0F);
        AABB aa = new AABB(livingEntity.blockPosition()).inflate(32);
        livingEntity.level().getEntities(livingEntity,aa).forEach(entity->{if(entity instanceof Player&&!entity.equals(livingEntity)){
            Player player=(Player)entity;
            if(!player.getData(Transcendent).isEmpty()){
                ParadoxInducedEntities.remove(player);
            }
        }});
        level.tickRateManager().setFrozen(false);
        level.tickRateManager().setTickRate(level.tickRateManager().tickrate()+20F);
        livingEntity.removeEffect(MobEffects.MOVEMENT_SPEED);
        livingEntity.removeEffect(MobEffects.DIG_SPEED);
        livingEntity.getAttribute(ATTACK_SPEED).setBaseValue(4.0);
    }
    public static void ParadoxSelf(Player player){
        player.playSound(SoundEvents.PLAYER_LEVELUP, 1.0F, 1.0F);
        if(AbilitiesVariables.ParadoxInducedEntities.containsKey(player)&&AbilitiesVariables.ParadoxInducedEntities.get(player).equals(1)) {
            AbilitiesVariables.ParadoxInducedEntities.remove(player);
        }
        else {
            AbilitiesVariables.ParadoxInducedEntities.put(player,1);
        }
    }
    public static void ParadoxVassal(Level level, Player player){
        player.playSound(SoundEvents.PLAYER_LEVELUP, 1.0F, 1.0F);
        AABB aabb=player.getBoundingBox().inflate(10);
        level.getEntities(player,aabb).forEach(entity->{
            if(!entity.equals(player)){
                if(AbilitiesVariables.ParadoxInducedEntities.containsKey(entity)){
                    AbilitiesVariables.ParadoxInducedEntities.remove(entity);
                }else{
                    AbilitiesVariables.ParadoxInducedEntities.put(entity,1);
                }

            }
        });
    }
    public static void DimensionalMerge(Player player){
        player.playSound(SoundEvents.PLAYER_LEVELUP, 1.0F, 1.0F);
        Level level=player.level();
        Registry<Level> dimensionRegistry= level.registryAccess().registryOrThrow(Registries.DIMENSION);
        Random rand=new Random();
        int randint=rand.nextInt(dimensionRegistry.size());
        for(var key:dimensionRegistry.registryKeySet()) {
            for (int i = 0; i < dimensionRegistry.registryKeySet().size(); i++) {
                if (i == randint) {
                    VerticalConnectingPortal.connect(level.dimension(), VerticalConnectingPortal.ConnectorType.ceil, key);
                }
                if (i == randint + 1) {
                    VerticalConnectingPortal.connect(level.dimension(), VerticalConnectingPortal.ConnectorType.floor, key);
                }


            }
        }
    }
    public static void OpenGlobalManipulationMenu(Player player){
        player.playSound(SoundEvents.HONEY_DRINK, 1.0F, 1.0F);
        Level level=player.level();
        if(level.isClientSide()){
            return;
        }
        ServerPlayer serverPlayer=(ServerPlayer)player;
        ItemStackHandler abilityItems=new ItemStackHandler(100);
        player.closeContainer();
        if(player.getData(Transcendent).equals("Chronos")){
            AABB aa=new AABB(player.blockPosition()).inflate(300);
            AtomicInteger index=new AtomicInteger();
            MinecraftServer mc=serverPlayer.getServer();
            for(ServerLevel serverLevel:mc.getAllLevels()){
                serverLevel.getEntities(null,aa).forEach(entity->{
                    ItemStack skullStack;
                    int position=index.getAndIncrement();
                    if(position<100){
                        if (entity instanceof Player) {
                            Player player2=(Player)entity;
                            skullStack= new ItemStack(Items.PLAYER_HEAD);
                            ResolvableProfile profile = new ResolvableProfile(player2.getGameProfile());
                            skullStack.set(net.minecraft.core.component.DataComponents.PROFILE, profile);
                            skullStack.set(DataComponents.CUSTOM_NAME, Component.literal(player2.getUUID().toString()));
                            abilityItems.setStackInSlot(position, skullStack);
                        }
                        else {
                            EntityType<?> entityType= entity.getType();
                            SpawnEggItem egg = SpawnEggItem.byId(entityType);
                            if(egg!=null){
                                ItemStack itemStack = new ItemStack(egg);
                                itemStack.set(DataComponents.CUSTOM_NAME, Component.literal(entity.getUUID().toString()));
                                abilityItems.setStackInSlot(position, itemStack);
                            }


                        }
                    }
                    else {
                        return;
                    }
                });
            }

            serverPlayer.openMenu(new SimpleMenuProvider(
                    (containerId, inventory, p) -> new GlobalManipulationMenu(containerId, inventory, abilityItems),
                    Component.literal("Global Manipulation")
            ));

        }
        if(player.getData(Transcendent).equals("Apothesis")){
            AABB aa=new AABB(player.blockPosition()).inflate(300);
            AtomicInteger index=new AtomicInteger();
            player.getData(RoyalSubjectsHandler).forEach(entity_uuid->{
                MinecraftServer mc=serverPlayer.getServer();
                for(ServerLevel serverLevel:mc.getAllLevels()){
                    Entity entity= serverLevel.getEntity(entity_uuid);
                    ItemStack skullStack;
                    int position=index.getAndIncrement();
                    if(position<100){
                        if(entity!=null){
                            if (entity instanceof Player) {
                                Player player2=(Player)entity;
                                skullStack= new ItemStack(Items.PLAYER_HEAD);
                                ResolvableProfile profile = new ResolvableProfile(player2.getGameProfile());
                                skullStack.set(net.minecraft.core.component.DataComponents.PROFILE, profile);
                                abilityItems.setStackInSlot(position, skullStack);
                                break;
                            }
                            else {
                                EntityType<?> entityType= entity.getType();
                                SpawnEggItem egg = SpawnEggItem.byId(entityType);
                                if(egg!=null){
                                    ItemStack itemStack = new ItemStack(egg);
                                    itemStack.set(DataComponents.CUSTOM_NAME, Component.literal(entity.getUUID().toString()));
                                    abilityItems.setStackInSlot(position, itemStack);
                                    break;

                                }


                            }
                        }

                    }
                    else {
                        return;
                    }
                }

            });
            serverPlayer.openMenu(new SimpleMenuProvider(
                    (containerId, inventory, p) -> new GlobalManipulationMenu(containerId, inventory, abilityItems),
                    Component.literal("Global Manipulation")
            ));

        }
        if(player.getData(Transcendent).equals("Chorasis")){
            AABB aa=new AABB(player.blockPosition()).inflate(300);
            AtomicInteger index=new AtomicInteger();
            MinecraftServer mc=serverPlayer.getServer();
            for(ServerLevel serverLevel:mc.getAllLevels()){
                serverLevel.getEntities(player,aa).forEach(entity->{
                    ItemStack skullStack;
                    int position=index.getAndIncrement();
                    if(position<100){
                        if (entity instanceof Player) {
                            Player player2=(Player)entity;
                            skullStack= new ItemStack(Items.PLAYER_HEAD);
                            ResolvableProfile profile = new ResolvableProfile(player2.getGameProfile());
                            skullStack.set(net.minecraft.core.component.DataComponents.PROFILE, profile);
                            abilityItems.setStackInSlot(position, skullStack);
                        }
                        else {
                            EntityType<?> entityType= entity.getType();
                            SpawnEggItem egg = SpawnEggItem.byId(entityType);
                            if(egg!=null){
                                ItemStack itemStack = new ItemStack(egg);
                                itemStack.set(DataComponents.CUSTOM_NAME, Component.literal(entity.getUUID().toString()));
                                abilityItems.setStackInSlot(position, itemStack);
                            }


                        }
                    }
                    else {
                        return;
                    }
                });
            }

            serverPlayer.openMenu(new SimpleMenuProvider(
                    (containerId, inventory, p) -> new GlobalManipulationMenu(containerId, inventory, abilityItems),
                    Component.literal("Global Manipulation")
            ));

        }

    }
    public static void ThunderStrike(Player player,String uuid_str){
        player.playSound(SoundEvents.EVOKER_PREPARE_ATTACK, 1.0F, 1.0F);
        if(player.level().isClientSide()){
            return;
        }
        UUID uuid=UUID.fromString(uuid_str);
        ServerLevel serverLevel=(ServerLevel)player.level();
        Entity entity= serverLevel.getEntity(uuid);
        BlockPos blockPos= new BlockPos((int)entity.position().x,(int)entity.position().y,(int)entity.position().z);
        EntityType.LIGHTNING_BOLT.spawn(serverLevel,blockPos,MobSpawnType.COMMAND);

    }
    public static void LightOnFire(Player player,String uuid_str){
        player.playSound(SoundEvents.BLAZE_BURN, 1.0F, 1.0F);
        if(player.level().isClientSide()){
            return;
        }
        UUID uuid=UUID.fromString(uuid_str);
        ServerLevel serverLevel=(ServerLevel)player.level();
        Entity entity= serverLevel.getEntity(uuid);
        if(entity!=null){
            entity.igniteForSeconds(3600);
        }

    }
    public static void BlowUP(Player player,String uuid_str){
        player.playSound(SoundEvents.CREEPER_PRIMED, 1.0F, 1.0F);
        if(player.level().isClientSide()){
            return;
        }
        UUID uuid=UUID.fromString(uuid_str);
        ServerLevel serverLevel=(ServerLevel)player.level();
        Entity entity= serverLevel.getEntity(uuid);
        if(entity!=null){
            serverLevel.explode(entity, entity.position().x,entity.position().y+5,entity.position().z,15, Level.ExplosionInteraction.TNT);

        }

    }
    public static void LookUP(Player player,String uuid_str){
        MinecraftServer mc= player.getServer();
        UUID entity_uuid =  UUID.fromString(uuid_str);
        for(ServerLevel serverLevel:mc.getAllLevels()) {
            Entity entity = serverLevel.getEntity(entity_uuid);
            if(entity instanceof LivingEntity livingEntity){
                livingEntity.setXRot(-90);
                break;
            }
        }
    }
    public static void Curse(Player player){
        MinecraftServer mc= player.getServer();
        for(UUID uuid:player.getData(RoyalSubjectsHandler)){
                for(ServerLevel serverLevel:mc.getAllLevels()) {
                    Entity entity = serverLevel.getEntity(uuid);
                    if(entity instanceof LivingEntity livingEntity){
                        livingEntity.setData(CURSED, true);
                        break;
                    }
                }
    }


    }
    public static void CurseLocal(Player player,String uuid_str){
        MinecraftServer mc= player.getServer();
        UUID entity_uuid =  UUID.fromString(uuid_str);
        for(ServerLevel serverLevel:mc.getAllLevels()) {
            Entity entity = serverLevel.getEntity(entity_uuid);
            if(entity instanceof LivingEntity livingEntity){
                livingEntity.setData(CURSED, true);
                break;
            }
        }




    }
    public static void Decay(Player player){
        MinecraftServer mc= player.getServer();
        for(UUID uuid:player.getData(RoyalSubjectsHandler)){
            for(ServerLevel serverLevel:mc.getAllLevels()) {
                Entity entity = serverLevel.getEntity(uuid);
                if(entity instanceof LivingEntity livingEntity){
                    MobEffectInstance withering= new MobEffectInstance(MobEffects.WITHER,10000,3,false,false);
                    MobEffectInstance poison= new MobEffectInstance(MobEffects.POISON,10000,3,false,false);
                    livingEntity.addEffect(withering);
                    livingEntity.addEffect(poison);
                    break;
                }
            }
        }

    }
    public static void DecayLocal(Player player,String uuid_str){
        MinecraftServer mc= player.getServer();
        UUID entity_uuid =  UUID.fromString(uuid_str);
        for(ServerLevel serverLevel:mc.getAllLevels()) {
            Entity entity = serverLevel.getEntity(entity_uuid);
            if(entity instanceof LivingEntity livingEntity){
                MobEffectInstance withering= new MobEffectInstance(MobEffects.WITHER,10000,3,false,false);
                MobEffectInstance poison= new MobEffectInstance(MobEffects.POISON,10000,3,false,false);
                livingEntity.addEffect(withering);
                livingEntity.addEffect(poison);
                break;
            }
        }

    }

    public static ServerPlayer getServerPlayer(Player player){
        ServerPlayer serverPlayer=(ServerPlayer)player;
        return serverPlayer;
    }
    public static void Bless(Player player){
        MinecraftServer mc= player.getServer();
        for(UUID uuid:player.getData(RoyalSubjectsHandler)){
            for(ServerLevel serverLevel:mc.getAllLevels()) {
                Entity entity = serverLevel.getEntity(uuid);
                if(entity instanceof LivingEntity livingEntity){
                    MobEffectInstance regen= new MobEffectInstance(MobEffects.REGENERATION,10000,3,false,false);
                    MobEffectInstance resistance= new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,10000,3,false,false);
                    MobEffectInstance strength= new MobEffectInstance(MobEffects.DAMAGE_BOOST,10000,3,false,false);
                    livingEntity.addEffect(regen);
                    livingEntity.addEffect(resistance);
                    livingEntity.addEffect(strength);
                    break;
                }
            }
        }

    }
    public static void BlessLocal(Player player,String uuid_str){
        MinecraftServer mc= player.getServer();
        UUID entity_uuid =  UUID.fromString(uuid_str);
        for(ServerLevel serverLevel:mc.getAllLevels()) {
            Entity entity = serverLevel.getEntity(entity_uuid);
            if(entity instanceof LivingEntity livingEntity){
                MobEffectInstance regen= new MobEffectInstance(MobEffects.REGENERATION,10000,3,false,false);
                MobEffectInstance resistance= new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,10000,3,false,false);
                MobEffectInstance strength= new MobEffectInstance(MobEffects.DAMAGE_BOOST,10000,3,false,false);
                livingEntity.addEffect(regen);
                livingEntity.addEffect(resistance);
                livingEntity.addEffect(strength);
                break;
            }
        }



    }
    public static void Summon(Player player){
        for(UUID uuid:player.getData(RoyalSubjectsHandler)){
            MinecraftServer mc= player.getServer();
            Entity entity=null;
            for(ServerLevel serverLevel:mc.getAllLevels()){
                entity= serverLevel.getEntity(uuid);
                if(entity!=null){
                    LivingEntity livingEntity= (LivingEntity) entity;
                    livingEntity.teleportTo((ServerLevel) player.level(),player.getX(),player.getY(),player.getZ(),Set.of(),player.getYRot(),player.getXRot());
                    break;
                }
            }



        }

    }
    public static void SummonLocal(Player player,String uuid_str){
        if(player.level().isClientSide){
            return;
        }
        MinecraftServer mc= player.getServer();
        Entity entity=null;
        UUID uuid =  UUID.fromString(uuid_str);
        for(ServerLevel serverLevel:mc.getAllLevels()){
            entity= serverLevel.getEntity(uuid);
            if(entity!=null){
                LivingEntity livingEntity= (LivingEntity) entity;
                livingEntity.teleportTo((ServerLevel) player.level(),player.getX(),player.getY(),player.getZ(),Set.of(),player.getYRot(),player.getXRot());
                break;
            }
        }



    }

    public static void Weaken(Player player){
        for(UUID uuid:player.getData(RoyalSubjectsHandler)){
            MinecraftServer mc= player.getServer();
            for(ServerLevel serverLevel:mc.getAllLevels()) {
                Entity entity = serverLevel.getEntity(uuid);
                if(entity instanceof LivingEntity livingEntity){
                    double max=livingEntity.getAttribute(MAX_HEALTH).getBaseValue();
                    livingEntity.getAttribute(MAX_HEALTH).setBaseValue(max-1);
                    break;
                }
            }
        }

    }
    public static void WeakenLocal(Player player,String uuid_str){
        MinecraftServer mc= player.getServer();
        UUID entity_uuid =  UUID.fromString(uuid_str);
        for(ServerLevel serverLevel:mc.getAllLevels()) {
            Entity entity = serverLevel.getEntity(entity_uuid);
            if(entity instanceof LivingEntity livingEntity){
                double max=livingEntity.getAttribute(MAX_HEALTH).getBaseValue();
                livingEntity.getAttribute(MAX_HEALTH).setBaseValue(max-1);
                break;
            }
        }
    }

    public static void Abolish(Player player,String uuid_str){
        MinecraftServer mc= player.getServer();
        UUID entity_uuid =  UUID.fromString(uuid_str);
        for(ServerLevel serverLevel:mc.getAllLevels()) {
            Entity entity = serverLevel.getEntity(entity_uuid);
            if(entity instanceof LivingEntity livingEntity){
                for(var attribute:BuiltInRegistries.ATTRIBUTE.holders().toList()){
                    if(livingEntity.getAttribute(attribute)!=null){
                        if(!attribute.is(MOVEMENT_SPEED)){
                            livingEntity.getAttribute(attribute).setBaseValue(1);
                        }

                    }

                }
            }

        }




    }
    public static void Blind(Player player){
        for(UUID uuid:player.getData(RoyalSubjectsHandler)){
            MinecraftServer mc= player.getServer();
            for(ServerLevel serverLevel:mc.getAllLevels()) {
                Entity entity = serverLevel.getEntity(uuid);
                if(entity instanceof LivingEntity livingEntity){
                    MobEffectInstance blindness= new MobEffectInstance(MobEffects.BLINDNESS,10000,3,false,false);
                    livingEntity.addEffect(blindness);
                    break;
                }
            }
        }

    }
    public static void Erase(Player player){
        if(player.getData(ERASE).equals(true)){
            player.setData(ERASE,false);
        }
        else{
            player.setData(ERASE,true);
        }
        System.out.println(player.getData(ERASE));
    }
    public static void Banish(Player player){
        if(player.getData(BANISH).equals(true)){
            player.setData(BANISH,false);
        }
        else {
            player.setData(BANISH,true);
        }
    }

    public static void Envelop(Player player){
        MinecraftServer mc=player.getServer();
        ServerLevel serverLevel=mc.getLevel(AbilitiesVariables.PARALLELISM);
        ServerLevel current=(ServerLevel) player.level();
        if(!current.equals(serverLevel)){
            player.teleportTo(serverLevel,player.getX(),player.getY(),player.getZ(),Set.of(),player.getYRot(),player.getXRot());
        }
        else{
            serverLevel=mc.getLevel(Level.OVERWORLD);
            player.teleportTo(serverLevel,player.getX(),player.getY(),player.getZ(),Set.of(),player.getYRot(),player.getXRot());
        }

    }
    public static void EnvelopLocal(Player player,String uuid_str){
        if(player.level().isClientSide){
            return;
        }
        ServerLevel serverLevel=(ServerLevel)player.level();
        UUID uuid =  UUID.fromString(uuid_str);
        Entity entity= serverLevel.getEntity(uuid);
        MinecraftServer mc=player.getServer();
        serverLevel=mc.getLevel(AbilitiesVariables.PARALLELISM);
        ServerLevel current=(ServerLevel) player.level();
        if(entity!=null){
            LivingEntity livingEntity= (LivingEntity) entity;
            if(!current.equals(serverLevel)){
                livingEntity.teleportTo(serverLevel,0,42,0,Set.of(),player.getYRot(),0);
                ChunkPos chunkPos=new ChunkPos(0,0);
                serverLevel.setChunkForced(chunkPos.x , chunkPos.z , true);
            }
            else{
                livingEntity.teleportTo(current,player.getX(),player.getY(),player.getZ(),Set.of(),livingEntity.getYRot(),livingEntity.getXRot());
            }

        }



    }
    public static void BlindLocal(Player player,String uuid_str){
        if(player.level().isClientSide){
            return;
        }
        ServerLevel serverLevel=(ServerLevel)player.level();
        UUID uuid =  UUID.fromString(uuid_str);
        Entity entity= serverLevel.getEntity(uuid);
        if(entity!=null){
            MobEffectInstance blindness= new MobEffectInstance(MobEffects.BLINDNESS,10000,3,false,false);
            LivingEntity livingEntity= (LivingEntity) entity;
            livingEntity.addEffect(blindness);

        }



    }
    public static void LookDown(Player player,String uuid_str){
        MinecraftServer mc= player.getServer();
        UUID entity_uuid =  UUID.fromString(uuid_str);
        for(ServerLevel serverLevel:mc.getAllLevels()) {
            Entity entity = serverLevel.getEntity(entity_uuid);
            if(entity instanceof LivingEntity livingEntity){
                livingEntity.setXRot(90);
                break;
            }
        }
    }
    public static void Live(Player player,String uuid_str){
        MinecraftServer mc= player.getServer();
        UUID entity_uuid =  UUID.fromString(uuid_str);
        for(ServerLevel serverLevel:mc.getAllLevels()) {
            Entity entity = serverLevel.getEntity(entity_uuid);
            if(entity instanceof LivingEntity livingEntity){
                livingEntity.setHealth(20);
                livingEntity.getActiveEffects().clear();
                if ((livingEntity instanceof Player)){
                    Player p=(Player)livingEntity;
                    p.getFoodData().setFoodLevel(20);
                }
                break;
            }
        }
    }
    public static void OpenEditEntitiesMenu(Player player,String uuid){
        player.playSound(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0F, 1.0F);
        Level level=player.level();
        if(level.isClientSide()){
            return;
        }
        ServerPlayer serverPlayer=(ServerPlayer)player;
        ItemStackHandler abilityItems=new ItemStackHandler(54);
        player.closeContainer();
        if(player.getData(Transcendent).equals("Chronos")||player.getData(Absolute).equals("Tempus")){
            ItemStack thunderStrike=new ItemStack(Items.LIGHTNING_ROD);
            ItemStack fire=new ItemStack(Items.BLAZE_POWDER);
            ItemStack explosion=new ItemStack(Items.CREEPER_HEAD);
            ItemStack lookup=new ItemStack(Items.ARROW);
            ItemStack lookdown=new ItemStack(Items.BEDROCK);
            ItemStack live=new ItemStack(Items.GRASS_BLOCK);
            ItemStack entity=new ItemStack(Items.PLAYER_HEAD);
            ItemStack stop=new ItemStack(Items.COBWEB);
            entity.set(DataComponents.CUSTOM_NAME, Component.literal(uuid));
            thunderStrike.set(DataComponents.CUSTOM_NAME, Component.literal("Thunder Strike"));
            fire.set(DataComponents.CUSTOM_NAME, Component.literal("Light On Fire"));
            explosion.set(DataComponents.CUSTOM_NAME, Component.literal("Blow Up"));
            lookup.set(DataComponents.CUSTOM_NAME, Component.literal("Look Up"));
            lookdown.set(DataComponents.CUSTOM_NAME, Component.literal("Look Down"));
            live.set(DataComponents.CUSTOM_NAME, Component.literal("Live"));
            stop.set(DataComponents.CUSTOM_NAME, Component.literal("StopLocal"));
            abilityItems.setStackInSlot(0,thunderStrike);
            abilityItems.setStackInSlot(1,fire);
            abilityItems.setStackInSlot(2,explosion);
            abilityItems.setStackInSlot(3,lookup);
            abilityItems.setStackInSlot(4,lookdown);
            abilityItems.setStackInSlot(5,live);
            abilityItems.setStackInSlot(6,stop);
            abilityItems.setStackInSlot(7,entity);
            serverPlayer.openMenu(new SimpleMenuProvider(
                    (containerId, inventory, p) -> new EditEntitiesMenu(containerId, inventory, abilityItems),
                    Component.literal("Entity Manipulation Menu")
            ));

        }
        if(player.getData(Transcendent).equals("Apothesis")){
            ItemStack curse_subjects=new ItemStack(Items.WITHER_SKELETON_SKULL);
            ItemStack blind_subjects=new ItemStack(Items.SPIDER_EYE);
            ItemStack wither_subjects=new ItemStack(Items.WITHER_ROSE);
            ItemStack entity=new ItemStack(Items.PLAYER_HEAD);
            ItemStack weaken_subjects=new ItemStack(Items.CHAIN);
            ItemStack bless_subjects=new ItemStack(Items.GLOWSTONE_DUST);
            ItemStack openGlobal=new ItemStack(Items.BOOKSHELF);
            ItemStack summon_subjects = new ItemStack(Items.ENDER_PEARL);
            ItemStack abolish=new ItemStack(Items.DIAMOND_AXE);
            ItemStack envelop_local=new ItemStack(Items.BLACK_CONCRETE_POWDER);

            entity.set(DataComponents.CUSTOM_NAME, Component.literal(uuid));
            curse_subjects.set(DataComponents.CUSTOM_NAME, Component.literal("Curse"));
            blind_subjects.set(DataComponents.CUSTOM_NAME, Component.literal("Blind"));
            wither_subjects.set(DataComponents.CUSTOM_NAME, Component.literal("Decay"));
            weaken_subjects.set(DataComponents.CUSTOM_NAME, Component.literal("Weaken"));
            bless_subjects.set(DataComponents.CUSTOM_NAME, Component.literal("Bless"));
            openGlobal.set(DataComponents.CUSTOM_NAME, Component.literal("Global"));
            summon_subjects.set(DataComponents.CUSTOM_NAME, Component.literal("Summon"));
            abolish.set(DataComponents.CUSTOM_NAME, Component.literal("Abolish"));
            envelop_local.set(DataComponents.CUSTOM_NAME, Component.literal("Envelop"));

            abilityItems.setStackInSlot(0,curse_subjects);
            abilityItems.setStackInSlot(1,wither_subjects);
            abilityItems.setStackInSlot(2,weaken_subjects);
            abilityItems.setStackInSlot(3,bless_subjects);
            abilityItems.setStackInSlot(4,openGlobal);
            abilityItems.setStackInSlot(5,summon_subjects);
            abilityItems.setStackInSlot(6,blind_subjects);
            abilityItems.setStackInSlot(7,entity);
            abilityItems.setStackInSlot(8,abolish);
            abilityItems.setStackInSlot(9,envelop_local);

            serverPlayer.openMenu(new SimpleMenuProvider(
                    (containerId, inventory, p) -> new EditEntitiesMenu(containerId, inventory, abilityItems),
                    Component.literal("Entity Manipulation Menu")
            ));
        }


    }
    public static ItemStackHandler buildAbilityItems(Player player){
        ItemStackHandler inventory=new ItemStackHandler(27);
        if((player.getData(Absolute).equals("Eldritch Warp"))){
            ItemStack wraith=new ItemStack(Items.PHANTOM_MEMBRANE);
            ItemStack dimensional_merge=new ItemStack(Items.END_PORTAL_FRAME);
            ItemStack global=new ItemStack(Items.BOOKSHELF);
            dimensional_merge.set(DataComponents.CUSTOM_NAME, Component.literal("Dimensional Merge"));
            wraith.set(DataComponents.CUSTOM_NAME, Component.literal("Wraith"));
            global.set(DataComponents.CUSTOM_NAME, Component.literal("Global"));
            inventory.setStackInSlot(0,wraith);
            inventory.setStackInSlot(1,dimensional_merge);
            inventory.setStackInSlot(2,global);
            return inventory;
        }
        if(player.getData(Transcendent).equals("Chorasis")){
            ItemStack wraith=new ItemStack(Items.PHANTOM_MEMBRANE);
            ItemStack dimensional_merge=new ItemStack(Items.END_PORTAL_FRAME);
            ItemStack global=new ItemStack(Items.BOOKSHELF);
            dimensional_merge.set(DataComponents.CUSTOM_NAME, Component.literal("Dimensional Merge"));
            wraith.set(DataComponents.CUSTOM_NAME, Component.literal("Wraith"));
            global.set(DataComponents.CUSTOM_NAME, Component.literal("Global"));
            inventory.setStackInSlot(0,wraith);
            inventory.setStackInSlot(1,dimensional_merge);
            inventory.setStackInSlot(2,global);
            ItemStack banish=new ItemStack(Items.PAPER);
            banish.set(DataComponents.CUSTOM_NAME, Component.literal("Banish"));
            inventory.setStackInSlot(3,banish);
            return inventory;
        }
        if(player.getData(Transcendent).equals("Chronos")){
            ItemStack stoptime=new ItemStack(Items.COBWEB);
            ItemStack slowtime=new ItemStack(Items.CHAIN);
            ItemStack speedtime=new ItemStack(Items.BEACON);
            ItemStack normaltime=new ItemStack(Items.GLOWSTONE_DUST);
            ItemStack openGlobal=new ItemStack(Items.BOOKSHELF);
            ItemStack paradoxself = new ItemStack(Items.ELYTRA);
            ItemStack paradoxvassal = new ItemStack(Items.ENDER_EYE);
            stoptime.set(DataComponents.CUSTOM_NAME, Component.literal("Stop"));
            slowtime.set(DataComponents.CUSTOM_NAME, Component.literal("Slow"));
            speedtime.set(DataComponents.CUSTOM_NAME, Component.literal("SpeedUp"));
            normaltime.set(DataComponents.CUSTOM_NAME, Component.literal("Normal"));
            openGlobal.set(DataComponents.CUSTOM_NAME, Component.literal("Global"));
            paradoxself.set(DataComponents.CUSTOM_NAME, Component.literal("Self Enforced Paradox"));
            paradoxvassal.set(DataComponents.CUSTOM_NAME, Component.literal("Paradox Vassal"));
            inventory.setStackInSlot(0,stoptime);
            inventory.setStackInSlot(1,slowtime);
            inventory.setStackInSlot(2,speedtime);
            inventory.setStackInSlot(3,normaltime);
            inventory.setStackInSlot(4,openGlobal);
            inventory.setStackInSlot(5,paradoxself);
            inventory.setStackInSlot(6,paradoxvassal);
            return inventory;
        }
        if(player.getData(Transcendent).equals("Apothesis")){
            ItemStack curse_subjects=new ItemStack(Items.WITHER_SKELETON_SKULL);
            ItemStack blind_subjects=new ItemStack(Items.SPIDER_EYE);
            ItemStack wither_subjects=new ItemStack(Items.WITHER_ROSE);
            ItemStack weaken_subjects=new ItemStack(Items.CHAIN);
            ItemStack bless_subjects=new ItemStack(Items.GLOWSTONE_DUST);
            ItemStack openGlobal=new ItemStack(Items.BOOKSHELF);
            ItemStack summon_subjects = new ItemStack(Items.ENDER_PEARL);
            ItemStack envelop = new ItemStack(Items.BLACK_CONCRETE_POWDER);
            ItemStack erase=new ItemStack(Items.PAPER);
            curse_subjects.set(DataComponents.CUSTOM_NAME, Component.literal("Curse"));
            blind_subjects.set(DataComponents.CUSTOM_NAME, Component.literal("Blind"));
            wither_subjects.set(DataComponents.CUSTOM_NAME, Component.literal("Decay"));
            weaken_subjects.set(DataComponents.CUSTOM_NAME, Component.literal("Weaken"));
            bless_subjects.set(DataComponents.CUSTOM_NAME, Component.literal("Bless"));
            openGlobal.set(DataComponents.CUSTOM_NAME, Component.literal("Global"));
            summon_subjects.set(DataComponents.CUSTOM_NAME, Component.literal("Summon"));
            envelop.set(DataComponents.CUSTOM_NAME, Component.literal("Envelop"));
            erase.set(DataComponents.CUSTOM_NAME, Component.literal("Erase"));
            inventory.setStackInSlot(0,curse_subjects);
            inventory.setStackInSlot(1,wither_subjects);
            inventory.setStackInSlot(2,weaken_subjects);
            inventory.setStackInSlot(3,bless_subjects);
            inventory.setStackInSlot(4,openGlobal);
            inventory.setStackInSlot(5,summon_subjects);
            inventory.setStackInSlot(6,blind_subjects);
            inventory.setStackInSlot(7,envelop);
            inventory.setStackInSlot(8,erase);

            return inventory;
        }
        return null;

    }
    public static void Paradox(ServerPlayer p){
        Vec3 look=p.getLookAngle().normalize();
        Vec3 eyepos=p.getEyePosition();

        for(int i=0;i<11;i++){
            Vec3 target=eyepos.add(look.scale(i));
            BlockPos blockPos = BlockPos.containing(target);
            if(!p.level().getBlockState(blockPos).isAir()){
                if(AbilitiesVariables.ParadoxInducedBlocks.containsKey(blockPos)){
                    AbilitiesVariables.ParadoxInducedBlocks.remove(blockPos);
                }
                else {
                    AbilitiesVariables.ParadoxInducedBlocks.put(blockPos,1);
                }
                break;
            }
        }
    }
    public static void Wraith(ServerPlayer p){
        if(!p.level().isClientSide){
            UUID uuid=p.getUUID();
            ServerLevel serverLevel=(ServerLevel) p.level();
            if(p.getData(Transcendent).equals("Chorasis")){
                if(p.gameMode.getGameModeForPlayer().isSurvival()||p.gameMode.getGameModeForPlayer().isCreative()){
                    p.setGameMode(GameType.SPECTATOR);
                }

            }



        }

    }
}
