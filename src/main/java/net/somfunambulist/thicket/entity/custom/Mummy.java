package net.somfunambulist.thicket.entity.custom;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.contents.LiteralContents;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.ZombieAttackGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Husk;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.somfunambulist.thicket.capability.emblaming.EmbalmingCapability;
import net.somfunambulist.thicket.entity.ModEntities;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

import static net.minecraft.world.damagesource.DamageTypes.FELL_OUT_OF_WORLD;
import static net.minecraft.world.damagesource.DamageTypes.LAVA;
import static net.minecraft.world.item.PlayerHeadItem.TAG_SKULL_OWNER;
import static net.somfunambulist.thicket.util.CommonProxy.GrantAdvancement;

public class Mummy extends Husk {
    protected boolean isDormant = false;
    protected UUID deathId = null;
    protected UUID playerId = null;

    public Mummy(EntityType<? extends Husk> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    /**
     * Creates and spawns a new mummy -- this mummy is set up with the deathId and associated playerId, but is also set
     * dormant, matches rotation with the player's, and is set to persist and have barely any health for easy item recovery
     *
     * @param player  The player that died
     * @param level   The level in which the player died
     * @param deathId The UUID of the deathId which is stored in EmbalmingCapability
     */
    public static void createForDeath(Player player, Level level, UUID deathId) {
        var mummy = new Mummy(ModEntities.MUMMY.get(), level);
        mummy.deathId = deathId;
        mummy.playerId = player.getUUID();

        mummy.setPos(player.getPosition(0.0F));

        mummy.setHealth(0.000001F);
        mummy.setPersistenceRequired();
        mummy.setCustomName(GetMummyName(player).withStyle(ChatFormatting.GRAY));
        mummy.setCustomNameVisible(true);

        // Clone the rotation to match the player's a bit :)
        mummy.setXRot(player.getXRot());
        mummy.setYRot(player.getYRot());
        mummy.setYHeadRot(player.getYHeadRot());
        mummy.setDormant(true);

        level.addFreshEntity(mummy);
    }

    /**
     * Creates and spawns a new mummy -- this mummy is *not* dormant, and in fact has extra health, an infinite
     * Strength 4 and Resistance poteion effect. Since the player has keep inventory on, the risk here is basically
     * none and since this mob doesn't have an associated deathId or playerId mapped to it, you can realistically
     * ignore it if you wanted to.
     *
     * @param player The player that died
     * @param level  The level in which the player died
     */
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
    }

    /**
     * Sets whether the mummy should lie dormant or not.
     * Upon call, it clears out all goals of the entity, and then re-registers them. This ensures that when the
     * dormancy state changes, the mummy behaves correctly - either wanders around, or doesn't.
     *
     * @param isDormant Whether the mummy should be still or not
     */
    public void setDormant(boolean isDormant) {
        this.isDormant = isDormant;
        this.goalSelector.removeAllGoals((g) -> true);
        this.registerGoals();
    }

    public boolean isDormant() {return this.isDormant;}

