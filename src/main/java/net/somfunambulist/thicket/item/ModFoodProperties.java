package net.somfunambulist.thicket.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.somfunambulist.thicket.effect.ModEffects;

public class ModFoodProperties {
    public static final FoodProperties HAZELNUT = new FoodProperties.Builder().nutrition(2).saturationMod(0.2f).fast().build();
    public static final FoodProperties HAZELBUTTER = new FoodProperties.Builder().nutrition(4).saturationMod(0.2f).build();
    public static final FoodProperties HAZELBUTTER_TREAT = new FoodProperties.Builder().nutrition(5).saturationMod(0.8f).build();
    public static final FoodProperties PEAR = new FoodProperties.Builder().nutrition(4).saturationMod(0.3f).build();
    public static final FoodProperties GOLDEN_PEAR = new FoodProperties.Builder().nutrition(4).saturationMod(1.2F).effect(new MobEffectInstance(ModEffects.BOUNTY_EFFECT.get(), 900, 0), 1.0F).alwaysEat().build();
    public static final FoodProperties EMBALMING_FLUID = new FoodProperties.Builder().effect(new MobEffectInstance(ModEffects.EMBALMING_EFFECT.get(), 72000, 0), 1.0F).alwaysEat().build();
}