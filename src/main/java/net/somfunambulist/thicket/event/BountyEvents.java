package net.somfunambulist.thicket.event;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraftforge.event.entity.living.LootingLevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.somfunambulist.thicket.Thicket;
import net.somfunambulist.thicket.effect.ModEffects;

@Mod.EventBusSubscriber(modid = Thicket.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class BountyEvents {
    public static final TagKey<Enchantment> BLACKLISTED_ENCHANTMENTS =
            TagKey.create(Registries.ENCHANTMENT, new ResourceLocation(Thicket.MOD_ID, "incompatible_with_bounty"));

    @SubscribeEvent
    public static void bountyPotionEffectModification(LootingLevelEvent event) {
        if (event.getDamageSource() == null) return;

        var attacker = event.getDamageSource().getDirectEntity();
        if (!(attacker instanceof LivingEntity living)) return;
        if (hasBlacklistedEnchantment(living.getMainHandItem())) return;

        var effect = living.getEffect(ModEffects.BOUNTY_EFFECT.get());
        if (effect == null) return;

        var potionLvl = effect.getAmplifier() + 1;
        event.setLootingLevel(Math.max(event.getLootingLevel(), potionLvl));
    }

    /**
     * Determines if the stack has any #thicket:incompatible_with_bounty
     *
     * @param stack The stack in question
     * @return True if the stack has any #thicket:incompatible_with_bounty - false otherwise
     */
    public static boolean hasBlacklistedEnchantment(ItemStack stack) {
        for (var e : stack.getAllEnchantments().keySet()) {
            if (ForgeRegistries.ENCHANTMENTS
                    .getHolder(e)
                    .map(h -> h.is(BLACKLISTED_ENCHANTMENTS))
                    .orElse(false)) {
                return true;
            }
        }

        return false;
    }
}
