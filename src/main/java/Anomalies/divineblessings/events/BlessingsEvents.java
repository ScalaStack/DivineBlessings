package Anomalies.divineblessings.events;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.AABB;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.neoforge.event.entity.living.LivingFallEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.level.BlockDropsEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

import java.util.*;
import static Anomalies.divineblessings.events.AbilitiesVariables.*;
import static net.minecraft.world.entity.ai.attributes.Attributes.*;

public class BlessingsEvents {



    public BlessingsEvents(IEventBus modBus) {
        NeoForge.EVENT_BUS.register(this);


    }
    @SubscribeEvent
    public void onJoin(PlayerEvent.PlayerLoggedInEvent e) {
        if(e.getEntity().getType() == EntityType.PLAYER) {

            Random rand = new Random();
            ArrayList<Integer> divineProtectionList = new ArrayList<>();
            int randamount=rand.nextInt(53); //23
            Player player = e.getEntity();
            UUID playerUUID = player.getUUID();
            if(player.getServer().overworld().getGameTime()<=20){
                if(divineBlessingsGifted.get(playerUUID)!=null&&!divineBlessingsGifted.get(playerUUID).isEmpty()){
                    divineBlessingsGifted.get(playerUUID).clear();
                }


            }
            //add if(!divineProtectionGifted.containsKey(player)) {} for finished mod

            //for(int i=0;i<randamount;i++) {
                //int randint=rand.nextInt(500);
                //if (!divineProtectionList.contains(randint)) {
                    //divineProtectionList.add(randint);
                //}

           //}
            //for (int i=0; i<50; i++){
                //divineProtectionList.add(i);
            //}


            divineBlessingsGifted.put(player.getUUID(), divineProtectionList);
            System.out.println(player.getName().getString()+divineProtectionList);
        }

    }

    @SubscribeEvent
    public void onDamageTaken(LivingIncomingDamageEvent e)
    {
        if(e.getEntity().getType() == EntityType.PLAYER) {
            Player player = (Player)e.getEntity();
            UUID playerUUID = player.getUUID();
            if(divineBlessingsGifted.get(playerUUID).contains(34)) {
                if(e.getSource().getEntity() instanceof LivingEntity) {
                    LivingEntity livingEntity = (LivingEntity)e.getSource().getEntity();
                    DamageSource source = livingEntity.level().damageSources().generic();
                    livingEntity.hurt(source,e.getAmount()*0.5F);
                    player.sendSystemMessage(Component.literal(livingEntity.getHealth()+""));
                }
            }
            if(divineBlessingsGifted.get(playerUUID).contains(11)&&divineBlessingsGifted.get(playerUUID).contains(14)&&divineBlessingsGifted.get(playerUUID).contains(15)&&divineBlessingsGifted.get(playerUUID).contains(16)&& divineBlessingsGifted.get(playerUUID).contains(18)&&divineBlessingsGifted.get(playerUUID).contains(35)&&divineBlessingsGifted.get(playerUUID).contains(37)) {
                e.setAmount(e.getAmount() * 0.05F);

            }
            else if(divineBlessingsGifted.get(playerUUID).contains(11)) {
                e.setAmount(e.getAmount() * 0.5F);
            }

        }

    }


    @SubscribeEvent
    public void OnAttemptingToBreak(PlayerEvent.BreakSpeed e) {
        Player player=e.getEntity();
        UUID playerUUID = player.getUUID();
        if(divineBlessingsGifted.get(playerUUID).contains(25)) {
            e.setNewSpeed(1024F);
        }
        if(divineBlessingsGifted.get(player.getUUID()).contains(22)&&divineBlessingsGifted.get(playerUUID).contains(25)&&divineBlessingsGifted.get(playerUUID).contains(30)&&divineBlessingsGifted.get(playerUUID).contains(5)&&divineBlessingsGifted.get(playerUUID).contains(12)){
            int x=e.getPosition().get().getX();
            int y=e.getPosition().get().getY();
            int z=e.getPosition().get().getZ();
            player.level().explode(player,x,y,z,10, Level.ExplosionInteraction.TNT);
        }
    }

