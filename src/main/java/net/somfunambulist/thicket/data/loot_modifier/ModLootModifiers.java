package net.somfunambulist.thicket.data.loot_modifier;

import com.mojang.serialization.Codec;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import static net.somfunambulist.thicket.Thicket.MOD_ID;

public class ModLootModifiers {
    private static final DeferredRegister<Codec<? extends IGlobalLootModifier>> GLOBAL_LOOT_MODIFIERS = DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, MOD_ID);

    private static final RegistryObject<Codec<GoldenPearLootModifier>> GOLDEN_PEAR_LOOT_MODIFIER = GLOBAL_LOOT_MODIFIERS.register("golden_pear_modifier", GoldenPearLootModifier.CODEC);

    public static void register(IEventBus eventBus) {
        GLOBAL_LOOT_MODIFIERS.register(eventBus);
    }
}
