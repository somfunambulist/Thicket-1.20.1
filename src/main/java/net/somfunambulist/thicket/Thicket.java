package net.somfunambulist.thicket;

import com.mojang.logging.LogUtils;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.somfunambulist.thicket.block.ModBlocks;
import net.somfunambulist.thicket.block.compat.*;
import net.somfunambulist.thicket.block.entity.ModBlockEntities;
import net.somfunambulist.thicket.capability.emblaming.EmbalmingCapability;
import net.somfunambulist.thicket.capability.emblaming.EmbalmingCapabilityProvider;
import net.somfunambulist.thicket.capability.emblaming.IEmbalmingCapability;
import net.somfunambulist.thicket.client.ClientProxy;
import net.somfunambulist.thicket.data.loot_modifier.ModLootModifiers;
import net.somfunambulist.thicket.effect.ModEffects;
import net.somfunambulist.thicket.enchantment.ModEnchantments;
import net.somfunambulist.thicket.entity.ModEntities;
import net.somfunambulist.thicket.entity.client.MistletoeArrowRenderer;
import net.somfunambulist.thicket.entity.client.ModBoatRenderer;
import net.somfunambulist.thicket.entity.client.MummyRenderer;
import net.somfunambulist.thicket.item.ModCreativeModeTabs;
import net.somfunambulist.thicket.item.ModItemProperties;
import net.somfunambulist.thicket.item.ModItems;
import net.somfunambulist.thicket.painting.ModPaintings;
import net.somfunambulist.thicket.potion.BetterBrewingRecipe;
import net.somfunambulist.thicket.potion.ModPotions;
import net.somfunambulist.thicket.util.CommonProxy;
import net.somfunambulist.thicket.util.ModWoodTypes;
import net.somfunambulist.thicket.worldgen.ModFeatures;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(Thicket.MOD_ID)
public class Thicket {
    public static final CommonProxy Proxy = DistExecutor.safeRunForDist(() -> ClientProxy::new, () -> CommonProxy::new);

    public static final String MOD_ID = "thicket";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Thicket() {
        var modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModCreativeModeTabs.register(modEventBus);

        ModBlockEntities.register(modEventBus);

        ModBlocks.register(modEventBus);

        ModEffects.register(modEventBus);

        ModEnchantments.register(modEventBus);

        ModEntities.register(modEventBus);

        ModFeatures.register(modEventBus);

        ModItems.register(modEventBus);

        ModLootModifiers.register(modEventBus);

        ModPaintings.register(modEventBus);

        ModPotions.register(modEventBus);

        modEventBus.addListener(this::commonSetup);

        MinecraftForge.EVENT_BUS.register(this);

        modEventBus.addListener(this::addCreative);

        if (ModList.get().isLoaded(ModCompat.DECORATIVE_BLOCKS_ID)) {
            DecorativeBlocksBlocks.register(modEventBus);
        }
        if (ModList.get().isLoaded(ModCompat.ECOLOGICS_ID)) {
            EcologicsBlocks.register(modEventBus);
        }
        if (ModList.get().isLoaded(ModCompat.WINDSWEPT_ID)) {
            WindsweptBlocks.register(modEventBus);
        }
        if (ModList.get().isLoaded(ModCompat.UPGRADE_AQUATIC_ID)) {
            UpgradeAquaticBlocks.register(modEventBus);
        }
        if (ModList.get().isLoaded(ModCompat.ABYSSAL_DECOR_ID)) {
            AbyssalDecorBlocks.register(modEventBus);
        }
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            ComposterBlock.COMPOSTABLES.put(ModItems.HAZELNUT.get(), 0.20F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.HAZEL_SAPLING.get().asItem(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.HAZEL_LEAVES.get().asItem(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.MYRRH_SAPLING.get().asItem(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.MYRRH_LEAVES.get().asItem(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.BOSWELLIA_SAPLING.get().asItem(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.BOSWELLIA_LEAVES.get().asItem(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.HELIOTROPE.get().asItem(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.SASSAFRAS_SAPLING.get().asItem(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.SASSAFRAS_LEAVES.get().asItem(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PEAR_SAPLING.get().asItem(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PEAR_LEAVES.get().asItem(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.PEAR.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.FIREMILK_MUSHROOM.get().asItem(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.MISTLETOE.get().asItem(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.MISTLETOE_LEAVES.get().asItem(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.BURDOCK.get().asItem(), 0.30F);

            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(ModBlocks.HAZEL_SAPLING.getId(), ModBlocks.POTTED_HAZEL_SAPLING);
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(ModBlocks.MYRRH_SAPLING.getId(), ModBlocks.POTTED_MYRRH_SAPLING);
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(ModBlocks.BOSWELLIA_SAPLING.getId(), ModBlocks.POTTED_BOSWELLIA_SAPLING);
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(ModBlocks.SASSAFRAS_SAPLING.getId(), ModBlocks.POTTED_SASSAFRAS_SAPLING);
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(ModBlocks.PEAR_SAPLING.getId(), ModBlocks.POTTED_PEAR_SAPLING);
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(ModBlocks.FIREMILK_MUSHROOM.getId(), ModBlocks.POTTED_FIREMILK_MUSHROOM);
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(ModBlocks.HELIOTROPE.getId(), ModBlocks.POTTED_HELIOTROPE);
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(ModBlocks.BURDOCK.getId(), ModBlocks.POTTED_BURDOCK);

            BrewingRecipeRegistry.addRecipe(new BetterBrewingRecipe(Potions.WATER, ModBlocks.FIREMILK_MUSHROOM.get().asItem(), Potions.AWKWARD));
        });
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        /*
        if(event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.DOWSING_ROD);
        }
         */
    }

    public static ResourceLocation modPrefix(String path) {
        return new ResourceLocation(Thicket.MOD_ID, path);
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    @SubscribeEvent
    public void attachWorldCaps(AttachCapabilitiesEvent<Level> event) {
        if (event.getObject().isClientSide()) return;
        // Create a shared lazy embalming capability instance, reuse for provider, and listen when it's invalidated
        final LazyOptional<IEmbalmingCapability> inst = LazyOptional.of(EmbalmingCapability::new);
        event.addCapability(IEmbalmingCapability.ID, new EmbalmingCapabilityProvider(inst));
        event.addListener(inst::invalidate);
    }

    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            event.enqueueWork(() -> {
                ModItemProperties.addCustomItemProperties();
                Sheets.addWoodType(ModWoodTypes.HAZEL);
                Sheets.addWoodType(ModWoodTypes.MYRRH);
                Sheets.addWoodType(ModWoodTypes.BOSWELLIA);
                Sheets.addWoodType(ModWoodTypes.SASSAFRAS);
                Sheets.addWoodType(ModWoodTypes.PEAR);

                EntityRenderers.register(ModEntities.MOD_BOAT.get(), pContext -> new ModBoatRenderer<>(pContext, false));
                EntityRenderers.register(ModEntities.MOD_CHEST_BOAT.get(), pContext -> new ModBoatRenderer<>(pContext, true));
                EntityRenderers.register(ModEntities.MISTLETOE_ARROW.get(), MistletoeArrowRenderer::new);
                EntityRenderers.register(ModEntities.MUMMY.get(), MummyRenderer::new);
            });
        }
    }
}
