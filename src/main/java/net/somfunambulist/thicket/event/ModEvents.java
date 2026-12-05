package net.somfunambulist.thicket.event;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Husk;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.entity.living.LootingLevelEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.somfunambulist.thicket.Thicket;
import net.somfunambulist.thicket.capability.emblaming.EmbalmingCapability;
import net.somfunambulist.thicket.effect.ModEffects;
import net.somfunambulist.thicket.item.ModItems;
import net.somfunambulist.thicket.item.custom.AnointingOilItem;

import javax.annotation.Nullable;
import java.util.List;
import java.util.UUID;

import static net.somfunambulist.thicket.util.EnchantmentUtils.hasBlacklistedEnchantment;

@Mod.EventBusSubscriber(modid = Thicket.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ModEvents {

    @SubscribeEvent
    public static void addCustomTrades(VillagerTradesEvent event) {
        if (event.getType() == VillagerProfession.CLERIC) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

            trades.get(3).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(ModItems.MYRRH_RESIN.get(), 3),
                    new ItemStack(Items.EMERALD, 1),
                    16, 12, 0.05f));

            trades.get(3).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(ModItems.FRANKINCENSE_RESIN.get(), 3),
                    new ItemStack(Items.EMERALD, 1),
                    16, 12, 0.05f));
        }
    }

    public static InteractionResult onRightClickEntity(Player player,
                                                       Level level,
                                                       InteractionHand hand,
                                                       Entity entity,
                                                       @Nullable EntityHitResult entityHitResult) {
        if (player.isSpectator()) return InteractionResult.PASS;
        ItemStack stack = player.getItemInHand(hand);
        Item item = stack.getItem();
        if (item instanceof AnointingOilItem oilItem) {
            var res = oilItem.doInteract(stack, player, entity, hand);
            if (res.consumesAction()) return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        var res = onRightClickEntity(event.getEntity(), event.getLevel(),
                                     event.getHand(), event.getTarget(), null);
        if (res != InteractionResult.PASS) {
            event.setCanceled(true);
            event.setCancellationResult(res);
        }
    }


    @SubscribeEvent
    public static void bountyPotionEffectModification(LootingLevelEvent event) {
        if (event.getDamageSource() == null) return;

        var attacker = event.getDamageSource().getDirectEntity();
        if (!(attacker instanceof LivingEntity living)) return;
        if (hasBlacklistedEnchantment(living.getMainHandItem())) return;

        var effect = living.getEffect(ModEffects.BOUNTY_EFFECT.get());
        if (effect == null) return;

        var potionLvl = effect.getAmplifier() + 1;
        event.setLootingLevel(event.getLootingLevel() + potionLvl);
    }

    @SubscribeEvent
    public static void embalmingDeathEvent(LivingDropsEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            StorePlayerDrops(event, player);
        } else {
            HandleCorpseDrop(event);
        }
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
        cap.pushDeath(player, drops);

        // Summon in the new 'corpse' entity. Let's see how this works.
        var husk = new Husk(EntityType.HUSK, level);
        husk.setPos(player.getPosition(0.0F));
        husk.setHealth(0.1F);
        husk.setPersistenceRequired();
        husk.setCustomName(player.getDisplayName().plainCopy().withStyle(ChatFormatting.DARK_GRAY));

        var comp = husk.getPersistentData();
        comp.putString("embalming_corpse_for", player.getUUID().toString());
        level.addFreshEntity(husk);
    }

    private static void HandleCorpseDrop(LivingDropsEvent event) {
        var entity = event.getEntity();

        var comp = entity.getPersistentData();
        if (!comp.contains("embalming_corpse_for")) return;

        var level = entity.level();
        var playerId = UUID.fromString(comp.getString("embalming_corpse_for"));
        var cap = level.getCapability(EmbalmingCapability.CAPABILITY).orElseThrow(RuntimeException::new);

        var drops = cap.popDeath(playerId);
        event.getDrops().clear();
        event.getDrops().addAll(drops.stream().map(stack -> new ItemEntity(level, entity.getX(), entity.getY(), entity.getZ(), stack)).toList());
    }
}