    @SubscribeEvent
    public void onRespawn(PlayerEvent.PlayerRespawnEvent e) {
        if(e.getEntity().getType() == EntityType.PLAYER) {
            Player player = e.getEntity();
            UUID playerUUID = player.getUUID();
            if(divineBlessingsGifted.get(playerUUID).contains(7)) {
                if(player instanceof ServerPlayer serverPlayer) {

                    serverPlayer.setRespawnPosition(Level.OVERWORLD,new BlockPos(RespawnPoint.get(player)),0,true,false);
                }

            }
            if(e.getEntity().getType() == EntityType.PLAYER) {
                if(!player.isShiftKeyDown()&&!player.isShiftKeyDown()&&divineBlessingsGifted.get(playerUUID).contains(6)) {
                    player.getAttribute(MOVEMENT_SPEED).setBaseValue(0.25);
                }
            }
            if(divineBlessingsGifted.get(playerUUID).contains(20)){
                MobEffectInstance mobEffectInstance= new MobEffectInstance(MobEffects.NIGHT_VISION,1000000,1);
                player.addEffect(mobEffectInstance);


            }

            if(divineBlessingsGifted.get(playerUUID).contains(23)){
                MobEffectInstance mobEffectInstance= new MobEffectInstance(MobEffects.REGENERATION,1000000,2);
                player.addEffect(mobEffectInstance);


            }



        }


    }
    @SubscribeEvent
    public void onPlayerAttack(AttackEntityEvent e) {
        Player player=e.getEntity();
        UUID playerUUID = player.getUUID();

    }
    @SubscribeEvent
    public void onDeath(LivingDeathEvent e) {
        if(e.getEntity().getType() == EntityType.PLAYER) {
            Player player = (Player) e.getEntity();
            UUID playerUUID = player.getUUID();
            if(player instanceof ServerPlayer serverPlayer) {
                RespawnPoint.put(player,serverPlayer.getRespawnPosition());
            }

            if(divineBlessingsGifted.get(playerUUID).contains(7)) {
                if(player instanceof ServerPlayer serverPlayer) {
                    if(serverPlayer.getStats().getValue(Stats.CUSTOM.get(Stats.DEATHS))==0){
                        serverPlayer.setRespawnPosition(Level.OVERWORLD,new BlockPos(serverPlayer.getBlockX(),serverPlayer.getBlockY(),serverPlayer.getBlockZ()),0,true,false);
                        serverPlayer.server.execute(()->{serverPlayer.server.getPlayerList().respawn(serverPlayer,false, Entity.RemovalReason.KILLED);});
                    }


                }

            }
            if(divineBlessingsGifted.get(playerUUID).contains(8)) {
                if(player instanceof ServerPlayer serverPlayer) {
                    serverPlayer.setRespawnPosition(Level.OVERWORLD,new BlockPos(serverPlayer.getBlockX(),serverPlayer.getBlockY(),serverPlayer.getBlockZ()),0,true,false);
                    serverPlayer.server.execute(()->{serverPlayer.server.getPlayerList().respawn(serverPlayer,false, Entity.RemovalReason.KILLED);});
                }


            }
        }


    }
    @SubscribeEvent
    public void onDamage(LivingIncomingDamageEvent e) {
        if(e.getEntity().getType() == EntityType.PLAYER) {
            Player player = (Player) e.getEntity();
            UUID playerUUID = player.getUUID();
            if(divineBlessingsGifted.get(playerUUID).contains(1)) {
                if(e.getSource().is(DamageTypes.IN_FIRE)||e.getSource().is(DamageTypes.HOT_FLOOR)||e.getSource().is(DamageTypes.ON_FIRE)||e.getSource().is(DamageTypes.LAVA)||e.getSource().is(DamageTypes.DRAGON_BREATH)||e.getSource().is(DamageTypes.FIREBALL)||e.getSource().is(DamageTypes.UNATTRIBUTED_FIREBALL)){
                    e.setCanceled(true);


                }

            }
            if(divineBlessingsGifted.get(playerUUID).contains(4)) {
                if(e.getSource().is(DamageTypes.WITHER)||e.getSource().is(DamageTypes.MAGIC)||e.getSource().is(DamageTypes.INDIRECT_MAGIC)){
                    e.setCanceled(true);
                }

            }
            if(divineBlessingsGifted.get(playerUUID).contains(14)) {
                if(e.getSource().is(DamageTypes.DROWN)||e.getSource().is(DamageTypes.FALLING_BLOCK)||e.getSource().is(DamageTypes.IN_WALL)){
                    e.setCanceled(true);
                }

            }
            if(divineBlessingsGifted.get(playerUUID).contains(15)) {
                if(e.getSource().is(DamageTypes.FREEZE)){
                    e.setCanceled(true);
                }

            }
            if(divineBlessingsGifted.get(playerUUID).contains(16)) {
                if(e.getSource().is(DamageTypes.LIGHTNING_BOLT)){
                    e.setCanceled(true);
                }

            }
            if(divineBlessingsGifted.get(playerUUID).contains(17)) {
                if(e.getSource().is(DamageTypes.STARVE)){
                    e.setCanceled(true);
                }

            }
            if(divineBlessingsGifted.get(playerUUID).contains(18)) {
                if(e.getSource().is(DamageTypes.FALL)){
                    e.setCanceled(true);
                }

            }
        }
    }
    @SubscribeEvent
    public void onBlockDrops(BlockDropsEvent e) {
        if(e.getPos()==AbilitiesVariables.pos&&!(e.getState().getBlock() instanceof CropBlock)){
            e.getDrops().clear();
        }
    }

