package Anomalies.divineblessings.quests;

import Anomalies.divineblessings.events.AbilitiesVariables;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stat;
import net.minecraft.stats.StatType;
import net.minecraft.stats.Stats;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import static Anomalies.divineblessings.events.AbilitiesVariables.*;

public class QuestsEvents {
    public QuestsEvents(IEventBus modBus) {
        NeoForge.EVENT_BUS.register(this);
    }
    @SubscribeEvent
    public void onLivingEntity(EntityTickEvent.Post e) {
        if(e.getEntity() instanceof ServerPlayer){
            ServerPlayer player = (ServerPlayer)e.getEntity();
            UUID uuid = player.getUUID();
            if(player.getData(Absolute).equals("RoyalHandler")){
                if(!player.getData(EVOLUTION_XP_GRANTED).contains("obsidian_"+player.getStats().getValue(Stats.BLOCK_MINED.get(Blocks.OBSIDIAN)))){
                    Set<String> grant= player.getData(EVOLUTION_XP_GRANTED);
                    grant.add("obsidian_"+player.getStats().getValue(Stats.BLOCK_MINED.get(Blocks.OBSIDIAN)));
                    player.setData(EVOLUTION_XP_GRANTED, grant);
                    Random random = new Random();
                    int n=random.nextInt(1,21);
                    player.setData(EVOLUTION_XP,player.getData(EVOLUTION_XP)+(player.getStats().getValue(Stats.BLOCK_MINED.get(Blocks.OBSIDIAN)))*n);
                    return;
                }

                if(!player.getData(EVOLUTION_XP_GRANTED).contains("ender_dragon_"+player.getStats().getValue(Stats.ENTITY_KILLED, EntityType.ENDER_DRAGON))){
                    Set<String> grant= player.getData(EVOLUTION_XP_GRANTED);
                    grant.add("ender_dragon_"+player.getStats().getValue(Stats.ENTITY_KILLED, EntityType.ENDER_DRAGON));
                    player.setData(EVOLUTION_XP_GRANTED, grant);
                    player.setData(EVOLUTION_XP,player.getData(EVOLUTION_XP)+(player.getStats().getValue(Stats.ENTITY_KILLED, EntityType.ENDER_DRAGON)*1000));
                    return;
                }
                if(!player.getData(EVOLUTION_XP_GRANTED).contains("traded_with_villager_"+player.getStats().getValue(Stats.CUSTOM.get(Stats.TRADED_WITH_VILLAGER)))){
                    Set<String> grant= player.getData(EVOLUTION_XP_GRANTED);
                    grant.add("traded_with_villager_"+(player.getStats().getValue(Stats.CUSTOM.get(Stats.TRADED_WITH_VILLAGER))));
                    player.setData(EVOLUTION_XP_GRANTED, grant);
                    player.setData(EVOLUTION_XP,player.getData(EVOLUTION_XP)+(player.getStats().getValue(Stats.CUSTOM.get(Stats.TRADED_WITH_VILLAGER))*10));

                }
                if(player.getData(EVOLUTION_XP).longValue()>=700000){
                    Set<String> grant= player.getData(EVOLUTION_XP_GRANTED);
                    grant.clear();
                    player.setData(EVOLUTION_XP_GRANTED, grant);
                    player.setData(EVOLUTION_XP,0.0F);
                    player.setData(Absolute,"");
                    player.setData(Transcendent,"Apothesis");

                }
            }
            if(player.getData(Absolute).equals("Genesis")){
                if(!player.getData(EVOLUTION_XP_GRANTED).contains("creatures_bred_"+player.getStats().getValue(Stats.CUSTOM.get(Stats.ANIMALS_BRED)))){
                    Set<String> grant= player.getData(EVOLUTION_XP_GRANTED);
                    grant.add("creatures_bred_"+player.getStats().getValue(Stats.CUSTOM.get(Stats.ANIMALS_BRED)));
                    player.setData(EVOLUTION_XP_GRANTED, grant);
                    Random random = new Random();
                    int n=random.nextInt(50,100);
                    player.setData(EVOLUTION_XP,player.getData(EVOLUTION_XP)+(player.getStats().getValue(Stats.CUSTOM.get(Stats.ANIMALS_BRED)))*n);
                    return;
                }

                if(player.getData(EVOLUTION_XP).longValue()>=500000){
                    Set<String> grant= player.getData(EVOLUTION_XP_GRANTED);
                    grant.clear();
                    player.setData(EVOLUTION_XP_GRANTED, grant);
                    player.setData(EVOLUTION_XP,0.0F);
                    player.setData(Absolute,"");
                    player.setData(Transcendent,"Poiesis");

                }
            }
            if(player.getData(Absolute).equals("Eldritch Warp")){
                if(!player.getData(EVOLUTION_XP_GRANTED).contains("cm_walked_"+player.getStats().getValue(Stats.CUSTOM.get(Stats.WALK_ONE_CM)))){
                    Set<String> grant= player.getData(EVOLUTION_XP_GRANTED);
                    grant.add("cm_walked_"+player.getStats().getValue(Stats.CUSTOM.get(Stats.WALK_ONE_CM)));
                    player.setData(EVOLUTION_XP_GRANTED, grant);
                    player.setData(EVOLUTION_XP,player.getStats().getValue(Stats.CUSTOM.get(Stats.WALK_ONE_CM))*0.01F);
                    return;
                }
                if(!player.getData(EVOLUTION_XP_GRANTED).contains("cm_flew_"+player.getStats().getValue(Stats.CUSTOM.get(Stats.FLY_ONE_CM)))){
                    Set<String> grant= player.getData(EVOLUTION_XP_GRANTED);
                    grant.add("cm_flew_"+player.getStats().getValue(Stats.CUSTOM.get(Stats.FLY_ONE_CM)));
                    player.setData(EVOLUTION_XP_GRANTED, grant);
                    player.setData(EVOLUTION_XP,player.getStats().getValue(Stats.CUSTOM.get(Stats.FLY_ONE_CM))*0.05F);
                    return;
                }

                if(player.getData(EVOLUTION_XP).longValue()>=800000){
                    Set<String> grant= player.getData(EVOLUTION_XP_GRANTED);
                    grant.clear();
                    player.setData(EVOLUTION_XP_GRANTED, grant);
                    player.setData(EVOLUTION_XP,0.0F);
                    player.setData(Absolute,"");
                    player.setData(Transcendent,"Chorasis");

                }
            }
            if(player.getData(Absolute).equals("Oblivion")){
                if(!player.getData(EVOLUTION_XP_GRANTED).contains("damage_taken_"+player.getStats().getValue(Stats.CUSTOM.get(Stats.DAMAGE_TAKEN)))){
                    Set<String> grant= player.getData(EVOLUTION_XP_GRANTED);
                    grant.add("damage_taken_"+player.getStats().getValue(Stats.CUSTOM.get(Stats.DAMAGE_TAKEN)));
                    player.setData(EVOLUTION_XP_GRANTED, grant);
                    player.setData(EVOLUTION_XP,player.getStats().getValue(Stats.CUSTOM.get(Stats.DAMAGE_TAKEN))*0.5F);
                    return;
                }

                if(player.getData(EVOLUTION_XP).longValue()>=1000000){
                    Set<String> grant= player.getData(EVOLUTION_XP_GRANTED);
                    grant.clear();
                    player.setData(EVOLUTION_XP_GRANTED, grant);
                    player.setData(EVOLUTION_XP,0.0F);
                    player.setData(Absolute,"");
                    player.setData(Transcendent,"WIP");

                }
            }

            if(player.getData(Absolute).isEmpty()){
                AABB aabb = player.getBoundingBox().inflate(300);
                List<Entity> entities=player.level().getEntities(player,aabb);
                long villagers=entities.stream().filter(entity1 -> entity1.getType() == EntityType.VILLAGER).count();
                if(villagers>=100){
                    player.setData(Absolute,"RoyalHandler");
                }

            }
            if(player.getData(Absolute).isEmpty()){
                AABB aabb = player.getBoundingBox().inflate(300);
                List<Entity> entities=player.level().getEntities(player,aabb);
                Set<EntityType<?>> excluded = Set.of(
                        EntityType.ENDER_DRAGON,
                        EntityType.WITHER,
                        EntityType.WARDEN,
                        EntityType.PLAYER
                );
                Set<EntityType<?>> nearbyTypes = entities.stream()
                        .map(Entity::getType)
                        .filter(type -> !excluded.contains(type))
                        .collect(Collectors.toSet());
                int types= BuiltInRegistries.ENTITY_TYPE.size()- excluded.size();
                if(nearbyTypes.size()==types){
                    player.setData(Absolute,"Genesis");
                }
            }


        }
    }
    @SubscribeEvent
    public void onPreLivingEntity(EntityTickEvent.Pre e) {

    }
}
