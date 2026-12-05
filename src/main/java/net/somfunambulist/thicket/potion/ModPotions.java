package net.somfunambulist.thicket.potion;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.somfunambulist.thicket.Thicket;

import static net.somfunambulist.thicket.effect.ModEffects.BOUNTY_EFFECT;

public class ModPotions {
    public static final DeferredRegister<Potion> POTIONS = DeferredRegister.create(ForgeRegistries.POTIONS, Thicket.MOD_ID);
    public static final RegistryObject<Potion> BOUNTY_POTION = POTIONS.register("bounty_potion", () -> new Potion(new MobEffectInstance(BOUNTY_EFFECT.get(), 3600)));

    public static void register(IEventBus eventBus) {
        POTIONS.register(eventBus);
    }
}
