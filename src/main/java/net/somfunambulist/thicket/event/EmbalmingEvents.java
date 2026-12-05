package net.somfunambulist.thicket.event;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Husk;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.somfunambulist.thicket.Thicket;
import net.somfunambulist.thicket.capability.emblaming.EmbalmingCapability;
import net.somfunambulist.thicket.effect.ModEffects;

@Mod.EventBusSubscriber(modid = Thicket.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class EmbalmingEvents {
    private static final String EMBALMING_NBT_KEY = Thicket.MOD_ID + "_embalming_death_uuid";

    @SubscribeEvent
    public static void embalmingDeathEvent(LivingDropsEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            StorePlayerDrops(event, player);
        } else {
            HandleCorpseDrop(event);
        }
    }

    @SubscribeEvent
    public static void preventCorpseNonPlayerDamage(LivingDamageEvent event) {
        var entity = event.getEntity();

        var comp = entity.getPersistentData();
        if (!comp.contains(EMBALMING_NBT_KEY)) return;

        // Allow player damage to count here.
        if (event.getSource().getEntity() instanceof Player) return;

        event.setCanceled(true);
        event.setAmount(0.0F);
    }

    /**
     * Handles storing the player's drops in the capability on death
     *
     * @param event  The living drop event to grab and clear drops from
     * @param player The player that died (RIP)
     */
    private static void StorePlayerDrops(LivingDropsEvent event, ServerPlayer player) {
        var level = player.level();

        var effect = player.getEffect(ModEffects.EMBALMING_EFFECT.get());
        if (effect == null) return;

        // Capture the drops, and then clear the drop entities
        var drops = event.getDrops().stream().map(ItemEntity::getItem).toList();
        event.getDrops().clear();

        var cap = level.getCapability(EmbalmingCapability.CAPABILITY).orElseThrow(RuntimeException::new);
        var deathId = cap.pushDeath(drops);

        // Summon in the new 'corpse' entity. Let's see how this works.
        var husk = new Husk(EntityType.HUSK, level);
        husk.setPos(player.getPosition(0.0F));
        husk.setHealth(0.1F);
        husk.setPersistenceRequired();
        husk.setCustomName(mummyName(player).withStyle(ChatFormatting.GRAY));
        husk.setCustomNameVisible(true);

        var comp = husk.getPersistentData();
        comp.putUUID(EMBALMING_NBT_KEY, deathId);
        level.addFreshEntity(husk);
    }

    /**
     * Handles the drops when the 'corpse' has been killed. Gets the death UUID and pops it from the capability - then
     * clears the mob's original drops and adds the drops from the death in its stead.
     *
     * @param event The parent living drops event
     */
    private static void HandleCorpseDrop(LivingDropsEvent event) {
        var entity = event.getEntity();

        var comp = entity.getPersistentData();
        if (!comp.contains(EMBALMING_NBT_KEY)) return;

        var level = entity.level();
        var cap = level.getCapability(EmbalmingCapability.CAPABILITY).orElseThrow(RuntimeException::new);

        var deathId = comp.getUUID(EMBALMING_NBT_KEY);
        var drops = cap.popDeath(deathId);

        event.getDrops().clear();
        event.getDrops().addAll(drops.stream().map(stack -> new ItemEntity(level, entity.getX(), entity.getY(), entity.getZ(), stack)).toList());
    }

    private static MutableComponent mummyName(Player player) {
        var contents = new TranslatableContents("thicket.mummified.player", "", new Object[]{player.getGameProfile().getName()});
        try {
            return contents.resolve(null, player, 0);
        } catch (CommandSyntaxException e) {
            return Component.empty().append(e.getMessage());
        }
    }
}
