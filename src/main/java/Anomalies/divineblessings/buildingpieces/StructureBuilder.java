package Anomalies.divineblessings.buildingpieces;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class StructureBuilder {
    Level level;
    Player player;
    public  StructureBuilder(Level l, ServerPlayer p){
        level=l;
        player=p;

    }

    public void buildFloor(int area, int wide, Block block){
        Vec3 look=player.getLookAngle().normalize();
        Vec3 eyepos=player.getEyePosition();
        BlockPos origin=new BlockPos(0,0,0);
        BlockPos blockPos=new BlockPos(0,0,0);
        Vec3 center;

        for(int i=0;i<11;i++){
            center = eyepos.add(look.scale(i));
            origin = BlockPos.containing(center);
            if(!level.getBlockState(origin).isAir()){
                break;
            }
        }
        for(int x=0;x<wide;x++){
            for(int z=0;z<area/wide;z++){
                blockPos=origin.offset(x,0,z);
                level.setBlock(blockPos,block.defaultBlockState(),3);
            }
        }


    }
    public void buildWall(int area, int wide, Block block){
        Vec3 look=player.getLookAngle().normalize();
        Vec3 eyepos=player.getEyePosition();
        BlockPos origin=new BlockPos(0,0,0);
        BlockPos blockPos=new BlockPos(0,0,0);
        Vec3 center;

        for(int i=0;i<11;i++){
            center = eyepos.add(look.scale(i));
            origin = BlockPos.containing(center);
            if(!level.getBlockState(origin).isAir()){
                break;
            }
        }
        for(int x=0;x<wide;x++){
            for(int y=0;y<area/wide;y++){
                blockPos=origin.offset(x,y,0);
                level.setBlock(blockPos,block.defaultBlockState(),3);
            }
        }
    }
    public void buildCeiling(int wide, int height, Block block){
        Vec3 look=player.getLookAngle().normalize();
        Vec3 eyepos=player.getEyePosition();
        BlockPos origin=new BlockPos(0,0,0);
        BlockPos blockPos=new BlockPos(0,0,0);
        Vec3 center;

        for(int i=0;i<11;i++){
            center = eyepos.add(look.scale(i));
            origin = BlockPos.containing(center);
            if(!level.getBlockState(origin).isAir()){
                break;
            }
        }
        for(int x=0;x<wide;x++){
            for(int z=0;z<height;z++){
                blockPos=origin.offset(x,height,z);
                level.setBlock(blockPos,block.defaultBlockState(),3);
            }
        }
    }
}
