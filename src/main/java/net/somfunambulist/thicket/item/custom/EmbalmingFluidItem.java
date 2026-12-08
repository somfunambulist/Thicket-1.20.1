package net.somfunambulist.thicket.item.custom;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.HoneyBottleItem;

public class EmbalmingFluidItem extends HoneyBottleItem {
    public EmbalmingFluidItem(Properties pProperties) {
        super(pProperties);
    }

    public SoundEvent getDrinkingSound() {
        return SoundEvents.GENERIC_DRINK;
    }

    public SoundEvent getEatingSound() {
        return SoundEvents.GENERIC_DRINK;
    }
}
