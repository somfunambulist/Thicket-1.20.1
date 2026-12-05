package net.somfunambulist.thicket.mixin;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParam;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSet;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.somfunambulist.thicket.effect.ModEffects;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import javax.annotation.Nullable;

import static net.somfunambulist.thicket.util.EnchantmentUtils.hasBlacklistedEnchantment;


@Mixin(LootParams.Builder.class)
public abstract class BountyMixin {

    @Unique
    private static final Enchantment[] ENCHANTMENTS_GRANTED = new Enchantment[]{Enchantments.BLOCK_FORTUNE};

    @Unique
    private boolean thicket_1_20_1$bountyApplied = false;

    @Shadow
    @Nullable
    public abstract <T> T getOptionalParameter(LootContextParam<T> pParameter);

    @Inject(method = "create", at = @At("HEAD"))
    private void thicket_1_20_1$applyBounty(
            LootContextParamSet pParams,
            CallbackInfoReturnable<LootParams> cir
    ) {
        if (thicket_1_20_1$bountyApplied) return;

        var entity = this.getOptionalParameter(LootContextParams.THIS_ENTITY);
        if (!(entity instanceof LivingEntity living)) return;

        var effect = living.getEffect(ModEffects.BOUNTY_EFFECT.get());
        if (effect == null) return;

        var potionLvl = effect.getAmplifier() + 1;

        var tool = this.getOptionalParameter(LootContextParams.TOOL);
        if (tool == null) return;
        if (hasBlacklistedEnchantment(tool)) return;

        var enchantments = tool.getAllEnchantments();
        for (var e : ENCHANTMENTS_GRANTED) {
            enchantments.merge(e, potionLvl, Integer::sum);
        }

        var modified = tool.copy();
        EnchantmentHelper.setEnchantments(enchantments, modified);
        // Replace the tool in the loot context
        ((LootParamsBuilderAccessor) this)
                .getParams()
                .put(LootContextParams.TOOL, modified);

        thicket_1_20_1$bountyApplied = true;
    }

}
