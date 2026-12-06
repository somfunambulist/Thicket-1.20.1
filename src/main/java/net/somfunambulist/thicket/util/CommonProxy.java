package net.somfunambulist.thicket.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.somfunambulist.thicket.Thicket;

public class CommonProxy {
    public Level getClientLevel() {return null;}

    /**
     * Grants a Thicket advancement to the given player
     *
     * @param player         The (server) player to aware the advancement to
     * @param advancementKey The resource location path for the advancement
     */
    public static void GrantAdvancement(ServerPlayer player, String advancementKey) {
        var advancementId = new ResourceLocation(Thicket.MOD_ID, advancementKey);
        var advancement = player.server.getAdvancements().getAdvancement(advancementId);
        if (advancement == null) return;
        player.getAdvancements().award(advancement, advancementKey);
    }
}
