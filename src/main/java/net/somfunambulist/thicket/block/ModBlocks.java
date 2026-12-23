package net.somfunambulist.thicket.block;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.somfunambulist.thicket.Thicket;
import net.somfunambulist.thicket.block.custom.*;
import net.somfunambulist.thicket.item.ModItems;
import net.somfunambulist.thicket.util.ModWoodTypes;
import net.somfunambulist.thicket.worldgen.ModFeatures;
import net.somfunambulist.thicket.worldgen.tree.*;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, Thicket.MOD_ID);

    //ADD BLOCKS HERE===================================================================================================

    public static final RegistryObject<Block> OAK_CARVING = registerBlock("oak_carving",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_WOOD)));
    public static final RegistryObject<Block> OAK_SKIRTING = registerBlock("oak_skirting",
            () -> new ModPlanksBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)));
    public static final RegistryObject<Block> BIRCH_CARVING = registerBlock("birch_carving",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_BIRCH_WOOD)));
    public static final RegistryObject<Block> BIRCH_SKIRTING = registerBlock("birch_skirting",
            () -> new ModPlanksBlock(BlockBehaviour.Properties.copy(Blocks.BIRCH_PLANKS)));
    public static final RegistryObject<Block> SPRUCE_CARVING = registerBlock("spruce_carving",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_SPRUCE_WOOD)));
    public static final RegistryObject<Block> SPRUCE_SKIRTING = registerBlock("spruce_skirting",
            () -> new ModPlanksBlock(BlockBehaviour.Properties.copy(Blocks.SPRUCE_PLANKS)));
    public static final RegistryObject<Block> JUNGLE_CARVING = registerBlock("jungle_carving",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_JUNGLE_WOOD)));
    public static final RegistryObject<Block> JUNGLE_SKIRTING = registerBlock("jungle_skirting",
            () -> new ModPlanksBlock(BlockBehaviour.Properties.copy(Blocks.JUNGLE_PLANKS)));
    public static final RegistryObject<Block> ACACIA_CARVING = registerBlock("acacia_carving",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_ACACIA_WOOD)));
    public static final RegistryObject<Block> ACACIA_SKIRTING = registerBlock("acacia_skirting",
            () -> new ModPlanksBlock(BlockBehaviour.Properties.copy(Blocks.ACACIA_PLANKS)));
    public static final RegistryObject<Block> DARK_OAK_CARVING = registerBlock("dark_oak_carving",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_DARK_OAK_WOOD)));
    public static final RegistryObject<Block> DARK_OAK_SKIRTING = registerBlock("dark_oak_skirting",
            () -> new ModPlanksBlock(BlockBehaviour.Properties.copy(Blocks.DARK_OAK_PLANKS)));
    public static final RegistryObject<Block> MANGROVE_CARVING = registerBlock("mangrove_carving",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_MANGROVE_WOOD)));
    public static final RegistryObject<Block> MANGROVE_SKIRTING = registerBlock("mangrove_skirting",
            () -> new ModPlanksBlock(BlockBehaviour.Properties.copy(Blocks.MANGROVE_PLANKS)));
    public static final RegistryObject<Block> CHERRY_CARVING = registerBlock("cherry_carving",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_CHERRY_WOOD)));
    public static final RegistryObject<Block> CHERRY_SKIRTING = registerBlock("cherry_skirting",
            () -> new ModPlanksBlock(BlockBehaviour.Properties.copy(Blocks.CHERRY_PLANKS)));
    public static final RegistryObject<Block> CRIMSON_CARVING = registerBlock("crimson_carving",
            () -> new ModRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_CRIMSON_HYPHAE)));
    public static final RegistryObject<Block> CRIMSON_SKIRTING = registerBlock("crimson_skirting",
            () -> new ModPlanksBlock(BlockBehaviour.Properties.copy(Blocks.CRIMSON_PLANKS)));
    public static final RegistryObject<Block> WARPED_CARVING = registerBlock("warped_carving",
            () -> new ModRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_WARPED_HYPHAE)));
    public static final RegistryObject<Block> WARPED_SKIRTING = registerBlock("warped_skirting",
            () -> new ModPlanksBlock(BlockBehaviour.Properties.copy(Blocks.WARPED_PLANKS)));
    //hazel=============================================================================================================
    public static final RegistryObject<Block> HAZEL_SAPLING = registerBlock("hazel_sapling",
            () -> new SaplingBlock(new HazelTreeGrower(),BlockBehaviour.Properties.copy(Blocks.OAK_SAPLING)));
    public static final RegistryObject<Block> POTTED_HAZEL_SAPLING = BLOCKS.register("potted_hazel_sapling",
            () -> new FlowerPotBlock((() -> (FlowerPotBlock) Blocks.FLOWER_POT), HAZEL_SAPLING, BlockBehaviour.Properties.copy(Blocks.POTTED_ACACIA_SAPLING)));
    public static final RegistryObject<ModLeavesBlock> HAZEL_LEAVES = registerBlock("hazel_leaves",
            () -> new ModLeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));
    public static final RegistryObject<Block> HAZEL_LOG = registerBlock("hazel_log",
            () -> new HazelLogBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG)));
    public static final RegistryObject<Block> HAZEL_WOOD = registerBlock("hazel_wood",
            () -> new HazelLogBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WOOD)));
    public static final RegistryObject<Block> STRIPPED_HAZEL_LOG = registerBlock("stripped_hazel_log",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_LOG)));
    public static final RegistryObject<Block> STRIPPED_HAZEL_WOOD = registerBlock("stripped_hazel_wood",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_WOOD)));
    public static final RegistryObject<ModPlanksBlock> HAZEL_PLANKS = registerBlock("hazel_planks",
            () -> new ModPlanksBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)));
    public static final RegistryObject<Block> HAZEL_CARVING = registerBlock("hazel_carving",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_WOOD)));
    public static final RegistryObject<Block> HAZEL_SKIRTING = registerBlock("hazel_skirting",
            () -> new ModPlanksBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)));
    public static final RegistryObject<Block> HAZEL_STAIRS = registerBlock("hazel_stairs",
            () -> new StairBlock(() -> ModBlocks.HAZEL_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.OAK_STAIRS)));
    public static final RegistryObject<Block> HAZEL_SLAB = registerBlock("hazel_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.OAK_SLAB)));
    public static final RegistryObject<Block> HAZEL_PRESSURE_PLATE = registerBlock("hazel_pressure_plate",
            () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING,
                    BlockBehaviour.Properties.copy(Blocks.OAK_PRESSURE_PLATE), BlockSetType.OAK));
    public static final RegistryObject<Block> HAZEL_BUTTON = registerBlock("hazel_button",
            () -> new ButtonBlock(BlockBehaviour.Properties.copy(Blocks.OAK_BUTTON), BlockSetType.OAK,30,true));
    public static final RegistryObject<Block> HAZEL_FENCE = registerBlock("hazel_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.copy(Blocks.OAK_FENCE)));
    public static final RegistryObject<Block> HAZEL_FENCE_GATE = registerBlock("hazel_fence_gate",
            () -> new FenceGateBlock(BlockBehaviour.Properties.copy(Blocks.OAK_FENCE_GATE), SoundEvents.FENCE_GATE_OPEN, SoundEvents.FENCE_GATE_CLOSE));
    public static final RegistryObject<Block> HAZEL_DOOR = registerBlock("hazel_door",
            () -> new DoorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_DOOR), BlockSetType.OAK));
    public static final RegistryObject<Block> HAZEL_TRAPDOOR = registerBlock("hazel_trapdoor",
            () -> new TrapDoorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_TRAPDOOR), BlockSetType.OAK));
    public static final RegistryObject<Block> HAZEL_SIGN = BLOCKS.register("hazel_sign",
            () -> new ModStandingSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_SIGN), ModWoodTypes.HAZEL));
    public static final RegistryObject<Block> HAZEL_WALL_SIGN = BLOCKS.register("hazel_wall_sign",
            () -> new ModWallSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WALL_SIGN), ModWoodTypes.HAZEL));
    public static final RegistryObject<Block> HAZEL_HANGING_SIGN = BLOCKS.register("hazel_hanging_sign",
            () -> new ModHangingSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_HANGING_SIGN), ModWoodTypes.HAZEL));
    public static final RegistryObject<Block> HAZEL_WALL_HANGING_SIGN = BLOCKS.register("hazel_wall_hanging_sign",
            () -> new ModWallHangingSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WALL_HANGING_SIGN), ModWoodTypes.HAZEL));
    public static final RegistryObject<Block> HAZELNUT_BUNDLE = registerBlock("hazelnut_bundle",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL)));
    //myrrh=============================================================================================================
    public static final RegistryObject<Block> MYRRH_SAPLING = registerBlock("myrrh_sapling",
            () -> new SpikySaplingBlock(new MyrrhTreeGrower(),BlockBehaviour.Properties.copy(Blocks.OAK_SAPLING)));
    public static final RegistryObject<Block> POTTED_MYRRH_SAPLING = BLOCKS.register("potted_myrrh_sapling",
            () -> new FlowerPotBlock((() -> (FlowerPotBlock) Blocks.FLOWER_POT), MYRRH_SAPLING, BlockBehaviour.Properties.copy(Blocks.POTTED_ACACIA_SAPLING)));
    public static final RegistryObject<ModLeavesBlock> MYRRH_LEAVES = registerBlock("myrrh_leaves",
            () -> new SpikyLeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));
    public static final RegistryObject<Block> MYRRH_LOG = registerBlock("myrrh_log",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG)));
    public static final RegistryObject<Block> GREEN_MYRRH_LOG = registerBlock("green_myrrh_log",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG)));
    public static final RegistryObject<Block> MYRRH_WOOD = registerBlock("myrrh_wood",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WOOD)));
    public static final RegistryObject<Block> GREEN_MYRRH_WOOD = registerBlock("green_myrrh_wood",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WOOD)));
    public static final RegistryObject<Block> STRIPPED_MYRRH_LOG = registerBlock("stripped_myrrh_log",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_LOG)));
    public static final RegistryObject<Block> STRIPPED_GREEN_MYRRH_LOG = registerBlock("stripped_green_myrrh_log",
            () -> new ResinousBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_LOG)));
    public static final RegistryObject<Block> STRIPPED_MYRRH_WOOD = registerBlock("stripped_myrrh_wood",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_WOOD)));
    public static final RegistryObject<Block> STRIPPED_GREEN_MYRRH_WOOD = registerBlock("stripped_green_myrrh_wood",
            () -> new ResinousBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_WOOD)));
    public static final RegistryObject<ModPlanksBlock> MYRRH_PLANKS = registerBlock("myrrh_planks",
            () -> new ModPlanksBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)));
    public static final RegistryObject<Block> MYRRH_CARVING = registerBlock("myrrh_carving",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_WOOD)));
    public static final RegistryObject<Block> GREEN_MYRRH_CARVING = registerBlock("green_myrrh_carving",
            () -> new ResinousBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_WOOD)));
    public static final RegistryObject<Block> MYRRH_SKIRTING = registerBlock("myrrh_skirting",
            () -> new ModPlanksBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)));
    public static final RegistryObject<Block> MYRRH_STAIRS = registerBlock("myrrh_stairs",
            () -> new StairBlock(() -> ModBlocks.MYRRH_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.OAK_STAIRS)));
    public static final RegistryObject<Block> MYRRH_SLAB = registerBlock("myrrh_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.OAK_SLAB)));
    public static final RegistryObject<Block> MYRRH_PRESSURE_PLATE = registerBlock("myrrh_pressure_plate",
            () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING,
                    BlockBehaviour.Properties.copy(Blocks.OAK_PRESSURE_PLATE), BlockSetType.OAK));
    public static final RegistryObject<Block> MYRRH_BUTTON = registerBlock("myrrh_button",
            () -> new ButtonBlock(BlockBehaviour.Properties.copy(Blocks.OAK_BUTTON), BlockSetType.OAK,30,true));
    public static final RegistryObject<Block> MYRRH_FENCE = registerBlock("myrrh_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.copy(Blocks.OAK_FENCE)));
    public static final RegistryObject<Block> MYRRH_FENCE_GATE = registerBlock("myrrh_fence_gate",
            () -> new FenceGateBlock(BlockBehaviour.Properties.copy(Blocks.OAK_FENCE_GATE), SoundEvents.FENCE_GATE_OPEN, SoundEvents.FENCE_GATE_CLOSE));
    public static final RegistryObject<Block> MYRRH_DOOR = registerBlock("myrrh_door",
            () -> new DoorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_DOOR), BlockSetType.OAK));
    public static final RegistryObject<Block> MYRRH_TRAPDOOR = registerBlock("myrrh_trapdoor",
            () -> new TrapDoorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_TRAPDOOR), BlockSetType.OAK));
    public static final RegistryObject<Block> MYRRH_SIGN = BLOCKS.register("myrrh_sign",
            () -> new ModStandingSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_SIGN), ModWoodTypes.MYRRH));
    public static final RegistryObject<Block> MYRRH_WALL_SIGN = BLOCKS.register("myrrh_wall_sign",
            () -> new ModWallSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WALL_SIGN), ModWoodTypes.MYRRH));
    public static final RegistryObject<Block> MYRRH_HANGING_SIGN = BLOCKS.register("myrrh_hanging_sign",
            () -> new ModHangingSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_HANGING_SIGN), ModWoodTypes.MYRRH));
    public static final RegistryObject<Block> MYRRH_WALL_HANGING_SIGN = BLOCKS.register("myrrh_wall_hanging_sign",
            () -> new ModWallHangingSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WALL_HANGING_SIGN), ModWoodTypes.MYRRH));
    public static final RegistryObject<Block> MYRRH_RESIN = BLOCKS.register("myrrh_resin",
            () -> new AmethystClusterBlock(7,3,BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN).noCollission().strength(0.2f).sound(SoundType.WOOD).lightLevel(GlowLichenBlock.emission(0))));
    public static final RegistryObject<Block> MYRRH_BLOCK = registerBlock("myrrh_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BRICKS)));
    public static final RegistryObject<Block> MYRRH_BRICKS = registerBlock("myrrh_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BRICKS)));
    public static final RegistryObject<Block> MYRRH_BRICK_STAIRS = registerBlock("myrrh_brick_stairs",
            () -> new StairBlock(() -> ModBlocks.MYRRH_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.BRICK_STAIRS)));
    public static final RegistryObject<Block> MYRRH_BRICK_SLAB = registerBlock("myrrh_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.BRICK_SLAB)));
    public static final RegistryObject<Block> MYRRH_BRICK_WALL = registerBlock("myrrh_brick_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.BRICK_WALL)));
    public static final RegistryObject<Block> CHISELED_MYRRH_BRICKS = registerBlock("chiseled_myrrh_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BRICKS)));
    public static final RegistryObject<Block> MYRRH_BUNDLE = registerBlock("myrrh_bundle",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL)));
    //boswellia=========================================================================================================
    public static final RegistryObject<Block> BOSWELLIA_SAPLING = registerBlock("boswellia_sapling",
            () -> new SaplingBlock(new BoswelliaTreeGrower(),BlockBehaviour.Properties.copy(Blocks.OAK_SAPLING)));
    public static final RegistryObject<Block> POTTED_BOSWELLIA_SAPLING = BLOCKS.register("potted_boswellia_sapling",
            () -> new FlowerPotBlock((() -> (FlowerPotBlock) Blocks.FLOWER_POT), BOSWELLIA_SAPLING, BlockBehaviour.Properties.copy(Blocks.POTTED_ACACIA_SAPLING)));
    public static final RegistryObject<ModLeavesBlock> BOSWELLIA_LEAVES = registerBlock("boswellia_leaves",
            () -> new ModLeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));
    public static final RegistryObject<Block> BOSWELLIA_LOG = registerBlock("boswellia_log",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG)));
    public static final RegistryObject<Block> RED_BOSWELLIA_LOG = registerBlock("red_boswellia_log",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG)));
    public static final RegistryObject<Block> BOSWELLIA_WOOD = registerBlock("boswellia_wood",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WOOD)));
    public static final RegistryObject<Block> RED_BOSWELLIA_WOOD = registerBlock("red_boswellia_wood",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WOOD)));
    public static final RegistryObject<Block> STRIPPED_BOSWELLIA_LOG = registerBlock("stripped_boswellia_log",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_LOG)));
    public static final RegistryObject<Block> STRIPPED_RED_BOSWELLIA_LOG = registerBlock("stripped_red_boswellia_log",
            () -> new ResinousBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_LOG)));
    public static final RegistryObject<Block> STRIPPED_BOSWELLIA_WOOD = registerBlock("stripped_boswellia_wood",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_WOOD)));
    public static final RegistryObject<Block> STRIPPED_RED_BOSWELLIA_WOOD = registerBlock("stripped_red_boswellia_wood",
            () -> new ResinousBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_WOOD)));
    public static final RegistryObject<ModPlanksBlock> BOSWELLIA_PLANKS = registerBlock("boswellia_planks",
            () -> new ModPlanksBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)));
    public static final RegistryObject<Block> BOSWELLIA_CARVING = registerBlock("boswellia_carving",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_WOOD)));
    public static final RegistryObject<Block> RED_BOSWELLIA_CARVING = registerBlock("red_boswellia_carving",
            () -> new ResinousBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_WOOD)));
    public static final RegistryObject<Block> BOSWELLIA_SKIRTING = registerBlock("boswellia_skirting",
            () -> new ModPlanksBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)));
    public static final RegistryObject<Block> BOSWELLIA_STAIRS = registerBlock("boswellia_stairs",
            () -> new StairBlock(() -> ModBlocks.BOSWELLIA_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.OAK_STAIRS)));
    public static final RegistryObject<Block> BOSWELLIA_SLAB = registerBlock("boswellia_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.OAK_SLAB)));
    public static final RegistryObject<Block> BOSWELLIA_PRESSURE_PLATE = registerBlock("boswellia_pressure_plate",
            () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING,
                    BlockBehaviour.Properties.copy(Blocks.OAK_PRESSURE_PLATE), BlockSetType.OAK));
    public static final RegistryObject<Block> BOSWELLIA_BUTTON = registerBlock("boswellia_button",
            () -> new ButtonBlock(BlockBehaviour.Properties.copy(Blocks.OAK_BUTTON), BlockSetType.OAK,30,true));
    public static final RegistryObject<Block> BOSWELLIA_FENCE = registerBlock("boswellia_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.copy(Blocks.OAK_FENCE)));
    public static final RegistryObject<Block> BOSWELLIA_FENCE_GATE = registerBlock("boswellia_fence_gate",
            () -> new FenceGateBlock(BlockBehaviour.Properties.copy(Blocks.OAK_FENCE_GATE), SoundEvents.FENCE_GATE_OPEN, SoundEvents.FENCE_GATE_CLOSE));
    public static final RegistryObject<Block> BOSWELLIA_DOOR = registerBlock("boswellia_door",
            () -> new DoorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_DOOR), BlockSetType.OAK));
    public static final RegistryObject<Block> BOSWELLIA_TRAPDOOR = registerBlock("boswellia_trapdoor",
            () -> new TrapDoorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_TRAPDOOR), BlockSetType.OAK));
    public static final RegistryObject<Block> BOSWELLIA_SIGN = BLOCKS.register("boswellia_sign",
            () -> new ModStandingSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_SIGN), ModWoodTypes.BOSWELLIA));
    public static final RegistryObject<Block> BOSWELLIA_WALL_SIGN = BLOCKS.register("boswellia_wall_sign",
            () -> new ModWallSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WALL_SIGN), ModWoodTypes.BOSWELLIA));
    public static final RegistryObject<Block> BOSWELLIA_HANGING_SIGN = BLOCKS.register("boswellia_hanging_sign",
            () -> new ModHangingSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_HANGING_SIGN), ModWoodTypes.BOSWELLIA));
    public static final RegistryObject<Block> BOSWELLIA_WALL_HANGING_SIGN = BLOCKS.register("boswellia_wall_hanging_sign",
            () -> new ModWallHangingSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WALL_HANGING_SIGN), ModWoodTypes.BOSWELLIA));
    public static final RegistryObject<Block> FRANKINCENSE_RESIN = BLOCKS.register("frankincense_resin",
            () -> new AmethystClusterBlock(7,3,BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).noCollission().strength(0.2f).sound(SoundType.WOOD).lightLevel(GlowLichenBlock.emission(0))));
    public static final RegistryObject<Block> FRANKINCENSE_BLOCK = registerBlock("frankincense_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BRICKS)));
    public static final RegistryObject<Block> FRANKINCENSE_BRICKS = registerBlock("frankincense_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BRICKS)));
    public static final RegistryObject<Block> FRANKINCENSE_BRICK_STAIRS = registerBlock("frankincense_brick_stairs",
            () -> new StairBlock(() -> ModBlocks.FRANKINCENSE_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.BRICK_STAIRS)));
    public static final RegistryObject<Block> FRANKINCENSE_BRICK_SLAB = registerBlock("frankincense_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.BRICK_SLAB)));
    public static final RegistryObject<Block> FRANKINCENSE_BRICK_WALL = registerBlock("frankincense_brick_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.BRICK_WALL)));
    public static final RegistryObject<Block> CHISELED_FRANKINCENSE_BRICKS = registerBlock("chiseled_frankincense_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BRICKS)));
    public static final RegistryObject<Block> FRANKINCENSE_BUNDLE = registerBlock("frankincense_bundle",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL)));
    //sassafras=========================================================================================================
    public static final RegistryObject<Block> SASSAFRAS_SAPLING = registerBlock("sassafras_sapling",
            () -> new SaplingBlock(new SassafrasTreeGrower(),BlockBehaviour.Properties.copy(Blocks.OAK_SAPLING)));
    public static final RegistryObject<Block> POTTED_SASSAFRAS_SAPLING = BLOCKS.register("potted_sassafras_sapling",
            () -> new FlowerPotBlock((() -> (FlowerPotBlock) Blocks.FLOWER_POT), BOSWELLIA_SAPLING, BlockBehaviour.Properties.copy(Blocks.POTTED_ACACIA_SAPLING)));
    public static final RegistryObject<ModLeavesBlock> SASSAFRAS_LEAVES = registerBlock("sassafras_leaves",
            () -> new ModLeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));
    public static final RegistryObject<Block> SASSAFRAS_LOG = registerBlock("sassafras_log",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG)));
    public static final RegistryObject<Block> SASSAFRAS_WOOD = registerBlock("sassafras_wood",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WOOD)));
    public static final RegistryObject<Block> STRIPPED_SASSAFRAS_LOG = registerBlock("stripped_sassafras_log",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_LOG)));
    public static final RegistryObject<Block> STRIPPED_SASSAFRAS_WOOD = registerBlock("stripped_sassafras_wood",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_WOOD)));
    public static final RegistryObject<ModPlanksBlock> SASSAFRAS_PLANKS = registerBlock("sassafras_planks",
            () -> new ModPlanksBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)));
    public static final RegistryObject<Block> SASSAFRAS_CARVING = registerBlock("sassafras_carving",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_WOOD)));
    public static final RegistryObject<Block> SASSAFRAS_SKIRTING = registerBlock("sassafras_skirting",
            () -> new ModPlanksBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)));
    public static final RegistryObject<Block> SASSAFRAS_STAIRS = registerBlock("sassafras_stairs",
            () -> new StairBlock(() -> ModBlocks.SASSAFRAS_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.OAK_STAIRS)));
    public static final RegistryObject<Block> SASSAFRAS_SLAB = registerBlock("sassafras_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.OAK_SLAB)));
    public static final RegistryObject<Block> SASSAFRAS_PRESSURE_PLATE = registerBlock("sassafras_pressure_plate",
            () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING,
                    BlockBehaviour.Properties.copy(Blocks.OAK_PRESSURE_PLATE), BlockSetType.OAK));
    public static final RegistryObject<Block> SASSAFRAS_BUTTON = registerBlock("sassafras_button",
            () -> new ButtonBlock(BlockBehaviour.Properties.copy(Blocks.OAK_BUTTON), BlockSetType.OAK,30,true));
    public static final RegistryObject<Block> SASSAFRAS_FENCE = registerBlock("sassafras_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.copy(Blocks.OAK_FENCE)));
    public static final RegistryObject<Block> SASSAFRAS_FENCE_GATE = registerBlock("sassafras_fence_gate",
            () -> new FenceGateBlock(BlockBehaviour.Properties.copy(Blocks.OAK_FENCE_GATE), SoundEvents.FENCE_GATE_OPEN, SoundEvents.FENCE_GATE_CLOSE));
    public static final RegistryObject<Block> SASSAFRAS_DOOR = registerBlock("sassafras_door",
            () -> new DoorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_DOOR), BlockSetType.OAK));
    public static final RegistryObject<Block> SASSAFRAS_TRAPDOOR = registerBlock("sassafras_trapdoor",
            () -> new TrapDoorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_TRAPDOOR), BlockSetType.OAK));
    public static final RegistryObject<Block> SASSAFRAS_SIGN = BLOCKS.register("sassafras_sign",
            () -> new ModStandingSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_SIGN), ModWoodTypes.SASSAFRAS));
    public static final RegistryObject<Block> SASSAFRAS_WALL_SIGN = BLOCKS.register("sassafras_wall_sign",
            () -> new ModWallSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WALL_SIGN), ModWoodTypes.SASSAFRAS));
    public static final RegistryObject<Block> SASSAFRAS_HANGING_SIGN = BLOCKS.register("sassafras_hanging_sign",
            () -> new ModHangingSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_HANGING_SIGN), ModWoodTypes.SASSAFRAS));
    public static final RegistryObject<Block> SASSAFRAS_WALL_HANGING_SIGN = BLOCKS.register("sassafras_wall_hanging_sign",
            () -> new ModWallHangingSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WALL_HANGING_SIGN), ModWoodTypes.SASSAFRAS));
    //pear==============================================================================================================
    public static final RegistryObject<Block> PEAR_SAPLING = registerBlock("pear_sapling",
            () -> new SaplingBlock(new PearTreeGrower(), BlockBehaviour.Properties.copy(Blocks.OAK_SAPLING)));
    public static final RegistryObject<Block> POTTED_PEAR_SAPLING = BLOCKS.register("potted_pear_sapling",
            () -> new FlowerPotBlock((() -> (FlowerPotBlock) Blocks.FLOWER_POT), BOSWELLIA_SAPLING, BlockBehaviour.Properties.copy(Blocks.POTTED_ACACIA_SAPLING)));
    public static final RegistryObject<ModLeavesBlock> PEAR_LEAVES = registerBlock("pear_leaves",
            () -> new ModLeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));
    public static final RegistryObject<Block> PEAR_LOG = registerBlock("pear_log",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG)));
    public static final RegistryObject<Block> PEAR_WOOD = registerBlock("pear_wood",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WOOD)));
    public static final RegistryObject<Block> STRIPPED_PEAR_LOG = registerBlock("stripped_pear_log",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_LOG)));
    public static final RegistryObject<Block> STRIPPED_PEAR_WOOD = registerBlock("stripped_pear_wood",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_WOOD)));
    public static final RegistryObject<ModPlanksBlock> PEAR_PLANKS = registerBlock("pear_planks",
            () -> new ModPlanksBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)));
    public static final RegistryObject<Block> PEAR_CARVING = registerBlock("pear_carving",
            () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_WOOD)));
    public static final RegistryObject<Block> PEAR_SKIRTING = registerBlock("pear_skirting",
            () -> new ModPlanksBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)));
    public static final RegistryObject<Block> PEAR_STAIRS = registerBlock("pear_stairs",
            () -> new StairBlock(() -> ModBlocks.PEAR_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.OAK_STAIRS)));
    public static final RegistryObject<Block> PEAR_SLAB = registerBlock("pear_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.OAK_SLAB)));
    public static final RegistryObject<Block> PEAR_PRESSURE_PLATE = registerBlock("pear_pressure_plate",
            () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING,
                    BlockBehaviour.Properties.copy(Blocks.OAK_PRESSURE_PLATE), BlockSetType.OAK));
    public static final RegistryObject<Block> PEAR_BUTTON = registerBlock("pear_button",
            () -> new ButtonBlock(BlockBehaviour.Properties.copy(Blocks.OAK_BUTTON), BlockSetType.OAK,30,true));
    public static final RegistryObject<Block> PEAR_FENCE = registerBlock("pear_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.copy(Blocks.OAK_FENCE)));
    public static final RegistryObject<Block> PEAR_FENCE_GATE = registerBlock("pear_fence_gate",
            () -> new FenceGateBlock(BlockBehaviour.Properties.copy(Blocks.OAK_FENCE_GATE), SoundEvents.FENCE_GATE_OPEN, SoundEvents.FENCE_GATE_CLOSE));
    public static final RegistryObject<Block> PEAR_DOOR = registerBlock("pear_door",
            () -> new DoorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_DOOR), BlockSetType.OAK));
    public static final RegistryObject<Block> PEAR_TRAPDOOR = registerBlock("pear_trapdoor",
            () -> new TrapDoorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_TRAPDOOR), BlockSetType.OAK));
    public static final RegistryObject<Block> PEAR_SIGN = BLOCKS.register("pear_sign",
            () -> new ModStandingSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_SIGN), ModWoodTypes.PEAR));
    public static final RegistryObject<Block> PEAR_WALL_SIGN = BLOCKS.register("pear_wall_sign",
            () -> new ModWallSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WALL_SIGN), ModWoodTypes.PEAR));
    public static final RegistryObject<Block> PEAR_HANGING_SIGN = BLOCKS.register("pear_hanging_sign",
            () -> new ModHangingSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_HANGING_SIGN), ModWoodTypes.PEAR));
    public static final RegistryObject<Block> PEAR_WALL_HANGING_SIGN = BLOCKS.register("pear_wall_hanging_sign",
            () -> new ModWallHangingSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WALL_HANGING_SIGN), ModWoodTypes.PEAR));
    public static final RegistryObject<Block> PEAR_CRATE = registerBlock("pear_crate",
            () -> new ModHorizontalDirectionalBlock(BlockBehaviour.Properties.copy(Blocks.PUMPKIN)));
    public static final RegistryObject<Block> GOLDEN_PEAR_CRATE = registerBlock("golden_pear_crate",
            () -> new ModHorizontalDirectionalBlock(BlockBehaviour.Properties.copy(Blocks.PUMPKIN)));
    //camellia==========================================================================================================
    //public static final RegistryObject<Block> CAMELLIA_LOG = registerBlock("camellia_log",
    //        () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG)));
    //public static final RegistryObject<ModLeavesBlock> CAMELLIA_LEAVES = registerBlock("camellia_leaves",
    //        () -> new ModLeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));
    //other blocks======================================================================================================
    public static final RegistryObject<Block> FIREMILK_MUSHROOM = registerBlock("firemilk_mushroom",
            () -> new FiremilkMushroomBlock(BlockBehaviour.Properties.copy(Blocks.BROWN_MUSHROOM), ModFeatures.HUGE_FIREMILK_KEY));
    public static final RegistryObject<Block> POTTED_FIREMILK_MUSHROOM = BLOCKS.register("potted_firemilk_mushroom",
            () -> new FlowerPotBlock((() -> (FlowerPotBlock) Blocks.FLOWER_POT), FIREMILK_MUSHROOM, BlockBehaviour.Properties.copy(Blocks.POTTED_BROWN_MUSHROOM)));
    public static final RegistryObject<HugeMushroomBlock> FIREMILK_MUSHROOM_BLOCK = registerBlock("firemilk_mushroom_block",
            () -> new HugeMushroomBlock(BlockBehaviour.Properties.copy(Blocks.BROWN_MUSHROOM_BLOCK)));
    public static final RegistryObject<HugeMushroomBlock> DARK_FIREMILK_MUSHROOM_BLOCK = registerBlock("dark_firemilk_mushroom_block",
            () -> new HugeMushroomBlock(BlockBehaviour.Properties.copy(Blocks.BROWN_MUSHROOM_BLOCK)));
    public static final RegistryObject<MistletoeLeavesBlock> BLOOMING_MISTLETOE_LEAVES = registerBlock("blooming_mistletoe_leaves",
            () -> new MistletoeLeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));
    public static final RegistryObject<MistletoeLeavesBlock> MISTLETOE_LEAVES = registerBlock("mistletoe_leaves",
            () -> new MistletoeLeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));
    public static final RegistryObject<HangingMistletoeBlock> HANGING_MISTLETOE = registerBlock("hanging_mistletoe",
            () -> new HangingMistletoeBlock(BlockBehaviour.Properties.copy(Blocks.OAK_SAPLING)));
    public static final RegistryObject<Block> HELIOTROPE = registerBlock("heliotrope",
            () -> new FlowerBlock(MobEffects.POISON,7,BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
    public static final RegistryObject<Block> POTTED_HELIOTROPE = BLOCKS.register("potted_heliotrope",
            () -> new FlowerPotBlock((() -> (FlowerPotBlock) Blocks.FLOWER_POT), HELIOTROPE, BlockBehaviour.Properties.copy(Blocks.POTTED_ALLIUM)));
    public static final RegistryObject<BrushableBlock> SUSPICIOUS_ROOTS = registerBlock("suspicious_roots",
            () -> new ModSusBlock(Blocks.ROOTED_DIRT,BlockBehaviour.Properties.copy(Blocks.ROOTED_DIRT),SoundEvents.BRUSH_GRAVEL,SoundEvents.BRUSH_GRAVEL_COMPLETED));
    public static final RegistryObject<Block> BURDOCK = registerBlock("burdock",
            () -> new FlowerBlock(MobEffects.POISON,7,BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
    public static final RegistryObject<Block> POTTED_BURDOCK = BLOCKS.register("potted_burdock",
            () -> new FlowerPotBlock((() -> (FlowerPotBlock) Blocks.FLOWER_POT), BURDOCK, BlockBehaviour.Properties.copy(Blocks.POTTED_ALLIUM)));


    //==================================================================================================================
    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBLockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block>RegistryObject<Item> registerBLockItem(String name, RegistryObject<T> block) {
        return ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}