    @Override
    protected void registerGoals() {
        if (this.isDormant()) return;

        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(2, new ZombieAttackGoal(this, 1.0D, false));
        this.goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(
                this, Player.class, true, (e) -> e.level().getDifficulty() != Difficulty.PEACEFUL)
        );
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag comp) {
        super.addAdditionalSaveData(comp);
        comp.putBoolean("IsDormant", this.isDormant());
        if (this.deathId != null) comp.putUUID("DeathID", this.deathId);
        if (this.playerId != null) comp.putUUID("PlayerID", this.playerId);
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag comp) {
        super.readAdditionalSaveData(comp);
        this.setDormant(comp.getBoolean("IsDormant"));
        this.deathId = comp.hasUUID("DeathID") ? comp.getUUID("DeathID") : null;
        this.playerId = comp.hasUUID("PlayerID") ? comp.getUUID("PlayerID") : null;
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amt) {
        if (this.deathId == null || this.playerId == null) return super.hurt(source, amt);
        if (source.is(LAVA) || source.is(FELL_OUT_OF_WORLD)) return super.hurt(source, amt);

        if (source.getEntity() instanceof Player player) {
            if (this.playerId.equals(player.getUUID())) return super.hurt(source, amt);
        }

        return false;
    }

    @Override
    protected void dropAllDeathLoot(@NotNull DamageSource damageSource) {
        if (this.deathId == null) return;

        var cap = this.level().getCapability(EmbalmingCapability.CAPABILITY).orElseThrow(RuntimeException::new);
        var drops = cap.popDeath(this.deathId);
        drops.stream().map(stack -> new ItemEntity(this.level(), this.getX(), this.getY(), this.getZ(), stack)).forEach(x -> level().addFreshEntity(x));

        // Head skull and advancement grants - both rely on a player
        if (this.playerId == null) return;
        var player = this.level().getPlayerByUUID(this.playerId);

        var head = this.getSkullFor(player);
        if (!head.isEmpty()) {
            var itemEnt = new ItemEntity(this.level(), this.getX(), this.getY(), this.getZ(), head);
            level().addFreshEntity(itemEnt);
        }

        if (player instanceof ServerPlayer sPlayer) {
            if (damageSource.is(FELL_OUT_OF_WORLD)) {
                GrantAdvancement(sPlayer, "mummy_burial_void");
            } else if (damageSource.is(LAVA)) {
                GrantAdvancement(sPlayer, "mummy_burial_lava");
            } else {
                GrantAdvancement(sPlayer, "mummy_grave_robbing");
            }
        }
    }

    @Override
    public void thunderHit(@NotNull ServerLevel pLevel, @NotNull LightningBolt pLightning) {
        super.thunderHit(pLevel, pLightning);
        this.setDormant(false);
    }

    @Override
    public boolean canBeLeashed(@NotNull Player _unused) {
        return this.isDormant() && !this.isLeashed();
    }

    @Override
    public boolean isPreventingPlayerRest(@NotNull Player _unused) {
        return false;
    }

    @Override
    protected boolean convertsInWater() {
        return false;
    }

    @NotNull
    @Override
    protected SoundEvent getAmbientSound() {
        return this.isDormant() ? SoundEvents.EMPTY : SoundEvents.HUSK_AMBIENT;
    }

    @NotNull
    @Override
    protected SoundEvent getHurtSound(@NotNull DamageSource __unused) {
        return this.isDormant() ? SoundEvents.EMPTY : SoundEvents.HUSK_HURT;
    }

    @NotNull
    @Override
    protected SoundEvent getDeathSound() {
        return this.isDormant() ? SoundEvents.EMPTY : SoundEvents.HUSK_DEATH;
    }

    @NotNull
    @Override
    protected SoundEvent getStepSound() {
        return this.isDormant() ? SoundEvents.EMPTY : SoundEvents.HUSK_STEP;
    }

    @Override
    protected void doUnderWaterConversion() {}

    @Override
    public void setBaby(boolean __unused) {}

    @Override
    protected void pickUpItem(@NotNull ItemEntity __unused) {}

    @Override
    protected boolean shouldDespawnInPeaceful() {
        return false;
    }

    @Override
    protected void addBehaviourGoals() {}

    @NotNull
    private ItemStack getSkullFor(Player player) {
        if (this.playerId == null) return ItemStack.EMPTY;

        var stack = new ItemStack(Items.PLAYER_HEAD);
        var tag = stack.getOrCreateTag();
        var playerName = player.getGameProfile().getName();
        tag.putString(TAG_SKULL_OWNER, playerName);
        stack.setTag(tag);

        try {
            var name = new LiteralContents(playerName + "'s Head");
            stack.setHoverName(name.resolve(null, this, 0));
        } catch (CommandSyntaxException e) {
            stack.resetHoverName();
        }

        return stack;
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
