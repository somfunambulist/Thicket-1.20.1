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
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Husk;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.somfunambulist.thicket.Thicket;
import net.somfunambulist.thicket.capability.emblaming.EmbalmingCapability;
import net.somfunambulist.thicket.effect.ModEffects;

import java.util.UUID;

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

        var comp = entity.getPersistentData();
        if (!comp.contains(EMBALMING_NBT_UUID_KEY)) return;

        // Allow player damage to count here.
        if (event.getSource().getEntity() instanceof Player) return;
        if (event.getSource().is(FELL_OUT_OF_WORLD)) return;

        event.setCanceled(true);
        event.setAmount(0.0F);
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
        var husk = new Husk(EntityType.HUSK, level);
        husk.setPos(player.getPosition(0.0F));
        husk.setHealth(0.1F);
        husk.setPersistenceRequired();
        husk.setCustomName(GetMummyName(player).withStyle(ChatFormatting.GRAY));
        husk.setCustomNameVisible(true);

        var comp = husk.getPersistentData();
        comp.putUUID(EMBALMING_NBT_UUID_KEY, deathId);
        comp.putUUID(EMBALMING_FOR_PLAYER_UUID_KEY, player.getUUID());
        level.addFreshEntity(husk);
    }

    /**
     * Handles the drops when the 'corpse' has been killed. Gets the death UUID and pops it from the capability - then
     * clears the mob's original drops and adds the drops from the death in its stead.
     *
     * @param event The parent living drops event
     */
    private static void HandleCorpseDrops(LivingDropsEvent event) {
        var entity = event.getEntity();

        var comp = entity.getPersistentData();
        if (!comp.contains(EMBALMING_NBT_UUID_KEY)) return;

        var level = entity.level();
        var cap = level.getCapability(EmbalmingCapability.CAPABILITY).orElseThrow(RuntimeException::new);

        var deathId = comp.getUUID(EMBALMING_NBT_UUID_KEY);
        var drops = cap.popDeath(deathId);

        // Wait to do the out of world easter egg until we've cleared the drops from the capability. They're gone Jim :(
        if (event.getSource().is(FELL_OUT_OF_WORLD)) {
            HandleOutOfWorldEasterEgg(level, comp.getUUID(EMBALMING_FOR_PLAYER_UUID_KEY));
            return;
        }

        event.getDrops().clear();
        event.getDrops().addAll(drops.stream().map(stack -> new ItemEntity(level, entity.getX(), entity.getY(), entity.getZ(), stack)).toList());
    }

    /**
     * Fired when the corpse has fallen out of the world. Grabs the Player by the UUID stored on the corpse, and grants
     * the advancement respectively
     *
     * @param level    The level belonging to the corpse
     * @param playerId The UUID for the player whose corpse this is
     */
    private static void HandleOutOfWorldEasterEgg(Level level, UUID playerId) {
        if (!(level.getPlayerByUUID(playerId) instanceof ServerPlayer player)) return;

        var advancementId = new ResourceLocation(Thicket.MOD_ID, "mummy_voided_out");
        var advancement = player.server.getAdvancements().getAdvancement(advancementId);
        if (advancement == null) return;

        player.getAdvancements().award(advancement, "mummy_voided_out");
    }

    private static void DoKeepInventoryEasterEgg(Level level, Player player) {
        var husk = new Husk(EntityType.HUSK, level);
        husk.setPos(player.getPosition(0.0F));

        // Buffs >:}
        husk.setHealth(husk.getMaxHealth() * 3);
        husk.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, -1, 4));
        husk.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, -1, 4));
        husk.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, -1, 4));

        husk.setCustomName(GetMummyName(player).withStyle(ChatFormatting.GRAY));
        husk.setCustomNameVisible(true);
        husk.setPersistenceRequired();

        level.addFreshEntity(husk);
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
}
