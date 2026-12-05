package net.somfunambulist.thicket.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

/**
 * This class exists because the constructor for a new MobEffect is PROTECTED for some reason
 *   So this is literally just a shell to effectively call new MobEffect() >_>
 */
public class GenericEffect extends MobEffect {
    public GenericEffect(MobEffectCategory category, int color) {
        super(category, color);
    }
}
