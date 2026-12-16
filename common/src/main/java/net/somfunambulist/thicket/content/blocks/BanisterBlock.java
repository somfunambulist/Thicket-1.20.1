package net.somfunambulist.thicket.content.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.StairsShape;
import net.somfunambulist.thicket.registry.properties.ModBlockProperties;

public class BanisterBlock extends Block {
    public static final EnumProperty<BanisterShape> SHAPE = EnumProperty.create("shape", BanisterShape.class);

    public BanisterBlock(Properties properties) {
        super(properties.noOcclusion().dynamicShape().isViewBlocking(ModBlockProperties::never));
        this.registerDefaultState(this.stateDefinition.any().setValue(SHAPE, BanisterShape.BASIC));
    }

    @Override
    protected boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos) {
        return true;
    }

    @Override
    protected float getShadeBrightness(BlockState state, BlockGetter level, BlockPos pos) {
        return 1.0F; //TODO remove when voxel shapes are added
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(SHAPE);
    }
}
