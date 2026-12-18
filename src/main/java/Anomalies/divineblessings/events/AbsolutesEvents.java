package Anomalies.divineblessings.events;

import Anomalies.divineblessings.Divineblessings;
import Anomalies.divineblessings.gui.AbilityMenu;
import Anomalies.divineblessings.gui.AbilityScreen;
import Anomalies.divineblessings.gui.Menus;
import Anomalies.divineblessings.items.EssenceOfTransportation;
import Anomalies.divineblessings.items.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.core.Registry;
import net.minecraft.core.Vec3i;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ChunkHolder;
import net.minecraft.server.level.ChunkMap;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.behavior.declarative.MemoryCondition;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Turtle;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.animal.horse.Llama;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.LevelData;
import net.minecraft.world.level.storage.WorldData;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.ItemStackedOnOtherEvent;
import net.neoforged.neoforge.event.ServerChatEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.item.ItemTossEvent;
import net.neoforged.neoforge.event.entity.living.*;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.items.ItemStackHandler;
import qouteall.imm_ptl.core.portal.Portal;
import qouteall.imm_ptl.core.portal.global_portals.GlobalPortalStorage;
import qouteall.imm_ptl.core.portal.global_portals.VerticalConnectingPortal;
import qouteall.imm_ptl.core.portal.global_portals.WorldWrappingPortal;
import java.util.*;
import static Anomalies.divineblessings.events.AbilitiesVariables.*;
import static net.minecraft.world.entity.ai.attributes.Attributes.*;


public class AbsolutesEvents {

    public AbsolutesEvents(IEventBus modBus) {
        NeoForge.EVENT_BUS.register(this);

    }
    @SubscribeEvent
    public void onPlayerRightClick(PlayerInteractEvent.RightClickItem e) {
        Level level=e.getLevel();
        if(level.isClientSide){
            return;
        }
        Player player=e.getEntity();
        if((player.getData(Absolute).equals("Eldritch Warp"))||player.getData(Transcendent).equals("Chorasis")){
            if(e.getItemStack().is(ModItems.ESSENCE_OF_TRANSPORTATION)){
                MakePortal(player,e,level);
            }
            if(player.getMainHandItem().is(ModItems.ESSENCE_OF_DIMENSION)){
                if (player instanceof ServerPlayer serverPlayer) {
                    ItemStackHandler abilityItems = buildAbilityItems(player);

                    serverPlayer.openMenu(new SimpleMenuProvider(
                            (containerId, inventory, p) -> new AbilityMenu(containerId, inventory, abilityItems),
                            Component.literal("Abilities")
                    ));
                }
            }
            if(player.getMainHandItem().is(ModItems.ESSENCE_OF_NULLZONE)&&player.isCrouching()){
                ServerLevel serverLevel =  (ServerLevel) player.level();
                ArrayList<Entity> entities=new ArrayList<>();
                serverLevel.getAllEntities().forEach(entities::add);
                for(Entity entity:entities){
                    if(entity instanceof Portal){
                        entity.discard();
                    }
                }

                WorldWrappingPortal.invokeRemoveWrappingZone(serverLevel,player.position(),text->{});




            }

        }



    }

