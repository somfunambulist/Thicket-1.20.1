package net.somfunambulist.thicket.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.somfunambulist.thicket.Thicket;

public class ModEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, Thicket.MOD_ID);

    public static final RegistryObject<MobEffect> ANOINTED_EFFECT = MOB_EFFECTS.register("anointed", () -> new AnointedEffect(MobEffectCategory.BENEFICIAL, 0xf9ca6f));

    public static final RegistryObject<MobEffect> BOUNTY_EFFECT = MOB_EFFECTS.register("bounty", () -> new GenericEffect(MobEffectCategory.BENEFICIAL, 0xe9cc2d));

    public static final RegistryObject<MobEffect> EMBALMING_EFFECT = MOB_EFFECTS.register("embalming", () -> new GenericEffect(MobEffectCategory.BENEFICIAL, 0x000000));

    public static void register(IEventBus eventBus) {
        MOB_EFFECTS.register(eventBus);
    }
}
