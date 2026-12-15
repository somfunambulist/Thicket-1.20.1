package net.somfunambulist.thicket.registry;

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
import net.somfunambulist.thicket.ThicketHelper;
import net.somfunambulist.thicket.content.blocks.BanisterBlock;
import net.somfunambulist.thicket.content.blocks.CarvingBlock;

import java.util.Map;

public class ModBlockSets {

    public static final Map<WoodType, Block> DYNAMIC_BLOCKS = new Object2ObjectOpenHashMap<>();

    private static void regCarvingBlocks(Registrator<Block> event) {
        for (WoodType wood : WoodTypeRegistry.INSTANCE) {
            var id = ThicketHelper.path(wood.getVariantId("carving"));
            var block = new CarvingBlock(wood.copyProperties());
            event.register(id, block);
            DYNAMIC_BLOCKS.put(wood, block);
            wood.addChild(ThicketHelper.path("carving").toString(), block);
        }
    }

    private static void regBanisterBlocks(Registrator<Block> event) {
        for (WoodType wood : WoodTypeRegistry.INSTANCE) {
            var id = ThicketHelper.path(wood.getVariantId("banister"));
            var block = new BanisterBlock(wood.copyProperties());
            event.register(id, block);
            DYNAMIC_BLOCKS.put(wood, block);
            wood.addChild(ThicketHelper.path("banister").toString(), block);
        }
    }

    private static void regCarvingItems(Registrator<Item> event) {
        for (WoodType wood : WoodTypeRegistry.INSTANCE) {
            var carvingBlock = wood.getBlockOfThis("thicket:carving");
            if (carvingBlock == null) continue;
            var item = new BlockItem(carvingBlock, new Item.Properties());
            event.register(Utils.getID(carvingBlock), item);
        }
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
        BlockSetAPI.addDynamicRegistration(ThicketHelper.MOD_ID, ModBlockSets::regCarvingBlocks, BuiltInRegistries.BLOCK);
        BlockSetAPI.addDynamicRegistration(ThicketHelper.MOD_ID, ModBlockSets::regCarvingItems, BuiltInRegistries.ITEM);
        BlockSetAPI.addDynamicRegistration(ThicketHelper.MOD_ID, ModBlockSets::regBanisterBlocks, BuiltInRegistries.BLOCK);
        BlockSetAPI.addDynamicRegistration(ThicketHelper.MOD_ID, ModBlockSets::regBanisterItems, BuiltInRegistries.ITEM);
    }
}
