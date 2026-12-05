package net.somfunambulist.thicket.capability.emblaming;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.somfunambulist.thicket.Thicket;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class EmbalmingCapability implements IEmbalmingCapability {
    private final ConcurrentHashMap<UUID, List<ItemStack>> EmbalmedInventories = new ConcurrentHashMap<>();

    public static final Capability<IEmbalmingCapability> CAPABILITY = CapabilityManager.get(new CapabilityToken<>() {});

    @Override
    public UUID pushDeath(List<ItemStack> drops) {
        var id = UUID.randomUUID();
        EmbalmedInventories.put(id, drops);
        return id;
    }

    @Override
    public List<ItemStack> popDeath(UUID deathId) {
        if (!EmbalmedInventories.containsKey(deathId)) {
            Thicket.LOGGER.warn("Tried to pop death {} but it does not exist!", deathId);
            return List.of();
        }

        return EmbalmedInventories.remove(deathId);
    }

    @Override
    public CompoundTag serializeNBT() {
        var cmp = new CompoundTag();

        this.EmbalmedInventories.forEach((id, inventory) -> {
            var items = new ListTag();
            items.addAll(inventory.stream().map(x -> x.save(new CompoundTag())).toList());
            cmp.put(id.toString(), items);
        });

        return cmp;
    }

    @Override
    public void deserializeNBT(CompoundTag compound) {
        compound.getAllKeys().forEach(k -> {
            var inventory = compound.getList(k, CompoundTag.TAG_COMPOUND).stream().map(x -> ItemStack.of((CompoundTag) x)).toList();
            this.EmbalmedInventories.put(UUID.fromString(k), inventory);
        });
    }
}
