package net.somfunambulist.thicket.capability.emblaming;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.somfunambulist.thicket.Thicket;

import java.util.List;
import java.util.UUID;

public interface IEmbalmingCapability {
    public static ResourceLocation ID = new ResourceLocation(Thicket.MOD_ID, "embalming_capability");

    void pushDeath(ServerPlayer player, List<ItemStack> drops);

    List<ItemStack> popDeath(UUID playerId);

    CompoundTag serializeNBT();

    void deserializeNBT(CompoundTag compound);
}
