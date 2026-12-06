package net.somfunambulist.thicket.entity.custom;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Husk;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.somfunambulist.thicket.Thicket;
import net.somfunambulist.thicket.capability.emblaming.EmbalmingCapability;
import net.somfunambulist.thicket.entity.ModEntities;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

import static net.minecraft.world.damagesource.DamageTypes.FELL_OUT_OF_WORLD;

public class Mummy extends Husk {
    private static final String EMBALMING_NBT_UUID_KEY = Thicket.MOD_ID + "_embalming_death_uuid";
    private static final String EMBALMING_FOR_PLAYER_UUID_KEY = Thicket.MOD_ID + "_embalming_for_player";

    public Mummy(EntityType<? extends Husk> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    public static void createForDeath(Player player, Level level, UUID deathId) {
        var mummy = new Mummy(ModEntities.MUMMY.get(), level);
        mummy.setHealth(0.1F);
        mummy.setPersistenceRequired();
        mummy.setCustomName(GetMummyName(player).withStyle(ChatFormatting.GRAY));
        mummy.setCustomNameVisible(true);
        mummy.setPos(player.getPosition(0.0F));
        mummy.setXRot(player.getXRot());
        mummy.setYRot(player.getYRot());
        mummy.setYHeadRot(player.getYHeadRot());
        mummy.setNoAi(true);

        var comp = mummy.getPersistentData();
        comp.putUUID(EMBALMING_NBT_UUID_KEY, deathId);
        comp.putUUID(EMBALMING_FOR_PLAYER_UUID_KEY, player.getUUID());

        level.addFreshEntity(mummy);
    }

    public static void createForKeepInvEasterEgg(Player player, Level level) {
        var mummy = new Mummy(ModEntities.MUMMY.get(), level);
        mummy.setPos(player.getPosition(0.0F));

        // Buffs >:}
        mummy.setHealth(mummy.getMaxHealth() * 3);
        mummy.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, -1, 4));
        mummy.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, -1, 1));

        mummy.setCustomName(GetMummyName(player).withStyle(ChatFormatting.GRAY));
        mummy.setCustomNameVisible(true);
        mummy.setPersistenceRequired();

        level.addFreshEntity(mummy);
        // TODO: Advancements?
    }

    @Override
    public boolean hurt(DamageSource source, float amt) {
        if (source.is(FELL_OUT_OF_WORLD)) return super.hurt(source, amt);

        var comp = this.getPersistentData();
        if (!comp.hasUUID(EMBALMING_FOR_PLAYER_UUID_KEY)) return super.hurt(source, amt);

        if (source.getEntity() instanceof Player player) {
            if (comp.getUUID(EMBALMING_FOR_PLAYER_UUID_KEY).equals(player.getUUID())) {
                return super.hurt(source, amt);
            }
        }

        return false;
    }

    @Override
    protected void dropAllDeathLoot(@NotNull DamageSource damageSource) {
        var comp = this.getPersistentData();
        var deathId = comp.getUUID(EMBALMING_NBT_UUID_KEY);

        var playerId = comp.getUUID(EMBALMING_FOR_PLAYER_UUID_KEY);
        var player = level().getPlayerByUUID(playerId);

        var cap = this.level().getCapability(EmbalmingCapability.CAPABILITY).orElseThrow(RuntimeException::new);
        var drops = cap.popDeath(deathId);

        if (player instanceof ServerPlayer sPlayer) {
            if (damageSource.is(FELL_OUT_OF_WORLD)) {
                GrantAdvancement(sPlayer, "mummy_voided_out");
                return;
            } else {
                GrantAdvancement(sPlayer, "grave_robbing");
            }
        }

        drops.stream().map(stack -> new ItemEntity(this.level(), this.getX(), this.getY(), this.getZ(), stack))
             .forEach(x -> level().addFreshEntity(x));
    }

    @Override
    public void thunderHit(ServerLevel pLevel, LightningBolt pLightning) {
        super.thunderHit(pLevel, pLightning);
        this.setNoAi(false);
    }

    @Override
    protected boolean convertsInWater() {
        return false;
    }

    @Override
    protected void doUnderWaterConversion() {}

    @Override
    public void setBaby(boolean __unused) {}

    @Override
    protected void pickUpItem(@NotNull ItemEntity __unused) {}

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
