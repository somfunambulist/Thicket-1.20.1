package net.somfunambulist.thicket.util;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraftforge.registries.ForgeRegistries;
import net.somfunambulist.thicket.Thicket;

public class EnchantmentUtils {
    public static final TagKey<Enchantment> BLACKLISTED_ENCHANTMENTS =
            TagKey.create(Registries.ENCHANTMENT, new ResourceLocation(Thicket.MOD_ID, "incompatible_with_bounty"));

O    /**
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