    @SubscribeEvent
    public void onBlockDrop(BlockDropsEvent e) {
        if(e.getBreaker() instanceof Player) {
            Player player = (Player) e.getBreaker();
            UUID playerUUID = player.getUUID();
            if(divineBlessingsGifted.get(playerUUID).contains(12)) {
                ItemStack itemStack= new ItemStack(e.getState().getBlock().asItem());
                ItemEntity itemEntity= new ItemEntity(player.level(),player.getX(),player.getY(),player.getZ(),itemStack);
                if(e.getState().getBlock() instanceof CropBlock){
                    List<ItemEntity> currentDrops = new ArrayList<>(e.getDrops());
                    for(ItemEntity drop : currentDrops) {
                        e.getDrops().add(drop.copy());
                        e.getDrops().add(drop.copy());
                        e.getDrops().add(drop.copy());
                    }
                }


            }

        }

    }



    @SubscribeEvent
    public void onBlockBreak(BlockEvent.BreakEvent e) {
        Player player=e.getPlayer();
        UUID playerUUID = player.getUUID();
        if(divineBlessingsGifted.get(playerUUID).contains(10)) {
            AbilitiesVariables.pos=e.getPos();
            ItemStack itemStack= new ItemStack(e.getState().getBlock().asItem());
            ItemStack cobble=new ItemStack(Items.COBBLESTONE);
            if(!itemStack.is(Items.STONE)&&!itemStack.is(Items.CARROT)&&!itemStack.is(Items.WHEAT)&&!itemStack.is(Items.POTATO)&&!itemStack.is(Items.BEETROOT)&&!itemStack.is(Items.CHORUS_FRUIT)){
                player.getInventory().add(itemStack);
            }
            else {
                player.getInventory().add(cobble);
            }

        }

    }
    @SubscribeEvent
    public void onLivingPRE(EntityTickEvent.Post e) {
        if (e.getEntity() instanceof Player) {
            Player player = (Player) e.getEntity();
            if (divineBlessingsGifted.get(player.getUUID()).contains(19)) {
                player.setOnGround(true);



            }
        }

    }
    @SubscribeEvent
    public void onLivingJump(LivingEvent.LivingJumpEvent e) {
        if (e.getEntity() instanceof Player) {
            Player player = (Player) e.getEntity();
            if (divineBlessingsGifted.get(player.getUUID()).contains(19)) {
                player.resetFallDistance();
            }
        }
    }
    @SubscribeEvent
    public void onFall(LivingFallEvent e) {
        if(e.getEntity() instanceof Player) {
            Player player = (Player) e.getEntity();
            AABB area = new AABB(player.blockPosition()).inflate(10);
            if (divineBlessingsGifted.get(player.getUUID()).contains(38)) {
                if(e.getDistance()>10){
                    for(int i=0; i< player.level().getEntitiesOfClass(LivingEntity.class,area).size();i++){
                        if(!player.level().getEntitiesOfClass(LivingEntity.class,area).get(i).equals(player)){
                            player.level().getEntitiesOfClass(LivingEntity.class,area).get(i).setRemainingFireTicks((int)e.getDistance());
                            player.level().getEntitiesOfClass(LivingEntity.class,area).get(i).hurt(player.level().damageSources().explosion(player,null),e.getDistance());
                            player.level().playSound(null,player.getX(), player.getY(), player.getZ(), SoundEvents.GENERIC_EXPLODE,SoundSource.BLOCKS,10.0F,1.0F) ;

                        }


                    }
                    for(int i=0; i<e.getDistance();i++){
                        double falldistance=e.getDistance() * 0.6;
                        int radius = (int)(falldistance * 0.6);
                        for (int x = -radius; x <= radius; x += 1) {
                            for (int y = -radius; y <= radius; y += 1) {
                                for (int z = -radius; z <= radius; z += 1) {
                                    if (x * x + y * y + z * z <= radius * radius) {
                                        BlockPos pos = player.blockPosition().offset(x,y,z);
                                        BlockState blockState= player.level().getBlockState(pos);
                                        if (blockState.isAir() || blockState.getBlock() == Blocks.BEDROCK) continue;
                                        player.level().setBlock(pos, Blocks.AIR.defaultBlockState(), 3);

                                }}
                            }
                        }

                    }


                }


            }
        }
    }

