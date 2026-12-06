package net.somfunambulist.thicket.event;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.somfunambulist.thicket.Thicket;
import net.somfunambulist.thicket.capability.emblaming.EmbalmingCapability;
import net.somfunambulist.thicket.effect.ModEffects;
import net.somfunambulist.thicket.entity.custom.Mummy;

import static net.minecraft.world.damagesource.DamageTypes.FELL_OUT_OF_WORLD;
import static net.minecraft.world.level.GameRules.RULE_KEEPINVENTORY;

@Mod.EventBusSubscriber(modid = Thicket.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class EmbalmingEvents {
    private static final String EMBALMING_NBT_UUID_KEY = Thicket.MOD_ID + "_embalming_death_uuid";
    private static final String EMBALMING_FOR_PLAYER_UUID_KEY = Thicket.MOD_ID + "_embalming_for_player";

    /* ~~~~~~~~~~~~~~~~~ SUBSCRIBE EVENTS~~~~~~~~~~~~~~~~~  */

    @SubscribeEvent
    public static void embalmingDeathEvent(LivingDropsEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            StorePlayerDrops(event, player);
        } else {
            HandleCorpseDrops(event);
        }
    }

    @SubscribeEvent
    public static void preventCorpseNonPlayerDamage(LivingDamageEvent event) {
        var entity = event.getEntity();
        // If it's a normal entity, keep moving
        var comp = entity.getPersistentData();
        if (!comp.contains(EMBALMING_NBT_UUID_KEY)) return;
        // Allow void damage for the achievement
        if (event.getSource().is(FELL_OUT_OF_WORLD)) return;
        // Allow player damage but only if you're the owner
        if (event.getSource().getEntity() instanceof Player player) {
            if (comp.getUUID(EMBALMING_FOR_PLAYER_UUID_KEY).equals(player.getUUID())) return;
        }

        event.setAmount(0.0F);
        event.setCanceled(true);
    }

    /* ~~~~~~~~~~~~~~~~~~~~~ HELPERS ~~~~~~~~~~~~~~~~~~~~~~ */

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

        if (level.getGameRules().getRule(RULE_KEEPINVENTORY).get()) {
            DoKeepInventoryEasterEgg(level, player);
            return;
        }

        // Capture the drops, and then clear the drop entities
        var drops = event.getDrops().stream().map(ItemEntity::getItem).toList();
        event.getDrops().clear();

        var cap = level.getCapability(EmbalmingCapability.CAPABILITY).orElseThrow(RuntimeException::new);
        var deathId = cap.pushDeath(drops);

        // Summon in the new 'corpse' entity. Let's see how this works.
        var corpse = new Mummy(level);
        corpse.setPos(player.getPosition(0.0F));
        corpse.setHealth(0.1F);
        corpse.setPersistenceRequired();
        corpse.setCustomName(GetMummyName(player).withStyle(ChatFormatting.GRAY));
        corpse.setCustomNameVisible(true);

        var comp = corpse.getPersistentData();
        comp.putUUID(EMBALMING_NBT_UUID_KEY, deathId);
        comp.putUUID(EMBALMING_FOR_PLAYER_UUID_KEY, player.getUUID());
        level.addFreshEntity(corpse);
    }

    /**
     * Handles the drops when the 'corpse' has been killed. Gets the death UUID and pops it from the capability - then
     * clears the mob's original drops and adds the drops from the death in its stead.
     *
     * @param event The parent living drops event
     */
    private static void HandleCorpseDrops(LivingDropsEvent event) {
        var entity = event.getEntity();
        // Assert that the entity is a corpse
        var comp = entity.getPersistentData();
        if (!comp.contains(EMBALMING_NBT_UUID_KEY)) return;
        // Get the capability to do the loot table lookup
        var level = entity.level();
        var cap = level.getCapability(EmbalmingCapability.CAPABILITY).orElseThrow(RuntimeException::new);
        // And then do the loot table lookup
        var deathId = comp.getUUID(EMBALMING_NBT_UUID_KEY);
        var drops = cap.popDeath(deathId);
        // Clear the mob's original drops ~now~ - whether we add the new drops or not is its own deal later
        event.getDrops().clear();
        // Advancement stuff :)
        var playerId = comp.getUUID(EMBALMING_FOR_PLAYER_UUID_KEY);
        var player = level.getPlayerByUUID(playerId);
        if (player instanceof ServerPlayer sPlayer) {
            if (event.getSource().is(FELL_OUT_OF_WORLD)) {
                GrantAdvancement(sPlayer, "mummy_voided_out");
                return;
            } else {
                GrantAdvancement(sPlayer, "grave_robbing");
            }
        }

        event.getDrops().addAll(drops.stream().map(stack -> new ItemEntity(level, entity.getX(), entity.getY(), entity.getZ(), stack)).toList());
    }

    private static void DoKeepInventoryEasterEgg(Level level, Player player) {
        var corpse = new Mummy(level);
        corpse.setPos(player.getPosition(0.0F));

        // Buffs >:}
        corpse.setHealth(corpse.getMaxHealth() * 3);
        corpse.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, -1, 4));
        corpse.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, -1, 1));

        corpse.setCustomName(GetMummyName(player).withStyle(ChatFormatting.GRAY));
        corpse.setCustomNameVisible(true);
        corpse.setPersistenceRequired();

        level.addFreshEntity(corpse);

        // TODO: advancement?
    }

    /**
     * Gets the composed component for the mummy named by the player.
     *
     * @param player The player whose mummy this is
     * @return The localized mummified name
     */
    private static MutableComponent GetMummyName(Player player) {
        var contents = new TranslatableContents("thicket.mummified.player", "", new Object[]{player.getGameProfile().getName()});
        try {
            return contents.resolve(null, player, 0);
        } catch (CommandSyntaxException e) {
            return Component.empty().append(e.getMessage());
        }
    }

    /**
     * Grants a Thicket advancement to the given player
     *
     * @param player         The (server) player to aware the advancement to
     * @param advancementKey The resource location path for the advancement
     */
    private static void GrantAdvancement(ServerPlayer player, String advancementKey) {
        var advancementId = new ResourceLocation(Thicket.MOD_ID, advancementKey);
        var advancement = player.server.getAdvancements().getAdvancement(advancementId);
        if (advancement == null) return;
        player.getAdvancements().award(advancement, advancementKey);
    }
}
