package net.somfunambulist.thicket.registry.blockset;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.mehvahdjukaar.moonlight.api.misc.Registrator;
import net.mehvahdjukaar.moonlight.api.set.BlockSetAPI;
import net.mehvahdjukaar.moonlight.api.set.wood.WoodType;
import net.mehvahdjukaar.moonlight.api.set.wood.WoodTypeRegistry;
import net.mehvahdjukaar.moonlight.api.util.Utils;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.somfunambulist.thicket.ThicketHelper;
import net.somfunambulist.thicket.content.blocks.BanisterBlock;
import net.somfunambulist.thicket.content.blocks.CarvingBlock;

import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

public class ModBlockSets {

    public static final Map<WoodType, Map<ThicketDynamicBlockTypes, Block>> DYNAMIC_BLOCKS = new Object2ObjectOpenHashMap<>();

    public static Optional<Block> getBlockForType(ThicketDynamicBlockTypes type, Map<ThicketDynamicBlockTypes, Block> map) {
        if (map.containsKey(type)) {
            return Optional.of(map.get(type));
        }
        return Optional.empty();
    }

    private static void regDynamicBlocks(Registrator<Block> event) {
        for (WoodType wood : WoodTypeRegistry.INSTANCE) {
            createBlock(event, wood, ThicketDynamicBlockTypes.CARVING, CarvingBlock::new);
            createBlock(event, wood, ThicketDynamicBlockTypes.BANISTER, BanisterBlock::new);
        }
    }

    private static <T extends Block> void createBlock(Registrator<Block> event, WoodType wood, ThicketDynamicBlockTypes type, Function<BlockBehaviour.Properties, T> blockFunction) {
        var id = ThicketHelper.path(wood.getVariantId(type.toString()));
        T block = blockFunction.apply(wood.copyProperties());
        event.register(id, block);
        wood.addChild(ThicketHelper.path(type.toString()).toString(), block);
        safeDynamicBlock(wood, type, block);
    }

    private static void safeDynamicBlock(WoodType wood, ThicketDynamicBlockTypes type, Block block) {
        DYNAMIC_BLOCKS.computeIfAbsent(wood, ignored -> new EnumMap<>(ThicketDynamicBlockTypes.class))
                .put(type, block);
    }

    private static void regDynamicItems(Registrator<Item> event) {
        DYNAMIC_BLOCKS.values().stream().flatMap(blocks -> blocks.values().stream())
                .forEach(block -> createItem(event, block));
    }

    private static void createItem(Registrator<Item> event, Block block) {
        var item = new BlockItem(block, new Item.Properties());
        event.register(Utils.getID(block), item);
    }

    private static void regBanisterItems(Registrator<Item> event) {
        for (WoodType wood : WoodTypeRegistry.INSTANCE) {
            var banisterBlock = wood.getBlockOfThis("thicket:banister");
            if (banisterBlock == null) continue;
            var banisterItem = new BlockItem(banisterBlock, new Item.Properties());
            event.register(Utils.getID(banisterBlock), banisterItem);
        }
    }

    public static void init() {
        BlockSetAPI.addDynamicRegistration(ThicketHelper.MOD_ID, ModBlockSets::regDynamicBlocks, BuiltInRegistries.BLOCK);
        BlockSetAPI.addDynamicRegistration(ThicketHelper.MOD_ID, ModBlockSets::regDynamicItems, BuiltInRegistries.ITEM);
    }
}