    @SubscribeEvent
    public void onLiving(EntityTickEvent.Post e) {
        if(e.getEntity() instanceof Player) {
            Player player = (Player) e.getEntity();
            UUID playerUUID = player.getUUID();
            if(!divineBlessingsGifted.containsKey(playerUUID))return;
            MobEffectInstance regen= new MobEffectInstance(MobEffects.REGENERATION,1000000,2);
            MobEffectInstance night_vision= new MobEffectInstance(MobEffects.NIGHT_VISION,1000000,1);
            if(divineBlessingsGifted.get(player.getUUID()).contains(22)&&divineBlessingsGifted.get(playerUUID).contains(25)&&divineBlessingsGifted.get(playerUUID).contains(30)&&divineBlessingsGifted.get(playerUUID).contains(5)&&divineBlessingsGifted.get(playerUUID).contains(12)){
                player.getAttribute(ATTACK_DAMAGE).setBaseValue(35);
                player.getAttribute(ATTACK_KNOCKBACK).setBaseValue(3);


            }else{
                player.getAttribute(ATTACK_DAMAGE).setBaseValue(1);
                player.getAttribute(ATTACK_KNOCKBACK).setBaseValue(0);
            }
            if(e.getEntity().getType() == EntityType.PLAYER) {
                if(!player.isShiftKeyDown()&&divineBlessingsGifted.get(playerUUID).contains(6)) {
                    player.getAttribute(MOVEMENT_SPEED).setBaseValue(0.35);
                }
                else if(!divineBlessingsGifted.get(playerUUID).contains(6)){
                    player.getAttribute(MOVEMENT_SPEED).setBaseValue(0.1);
                }
            }
            if(divineBlessingsGifted.get(playerUUID).contains(20)){
                player.addEffect(night_vision);
            }
            else{
                player.removeEffect(MobEffects.NIGHT_VISION);
            }
            if(divineBlessingsGifted.get(playerUUID).contains(23)){
                player.addEffect(regen);

            }
            else{
                player.removeEffect(MobEffects.REGENERATION);
            }
            if(divineBlessingsGifted.get(playerUUID).contains(21)){
                player.getFoodData().setSaturation(100);


            }

            if(divineBlessingsGifted.get(playerUUID).contains(31)){
                player.setSilent(true);


            }
            if(!player.onGround()&&divineBlessingsGifted.get(playerUUID).contains(32)){
                player.getWeaponItem().setDamageValue(player.getWeaponItem().getDamageValue()*2);

            }
            if(divineBlessingsGifted.get(playerUUID).contains(33)){
                player.setPortalCooldown(0);


            }

            if(divineBlessingsGifted.get(playerUUID).contains(26)){
                if(player.isCrouching()){
                    player.getAttribute(JUMP_STRENGTH).setBaseValue(6.5);
                }
                else {
                    player.getAttribute(JUMP_STRENGTH).setBaseValue(0.42);

                }



            }
            if(divineBlessingsGifted.get(playerUUID).contains(27)){
                player.getAttribute(STEP_HEIGHT).setBaseValue(400);
            }
            if(divineBlessingsGifted.get(playerUUID).contains(28)){
                player.getAttribute(LUCK).setBaseValue(1024);
            }
            if(divineBlessingsGifted.get(playerUUID).contains(29)){
                player.getAttribute(WATER_MOVEMENT_EFFICIENCY).setBaseValue(1000);
            }
            if(divineBlessingsGifted.get(playerUUID).contains(30)){
                player.getAttribute(SWEEPING_DAMAGE_RATIO).setBaseValue(1);
            }
            if(e.getEntity().getType() == EntityType.PLAYER) {
                player = (Player) e.getEntity();
                BlockState blockState= player.level().getBlockState(player.blockPosition());
                if(blockState.getBlock() instanceof LiquidBlock&&!player.isSwimming()&&!player.isShiftKeyDown()&&divineBlessingsGifted.get(playerUUID).contains(2)) {
                    player.setPos(player.getX(), player.getY()+0.4, player.getZ());
                    player.setDeltaMovement(player.getDeltaMovement().x(), 0.0D, player.getDeltaMovement().z());
                    player.resetFallDistance();
                }
                if((divineBlessingsGifted.get(playerUUID).contains(35))){
                    player.removeEffect(MobEffects.RAID_OMEN);
                    player.removeEffect(MobEffects.POISON);
                    player.removeEffect(MobEffects.WITHER);
                    player.removeEffect(MobEffects.WEAKNESS);
                    player.removeEffect(MobEffects.MOVEMENT_SLOWDOWN);
                    player.removeEffect(MobEffects.UNLUCK);
                    player.removeEffect(MobEffects.HUNGER);
                    player.removeEffect(MobEffects.HARM);
                    player.removeEffect(MobEffects.INFESTED);

                }
                if((divineBlessingsGifted.get(playerUUID).contains(36))){
                    player.removeEffect(MobEffects.SLOW_FALLING);
                }
                if((divineBlessingsGifted.get(playerUUID).contains(37))){
                    player.self().setTicksFrozen(0);
                }
                if((divineBlessingsGifted.get(playerUUID).contains(38))){
                    player.removeEffect(MobEffects.DARKNESS);
                }

            }
            player = (Player) e.getEntity();
            if(player.tickCount%20==0&&!player.level().isClientSide()&&!player.isShiftKeyDown()&&divineBlessingsGifted.get(playerUUID).contains(13)) {
                int radius=20;
                for(int x=-radius;x<radius;x++) {
                    for(int y=-radius;y<radius;y++) {
                        for(int z=-radius;z<radius;z++) {
                            BlockPos pos = player.blockPosition().offset(x,y,z);
                            BlockState blockState=player.level().getBlockState(pos);
                            if(blockState.is(Blocks.FARMLAND)){
                                BlockPos cropPos=pos.above();
                                BlockState cropBlockState=player.level().getBlockState(cropPos);
                                if(cropBlockState.getBlock() instanceof BonemealableBlock) {
                                    BonemealableBlock farmBlock=(BonemealableBlock) cropBlockState.getBlock();
                                    ServerLevel serverLevel=(ServerLevel) player.level();
                                    farmBlock.performBonemeal(serverLevel, player.level().random,cropPos,cropBlockState);
                                }

                            }

                        }
                    }
                }
            }
            AABB box = player.getBoundingBox().inflate(5);
            if(divineBlessingsGifted.get(playerUUID).contains(3)){
                for(Entity entity:player.level().getEntities(player, box)) {
                    if(entity instanceof Projectile p&&p.getOwner()!=player) {
                        entity.setDeltaMovement(entity.getDeltaMovement().multiply(0, 0, 0));
                        entity.discard();



                    }
                }
            }
            if(divineBlessingsGifted.get(playerUUID).contains(5)) {
                Holder<Enchantment> sharpness = player.level().registryAccess()
                        .registryOrThrow(Registries.ENCHANTMENT)
                        .getHolderOrThrow(Enchantments.SHARPNESS);
                Holder<Enchantment> unbreaking = player.level().registryAccess()
                        .registryOrThrow(Registries.ENCHANTMENT)
                        .getHolderOrThrow(Enchantments.UNBREAKING);
                ItemAttributeModifiers modifiers_main=player.getItemInHand(InteractionHand.MAIN_HAND).getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
                ItemAttributeModifiers modifiers_off=player.getItemInHand(InteractionHand.OFF_HAND).getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
                boolean isMainAWeapon= modifiers_main.modifiers().stream().anyMatch(entry -> entry.attribute().is(Attributes.ATTACK_DAMAGE));
                boolean isOFFAWeapon= modifiers_off.modifiers().stream().anyMatch(entry -> entry.attribute().is(Attributes.ATTACK_DAMAGE));
                if(isMainAWeapon){
                    player.getItemInHand(InteractionHand.MAIN_HAND).enchant(sharpness,5);
                    player.getItemInHand(InteractionHand.MAIN_HAND).enchant(unbreaking,3);
                }
                if(isOFFAWeapon){
                    player.getItemInHand(InteractionHand.OFF_HAND).enchant(sharpness,5);
                    player.getItemInHand(InteractionHand.OFF_HAND).enchant(unbreaking,3);
                }


            }
            if(divineBlessingsGifted.get(playerUUID).contains(9)) {
                if(player.getMainHandItem().getMaxDamage()>0){
                    player.getMainHandItem().setDamageValue(0);
                }

            }
        }

    }}



