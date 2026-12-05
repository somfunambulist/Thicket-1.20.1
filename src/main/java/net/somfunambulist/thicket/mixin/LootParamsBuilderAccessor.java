package net.somfunambulist.thicket.mixin;

import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParam;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Map;

@Mixin(LootParams.Builder.class)
public interface LootParamsBuilderAccessor {
    @Accessor("params")
    Map<LootContextParam<?>, Object> getParams();
}