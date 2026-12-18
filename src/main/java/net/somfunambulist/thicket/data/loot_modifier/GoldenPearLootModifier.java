package net.somfunambulist.thicket.data.loot_modifier;

import com.google.common.base.Suppliers;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;
import net.somfunambulist.thicket.item.ModItems;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

public class GoldenPearLootModifier extends LootModifier {
    public static final Supplier<Codec<GoldenPearLootModifier>> CODEC = Suppliers.memoize(() -> RecordCodecBuilder.create(inst -> codecStart(inst)
            .and(ExtraCodecs.NON_NEGATIVE_INT.fieldOf("max_per_chest").forGetter(m -> m.maxPerChest))
            .apply(inst, GoldenPearLootModifier::new)
    ));


    private final int maxPerChest;

    public GoldenPearLootModifier(LootItemCondition[] conditionsIn,
                                  final int maxPerChestIn) {
        super(conditionsIn);
        this.maxPerChest = maxPerChestIn;
    }

    @Override
    protected @NotNull ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot,
                                                          LootContext context) {
        if (maxPerChest == 0) return generatedLoot;

        var qty = context.getRandom().nextInt(maxPerChest + 1);
        if (qty == 0) return generatedLoot;

        generatedLoot.add(new ItemStack(ModItems.GOLDEN_PEAR.get(), qty));
        return generatedLoot;
    }

    @Override
    public Codec<? extends IGlobalLootModifier> codec() {
        return CODEC.get();
    }
}
