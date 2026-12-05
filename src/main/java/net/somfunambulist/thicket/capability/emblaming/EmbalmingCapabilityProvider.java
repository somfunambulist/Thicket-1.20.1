package net.somfunambulist.thicket.capability.emblaming;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class EmbalmingCapabilityProvider implements ICapabilitySerializable<CompoundTag> {
    private final LazyOptional<IEmbalmingCapability> inst;

    public EmbalmingCapabilityProvider(LazyOptional<IEmbalmingCapability> inst) {
        super();
        this.inst = inst;
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap) {
        return EmbalmingCapability.CAPABILITY.orEmpty(cap, inst);
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        return getCapability(cap);
    }

    @Override
    public CompoundTag serializeNBT() {
        var cap = this.getCapability(EmbalmingCapability.CAPABILITY).orElseThrow(RuntimeException::new);
        return cap.serializeNBT();
    }

    @Override
    public void deserializeNBT(CompoundTag nbt) {
        var cap = this.getCapability(EmbalmingCapability.CAPABILITY).orElseThrow(RuntimeException::new);
        cap.deserializeNBT(nbt);
    }
}
