package net.somfunambulist.thicket.event;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.entity.living.LivingUseTotemEvent;
import net.minecraftforge.event.entity.living.LootingLevelEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.somfunambulist.thicket.Thicket;
import net.somfunambulist.thicket.capability.emblaming.EmbalmingCapability;
import net.somfunambulist.thicket.effect.ModEffects;
import net.somfunambulist.thicket.entity.custom.Mummy;
import net.somfunambulist.thicket.item.ModItems;
import net.somfunambulist.thicket.item.custom.AnointingOilItem;

import javax.annotation.Nullable;

import static net.minecraft.world.level.GameRules.RULE_KEEPINVENTORY;
import static net.somfunambulist.thicket.util.CommonProxy.GrantAdvancement;
import static net.somfunambulist.thicket.util.EnchantmentUtils.hasBlacklistedEnchantment;

@Mod.EventBusSubscriber(modid = Thicket.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ModEvents {
    @SubscribeEvent
    public static void addCustomTrades(VillagerTradesEvent event) {
        if (event.getType() == VillagerProfession.CLERIC) {
            var trades = event.getTrades();

            trades.get(3).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(ModItems.MYRRH_RESIN.get(), 3),
                    new ItemStack(Items.EMERALD, 1),
                    16, 12, 0.05f));

            trades.get(3).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(ModItems.FRANKINCENSE_RESIN.get(), 3),
                    new ItemStack(Items.EMERALD, 1),
                    16, 12, 0.05f));
        }
        if (event.getType() == VillagerProfession.FARMER) {
            var trades = event.getTrades();

            trades.get(2).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 1),
                    new ItemStack(ModItems.PEAR.get(), 4),
                    16, 5, 0.05f));
        }
    }

    public static InteractionResult onRightClickEntity(Player player,
                                                       Level level,
                                                       InteractionHand hand,
                                                       Entity entity,
                                                       @Nullable EntityHitResult entityHitResult) {
        if (player.isSpectator()) return InteractionResult.PASS;
        var stack = player.getItemInHand(hand);
        var item = stack.getItem();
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
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        // Obvious check for the effect on the player
        var effect = player.getEffect(ModEffects.EMBALMING_EFFECT.get());
        if (effect == null) return;
        // If the world has keep inventory, we have a special case :D
        var level = player.level();
        if (level.getGameRules().getRule(RULE_KEEPINVENTORY).get()) {
            Mummy.createForKeepInvEasterEgg(player, level);
            return;
        }
        // Capture the drops, and then clear the drop entities
        var drops = event.getDrops().stream().map(ItemEntity::getItem).toList();
        event.getDrops().clear();
        // Store the drops in the capability
        var cap = level.getCapability(EmbalmingCapability.CAPABILITY).orElseThrow(RuntimeException::new);
        var deathId = cap.pushDeath(drops);
        // Finally create our boi
        Mummy.createForDeath(player, level, deathId);
    }

    @SubscribeEvent
    public static void onTotemConsumed(LivingUseTotemEvent event) {
        var entity = event.getEntity();
        var effect = entity.getEffect(ModEffects.EMBALMING_EFFECT.get());
        if (effect == null) return;

        event.setCanceled(true);
        // Act like we consume the totem
        event.getTotem().shrink(1);
        entity.level().broadcastEntityEvent(entity, (byte)35);

        if (entity instanceof ServerPlayer sPlayer) {
            GrantAdvancement(sPlayer, "interception");
        }
    }
}