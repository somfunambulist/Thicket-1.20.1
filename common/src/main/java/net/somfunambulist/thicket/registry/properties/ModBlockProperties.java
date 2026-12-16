package net.somfunambulist.thicket.registry.properties;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;

public class ModBlockProperties {



    public static boolean never(BlockState state, BlockGetter getter, BlockPos pos) {
        return false;
    }
    public static boolean never(BlockState state, BlockGetter getter, BlockPos pos, EntityType<?> entity) {return false;}
    public static boolean always(BlockState state, BlockGetter getter, BlockPos pos) {return true;}
    public static boolean always(BlockState state, BlockGetter getter, BlockPos pos, EntityType<?> entity) {return true;}
}