    @SubscribeEvent
    public void onChatEvent(ServerChatEvent e) {
        ServerPlayer p = e.getPlayer();
        ServerLevel level=p.serverLevel();
        Registry<EntityType<?>> entityRegistry= level.registryAccess().registryOrThrow(Registries.ENTITY_TYPE);
        String msg=e.getMessage().getString().toLowerCase().trim();
        BlockPos pos = new BlockPos(p.blockPosition().above(1));
        if(msg.equals("genesis")){
            p.setData(Absolute,"Genesis");

        }
        if(msg.equals("royalhandler")){
            p.setData(Absolute,"RoyalHandler");

        }
        if(msg.equals("eldritch warp")){
            p.setData(Absolute,"Eldritch Warp");


        }
        if(msg.equals("tempus")){
            p.setData(Absolute,"Tempus"); //Absolute version of chronos

        }
        if(msg.equals("mesis")){
            p.setData(Absolute,"Tempus"); //Absolute version of Mimicry

        }
        if(msg.equals("erone")){
            p.setData(Absolute,"Erone"); //Absolute version of Pleasure

        }

        if(msg.equals("lethe")){
            p.setData(Absolute,"Lethe"); //Forgetfulness

        }
        if(msg.equals("arkihd")){
            p.setData(Absolute,"Arkihd"); //Rememberance

        }
        if(msg.equals("oblivion")){
            p.setData(Absolute,"Oblivion");
        }
        if(p.getData(Absolute).equals("Genesis")){
            for(var living:entityRegistry){
                if(living.create(level) instanceof LivingEntity){
                    System.out.println(1000000);
                    ResourceLocation id = entityRegistry.getKey(living);
                    if (id == null) continue;
                    String entityName = id.getPath();
                    if(entityName.contains(msg)||msg.contains(entityName)){
                        Entity entity=living.spawn(level,pos, MobSpawnType.TRIGGERED);
                        if(entity instanceof Horse){
                            Horse horse=(Horse)entity;
                            horse.setOwnerUUID(p.getUUID());
                            p.getInventory().add(new ItemStack(Items.SADDLE,1));

                        }

                    }



                }
            }
        }
    }
    @SubscribeEvent
    public void onMobTargetPlayer(LivingChangeTargetEvent e) {
        if(e.getNewAboutToBeSetTarget() instanceof Player||e.getOriginalAboutToBeSetTarget() instanceof Player){
            Player player=(Player) e.getNewAboutToBeSetTarget();
            if(player.getData(Absolute).equals("Genesis")){
                e.setCanceled(true);
            }
        }





    }


