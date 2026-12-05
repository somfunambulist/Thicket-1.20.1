package net.somfunambulist.thicket.capability.emblaming;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.somfunambulist.thicket.Thicket;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class EmbalmingCapability implements IEmbalmingCapability {
    // Map the player (by UUID) to a list of their death drops. The top-layer list is sorted by recency, so [0] is the oldest death
    private final ConcurrentHashMap<UUID, List<List<ItemStack>>> EmbalmedDeathsByPlayer = new ConcurrentHashMap<>();

    public static final Capability<IEmbalmingCapability> CAPABILITY = CapabilityManager.get(new CapabilityToken<>() {});

    @Override
    public void pushDeath(ServerPlayer player, List<ItemStack> drops) {
        var playerId = player.getUUID();
        var deaths = EmbalmedDeathsByPlayer.getOrDefault(playerId, new ArrayList<>());
        deaths.add(drops);
        EmbalmedDeathsByPlayer.put(playerId, deaths);
    }

    @Override
    public List<ItemStack> popDeath(UUID playerId) {
        var deaths = EmbalmedDeathsByPlayer.getOrDefault(playerId, null);
        if (deaths == null || deaths.isEmpty()) {
            Thicket.LOGGER.warn("Tried to pop death for player {} but this player has no deaths!", playerId);
            return null;
        }

        var drops = deaths.remove(0);

        if (deaths.isEmpty()) {
            EmbalmedDeathsByPlayer.remove(playerId);
        } else {
            EmbalmedDeathsByPlayer.put(playerId, deaths.subList(1, deaths.size() - 1));
        }

        return drops;
    }

    @Override
    public CompoundTag serializeNBT() {
        var cmp = new CompoundTag();
        this.EmbalmedDeathsByPlayer.forEach((id, deaths) -> {
            var topLevelList = new ListTag();
            // Iterate over each death for the player, iterating over the drops in that death
            //  then mapping the ItemStack drop to an NBT tag, adding to a sub ListTag that gets
            //  added to the topLevelList ListTag.
            deaths.forEach(death -> {
                var subList = new ListTag();
                // TODO: is the newly constructed, pass-by-ref tag below going to get GC'd?
                death.forEach(drop -> subList.add(drop.save(new CompoundTag())));
                topLevelList.add(subList);
            });

            cmp.put(id.toString(), topLevelList);
        });

        return cmp;
    }

    @Override
    public void deserializeNBT(CompoundTag compound) {
        compound.getAllKeys().forEach(k -> {
            // Have to define the type here because EmbalmedDeathsByPlayer is a generic list
            List<List<ItemStack>> topLevelList = new ArrayList<>();
            var deaths = compound.getList(k, ListTag.TAG_LIST);
            deaths.forEach(deathRaw -> {
                List<ItemStack> subList = new ArrayList<>();
                ((ListTag) deathRaw).forEach(x -> subList.add(ItemStack.of((CompoundTag) x)));
                topLevelList.add(subList);
            });

            var playerId = UUID.fromString(k);
            this.EmbalmedDeathsByPlayer.put(playerId, topLevelList);
        });
    }
}