    @SubscribeEvent
    public void onDamage(LivingIncomingDamageEvent e)
    {
        if(e.getEntity() instanceof Player){
            Player player = (Player) e.getEntity();
            Entity attacker=e.getSource().getEntity();
            if(player.getData(Absolute).equals("Genesis")){
                if(attacker instanceof WitherBoss||attacker instanceof EnderDragon||attacker instanceof Warden||e.getSource().is(DamageTypes.SONIC_BOOM)){
                    e.setCanceled(true);
                }
                return;
            }
            if(player.getData(Absolute).equals("Tempus")){
                e.setAmount(e.getAmount()*0.15F);

            }
            if(player.getData(Absolute).equals("RoyalHandler")||player.getData(Transcendent).equals("Apothesis")){
                if(!player.getData(RoyalSubjectsHandler).isEmpty()){
                    player.removeAllEffects();
                    player.setAirSupply(100);
                    player.getFoodData().setFoodLevel(20);
                    e.setCanceled(true);
                    MinecraftServer mc= player.getServer();
                    List<UUID> subjects=new ArrayList<>(player.getData(RoyalSubjectsHandler));
                    for(UUID uuid:subjects){
                        for(ServerLevel serverLevel:mc.getAllLevels()) {
                            Entity entity = serverLevel.getEntity(uuid);
                            if(entity instanceof LivingEntity livingEntity){
                                livingEntity.hurt(e.getSource(),e.getAmount()/subjects.size());
                                break;
                            }
                        }
                    }




                }





            }
        }

    }
    @SubscribeEvent
    public void onItemStackedOnOther(ItemStackedOnOtherEvent e) {
        if(e.getCarriedItem().is(ModItems.ESSENCE_OF_TRANSPORTATION)){
            if(!(e.getSlot().container instanceof net.minecraft.world.entity.player.Inventory)){
                e.setCanceled(true);
            }
        }
        if(e.getCarriedItem().is(ModItems.ESSENCE_OF_NULLZONE)){
            if(!(e.getSlot().container instanceof net.minecraft.world.entity.player.Inventory)){
                e.setCanceled(true);
            }
        }
        if(e.getCarriedItem().is(ModItems.ESSENCE_OF_DIMENSION)){
            if(!(e.getSlot().container instanceof net.minecraft.world.entity.player.Inventory)){
                e.setCanceled(true);
            }
        }
        if(e.getCarriedItem().is(ModItems.ESSENCE_OF_LOOPING)){
            if(!(e.getSlot().container instanceof net.minecraft.world.entity.player.Inventory)){
                e.setCanceled(true);
            }
        }
    }
    @SubscribeEvent
    public void onLivingDrops(EntityJoinLevelEvent e) {
        if(e.getEntity() instanceof ItemEntity){
            ItemEntity item=(ItemEntity)e.getEntity();
            if(item.getItem().is(ModItems.ESSENCE_OF_TRANSPORTATION)||item.getItem().is(ModItems.ESSENCE_OF_NULLZONE)||item.getItem().is(ModItems.ESSENCE_OF_DIMENSION)||item.getItem().is(ModItems.ESSENCE_OF_LOOPING)){
                e.setCanceled(true);
            }




        }


    }
    @SubscribeEvent
    public void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent e) {
        Player player=e.getEntity();
        UUID uuid = player.getUUID();
        if(player.getData(Absolute).equals("Oblivion")){
            player.getAttribute(MAX_HEALTH).setBaseValue(20);
            player.getAttribute(ATTACK_DAMAGE).setBaseValue(1);
            player.getAttribute(ATTACK_SPEED).setBaseValue(1);
            player.getAttribute(ATTACK_KNOCKBACK).setBaseValue(1);
        }


    }
    @SubscribeEvent
    public void onAttackEntityEvent(AttackEntityEvent e){
        Player player=e.getEntity();
        if(player.getData(Absolute).equals("Oblivion")&&player.getMainHandItem().is(Items.WITHER_ROSE)){
            if(e.getTarget() instanceof LivingEntity){
                LivingEntity target=(LivingEntity)e.getTarget();
                target.addEffect(new MobEffectInstance(MobEffects.LEVITATION,20,80,false,false));
            }


        }
    }
    @SubscribeEvent
    public void onSubjectDeath(LivingDeathEvent e){
        UUID uuid=e.getEntity().getUUID();
        System.out.println("[DEBUG] onSubjectDeath fired for UUID: " + uuid + " type: " + e.getEntity().getType() + " in dimension: " + e.getEntity().level().dimension().location());
        MinecraftServer mc=e.getEntity().getServer();
        if(mc==null){
            System.out.println("[DEBUG] mc was null, returning");
            return;
        }
        for(ServerPlayer serverPlayer: mc.getPlayerList().getPlayers()){
            List<UUID> list= serverPlayer.getData(RoyalSubjectsHandler);
            System.out.println("[DEBUG] player " + serverPlayer.getName().getString() + " list before: " + list);
            if(list.contains(uuid)){
                list.remove(uuid);
                serverPlayer.setData(RoyalSubjectsHandler,list);
                System.out.println("[DEBUG] removed! list after: " + list);
            }
        }
    }
    @SubscribeEvent
    public void onLivingDeathEvent(LivingDeathEvent e){
        LivingEntity dead=e.getEntity();

        if(e.getSource().getEntity() instanceof Player){
            Player player=(Player)e.getSource().getEntity();
            if(player.getData(Absolute).equals("Oblivion")){
                if(!PlayerKills.containsKey(player.getUUID())){
                    PlayerKills.put(player.getUUID(),n);
                }
                else {
                    PlayerKills.put(player.getUUID(),n++);
                }
            }
        }
    }

    @SubscribeEvent
    public void onLivingEntity(EntityTickEvent.Post e) {
        if(e.getEntity() instanceof Mob){
            Mob mob=(Mob)e.getEntity();
            if(mob.getTarget() instanceof Player){
                Player player=(Player)mob.getTarget();
                if(player.getData(Absolute).equals("Genesis")){
                    mob.setTarget(null);
                }

            }

        }



        if ((e.getEntity() instanceof Player)) {
            Player player = (Player) e.getEntity();
            UUID uuid = player.getUUID();
            if(!player.getData(RoyalSubjectsHandler).isEmpty()){


                    if(player.tickCount % 2==0){
                        if(player.level().isClientSide()){
                            return;
                        }
                        for(int i=0;i<player.getData(RoyalSubjectsHandler).size();i++){
                            UUID entity_uuid=player.getData(RoyalSubjectsHandler).get(i);
                            MinecraftServer  mc= player.getServer();
                            for(ServerLevel serverLevel:mc.getAllLevels()) {
                                Entity entity = serverLevel.getEntity(entity_uuid);
                                if(entity instanceof LivingEntity livingEntity){
                                    if(livingEntity.isAlive()){
                                        ChunkPos chunkPos=new ChunkPos(livingEntity.blockPosition());
                                        serverLevel.setChunkForced(chunkPos.x , chunkPos.z , true);
                                        break;
                                    }
                                    else{
                                        ChunkPos chunkPos=new ChunkPos(livingEntity.blockPosition());
                                        serverLevel.setChunkForced(chunkPos.x , chunkPos.z , false);
                                        break;
                                    }
                                }

                            }


                        }

                    }


            }

                if(player.getData(Absolute).equals("Oblivion")){
                    if(PlayerKills.containsKey(player.getUUID())){
                        player.getAttribute(ATTACK_DAMAGE).setBaseValue(PlayerKills.get(player.getUUID())/8F);
                        player.getAttribute(ATTACK_SPEED).setBaseValue(PlayerKills.get(player.getUUID())/20F);
                        player.getAttribute(ATTACK_KNOCKBACK).setBaseValue(PlayerKills.get(player.getUUID())/20F);
                    }
                    player.sendSystemMessage(Component.literal(player.getAttribute(ATTACK_DAMAGE).getBaseValue()+" damage"));
                    player.sendSystemMessage(Component.literal(player.getAttribute(ATTACK_SPEED).getBaseValue()+" speed"));
                    player.sendSystemMessage(Component.literal(player.getAttribute(ATTACK_KNOCKBACK).getBaseValue()+" knockback"));
                    Level level= player.level();
                    AABB aabb= player.getBoundingBox().inflate(10);
                    if(player.getHealth()!=0&&player.getHealth()<player.getMaxHealth()&&player.tickCount%10==0){
                        player.heal(3);

                    }
                    for(int i=0; i<level.getNearbyEntities(LivingEntity.class, TargetingConditions.DEFAULT,player,aabb).size(); i++){
                        LivingEntity entity=level.getNearbyEntities(LivingEntity.class, TargetingConditions.DEFAULT,player,aabb).get(i);
                        if(entity!=player){
                            if(player.tickCount%10==0&&player.getHealth()!=0&&entity!=null){
                                if(entity instanceof Player){
                                    Player p=(Player)entity;
                                    if(player.getData(Absolute).equals("RoyalHandler")){
                                        return;
                                    }

                                }
                                entity.setHealth(entity.getHealth()-1);
                                player.getAttribute(MAX_HEALTH).setBaseValue(player.getMaxHealth()+1);
                                player.heal(2);
                                if(entity.getHealth()==0){
                                    if(!PlayerKills.containsKey(player.getUUID())){
                                        PlayerKills.put(player.getUUID(),n);
                                    }
                                    else {
                                        PlayerKills.put(player.getUUID(),n++);
                                    }
                                }

                            }

                        }

                    }

                }
                if(!player.onGround()&&player.isHolding(ModItems.ESSENCE_OF_TRANSPORTATION.asItem())){
                    player.setDeltaMovement(player.getViewVector(1.0F).multiply(player.getData(WARPSPEEDVALUE),player.getData(WARPSPEEDVALUE),player.getData(WARPSPEEDVALUE)));
                    player.resetFallDistance();

                }

                if(player.onGround()||player.isInWater()||player.isUnderWater()) {
                    player.setData(WARPSPEEDVALUE,1);
                }


            if (!(e.getEntity() instanceof ServerPlayer)) return;

            if(AbilitiesVariables.divineBlessingsGifted.containsKey(player.getUUID())&&!player.getData(Absolute).isEmpty()){
                divineBlessingsGifted.get(player.getUUID()).clear();
                player.getAttribute(STEP_HEIGHT).setBaseValue(0);
            }
            if((player.getData(Absolute).equals("Eldritch Warp")||player.getData(Transcendent).equals("Chorasis"))){
                if(!player.getInventory().contains(ModItems.ESSENCE_OF_TRANSPORTATION.toStack())){
                    player.getInventory().add(ModItems.ESSENCE_OF_TRANSPORTATION.toStack());
                    player.getInventory().add(ModItems.ESSENCE_OF_TRANSPORTATION.toStack());
                    player.getInventory().add(ModItems.ESSENCE_OF_TRANSPORTATION.toStack());
                    player.getInventory().add(ModItems.ESSENCE_OF_TRANSPORTATION.toStack());
                }
                if(!player.getInventory().contains(ModItems.ESSENCE_OF_DIMENSION.toStack())){
                    player.getInventory().add(ModItems.ESSENCE_OF_DIMENSION.toStack());
                }
                if(!player.getInventory().contains(ModItems.ESSENCE_OF_NULLZONE.toStack())){
                    player.getInventory().add(ModItems.ESSENCE_OF_NULLZONE.toStack());
                }
                if(!player.getInventory().contains(ModItems.ESSENCE_OF_LOOPING.toStack())){
                    player.getInventory().add(ModItems.ESSENCE_OF_LOOPING.toStack());
                }


            }

            boolean livingsubjects=!player.getData(RoyalSubjectsHandler).isEmpty();
            if(player.tickCount%120==0){
                if(livingsubjects) {
                    ArrayList<UUID> list = new ArrayList<>(player.getData(RoyalSubjectsHandler));
                    Iterator<UUID> it = list.iterator();
                    while (it.hasNext()) {
                        UUID entity_uuid = it.next();
                        ServerLevel level = (ServerLevel) player.level();
                        MinecraftServer mc = level.getServer();
                        Entity entity = null;
                        boolean found = false;
                        for (ServerLevel serverLevel : mc.getAllLevels()) {
                            entity = serverLevel.getEntity(entity_uuid);
                            if (entity != null) {
                                found = true;
                                LivingEntity livingentity = (LivingEntity) entity;
                                if (livingentity.isDeadOrDying() || livingentity.isRemoved()) {
                                    it.remove();
                                }
                                break;
                            }


                        }

                    }
                    player.setData(RoyalSubjectsHandler, list);
            }






            }
            if(livingsubjects&&(player.getData(Absolute).equals("RoyalHandler")||player.getData(Transcendent).equals("Apothesis"))){
                player.removeAllEffects();
                player.setAirSupply(100);
                player.getFoodData().setFoodLevel(20);
            }

        }



    }

    @SubscribeEvent
    public void onDropItem(ItemTossEvent e) {
        UUID uuid = e.getPlayer().getUUID();
        Player player=e.getPlayer();
        if(e.getEntity().getItem().is(ModItems.ESSENCE_OF_TRANSPORTATION)||e.getEntity().getItem().is(ModItems.ESSENCE_OF_NULLZONE)||e.getEntity().getItem().is(ModItems.ESSENCE_OF_DIMENSION)||e.getEntity().getItem().is(ModItems.ESSENCE_OF_LOOPING)){
            e.setCanceled(true);

        }
        if(player.getData(Absolute).equals("RoyalHandler")&&player.isCrouching()&&!player.getData(RoyalSubjectsHandler).isEmpty()){
            if(!player.level().isClientSide){
                Level level=player.level();

                double angle=0;
                for(double rx=0; rx<30; rx++){
                    for(double rz=0; rz<30; rz++){
                        angle=2*Math.PI*rx/30;

                        level.explode(player,player.getX()+player.getLookAngle().normalize().x*rx*Math.sin(angle),player.getEyePosition().y+1,player.getZ()+player.getLookAngle().normalize().z*rz,5.0F,Level.ExplosionInteraction.TNT);
                        int x=(int) (player.getX()+player.getLookAngle().normalize().x*rx*Math.sin(angle));
                        int z=(int) (player.getZ()+player.getLookAngle().normalize().z*rz);
                        int y=(int) (player.getLookAngle().y+1);
                        level.setBlock(new BlockPos(x,y,z), Blocks.AIR.defaultBlockState(),1);
                        level.destroyBlock(new BlockPos(x,y,z),true);



                    }





                }

            }

        }


    }
    @SubscribeEvent
    public void onPlayerPunch(PlayerInteractEvent.LeftClickEmpty e){
        Player player = e.getEntity();
        if(!player.onGround()&&player.isHolding(ModItems.ESSENCE_OF_TRANSPORTATION.asItem())){
            player.setData(WARPSPEEDVALUE,player.getData(WARPSPEEDVALUE)+1);


        }
        if((player.getData(Transcendent).equals("Chorasis"))&&player.isHolding(ModItems.ESSENCE_OF_NULLZONE.asItem())&&player.isCrouching()){
            if(player.getData(SPACITALOVERRIDE).equals(false)){
                player.setData(SPACITALOVERRIDE,true);
            }
            else {
                player.setData(SPACITALOVERRIDE,false);
            }


        }

    }

    @SubscribeEvent
    public void OnPlayerAttack(AttackEntityEvent e) {
        Player player = e.getEntity();
        if(e.getTarget() instanceof Player){
            Player human_subject = (Player) e.getTarget();
            if(player.getData(Absolute).equals("RoyalHandler")){
                if(human_subject.isHolding(Items.POPPY)&&player.isHolding(Items.POPPY)){
                    player.getData(RoyalSubjectsHandler).add(human_subject.getUUID());
                }
            }

        }
        else if(e.getTarget() instanceof Villager){
            if(player.getData(Absolute).equals("RoyalHandler")){
                Villager villager = (Villager) e.getTarget();
                if(player.isHolding(Items.POPPY)){
                    player.getData(RoyalSubjectsHandler).add(villager.getUUID());
                }
            }

        }
        if((player.getData(Absolute).equals("Eldritch Warp")||player.getData(Transcendent).equals("Chorasis"))){
            if(player.getMainHandItem().is(ModItems.ESSENCE_OF_LOOPING)){
                MakeGlobalPortal(player,true,e);
            }
            else if(player.getMainHandItem().is(ModItems.ESSENCE_OF_NULLZONE)){
                MakeGlobalPortal(player,false,e);
            }
        }

    }
    public void MakePortal(Player player,PlayerInteractEvent.RightClickItem e,Level level) {
        if (level.isClientSide) return;
        ServerLevel serverLevel = (ServerLevel) level;
        //Name: x,y,z:dim
        Registry<Level> dimensionRegistry= level.registryAccess().registryOrThrow(Registries.DIMENSION);
        String name=player.getMainHandItem().getHoverName().getString();
        String[] parts = name.split(":", 2);
        String coordPart = parts[0];
        String dim       = parts[1];
        String[] coordinates = coordPart.split(",");
        int x = Integer.parseInt(coordinates[0]);
        int y = Integer.parseInt(coordinates[1]);
        int z = Integer.parseInt(coordinates[2]);
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
        System.out.println(dim);
        Vec3 dest=new Vec3(x,y,z);
        String truedim = dim.trim().toLowerCase();
        Vec3 look = player.getLookAngle().normalize();
        Vec3 horizontal=new Vec3(0,0,0);
        if(player.isCrouching()){
            horizontal = new Vec3(look.z, 0, look.x).normalize();
        }
        else {
            horizontal = new Vec3(-look.z, 0, look.x).normalize();
        }

        Vec3 vertical= new Vec3(0, player.getLookAngle().y, 0);

        for(var key:dimensionRegistry.registryKeySet()){
            if(key.location().getPath().contains(truedim)||truedim.contains(key.location().getPath())){
                Portal portal= Portal.ENTITY_TYPE.create(serverLevel);
                Vec3 origin=new Vec3(player.getX(),player.getY(),player.getZ());
                portal.setOriginPos(origin.add(look.scale(3)));
                portal.setDestinationDimension(key);
                portal.setDestination(dest);
                portal.setOrientationAndSize(
                        horizontal,
                        vertical,
                        10,
                        10
                );
                portal.setTeleportChangesScale(false);
                level.addFreshEntity(portal);
                portal.reloadAndSyncToClientNextTick();




            }
        }


    }
    public void MakeGlobalPortal(Player player,boolean inward,AttackEntityEvent e) {
        Level level=player.level();
        if(!(level instanceof  ServerLevel)){
            return;
        }
        ServerLevel serverLevel =(ServerLevel) level;
        if(inward){
            Vec3 origin=new Vec3(e.getEntity().getX(),e.getEntity().getY(),e.getEntity().getZ()+15);
            e.getTarget().teleportTo(e.getTarget().getX(),e.getTarget().getY(),e.getTarget().getZ()+15);
            int x1=(int) e.getTarget().position().x;
            int z1=(int) e.getTarget().position().z;
            int x2=(int) e.getTarget().position().x+5;
            int z2=(int) e.getTarget().position().z+5;
            WorldWrappingPortal.invokeAddWrappingZone(serverLevel,x1,z1,x2,z2,inward,text->{});
            Portal portal= Portal.ENTITY_TYPE.create(player.level());
            portal.setPos(origin.x,origin.y+5,origin.z);
            portal.setDestinationDimension(player.level().dimension());
            portal.setDestination(origin.add(0,-4,0));
            portal.setOrientationAndSize(
                    new Vec3(1, 0, 0),
                    new Vec3(0, 0, 1),
                    30,
                    30
            );
            portal.setTeleportChangesScale(false);
            GlobalPortalStorage.get(serverLevel).addPortal(portal);
            GlobalPortalStorage.get(serverLevel).setDirty();
            portal= Portal.ENTITY_TYPE.create(player.level());
            origin=new Vec3(e.getEntity().getX(),e.getEntity().getY(),e.getEntity().getZ());
            portal.setPos(origin.x,origin.y-5,origin.z);
            portal.setDestinationDimension(player.level().dimension());
            portal.setDestination(origin.add(0,4,0));
            portal.setOrientationAndSize(
                    new Vec3(1, 0, 0),
                    new Vec3(0, 0, 1),
                    30,
                    30
            );
            portal.setTeleportChangesScale(false);
            GlobalPortalStorage.get(serverLevel).addPortal(portal);
            GlobalPortalStorage.get(serverLevel).setDirty();
            if(e.getTarget() instanceof Player){
                ServerPlayer target=(ServerPlayer) e.getTarget();
                target.setRespawnPosition(target.level().dimension(),new BlockPos(target.getBlockX(),target.getBlockY(),target.getBlockZ()),0,true,false);
            }
        }
        else {
            int x1=(int) player.position().x;
            int z1=(int) player.position().z;
            int x2=(int) player.position().x+10;
            int z2=(int) player.position().z+10;
            WorldWrappingPortal.invokeAddWrappingZone(serverLevel,x1,z1,x2,z2,inward,text->{});
            ServerPlayer serverplayer=(ServerPlayer) player;
            serverplayer.setRespawnPosition(serverplayer.level().dimension(),new BlockPos(serverplayer.getBlockX(),serverplayer.getBlockY(),serverplayer.getBlockZ()),0,true,false);

        }

    }}


