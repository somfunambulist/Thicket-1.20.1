package net.somfunambulist.thicket.worldgen.tree;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.somfunambulist.thicket.worldgen.ModFeatures;
import org.jetbrains.annotations.NotNull;

public class PearFoliagePlacer extends FoliagePlacer {
    public static final Codec<PearFoliagePlacer> CODEC = RecordCodecBuilder.create(instance -> foliagePlacerParts(instance).and(Codec.intRange(1, 16).fieldOf("height").forGetter(placer -> placer.height)).apply(instance, PearFoliagePlacer::new));

    private final int height;

    public PearFoliagePlacer(IntProvider radius, IntProvider offset, int height) {
        super(radius, offset);
        this.height = height;
    }

    @Override
    @NotNull
    protected FoliagePlacerType<?> type() {
        return ModFeatures.PEAR_FOLIAGE_PLACER_TYPE.get();
    }

    @Override
    public int foliageHeight(@NotNull RandomSource random, int trunkHeight, @NotNull TreeConfiguration config) {
        return this.height;
    }

    @Override
    protected void createFoliage(@NotNull LevelSimulatedReader level,
                                 @NotNull FoliageSetter foliageSetter,
                                 @NotNull RandomSource random,
                                 @NotNull TreeConfiguration config,
                                 int trunkHeight,
                                 FoliageAttachment attachment,
                                 int foliageHeight,
                                 int foliageRadius,
                                 int offset) {


        var center = attachment.pos();
        for (var layer = 0; layer <= foliageHeight; layer++) {
            // Progress from the narrow top toward the broad bottom.
            var progress = (float) layer / foliageHeight;
            var profile = progress < 0.65F ? progress / 0.65F : 1.0F - ((progress - 0.65F) / 0.35F) * 0.35F;
            var radius = Math.round(foliageRadius * profile);

//            var x = (float) layer / foliageHeight;
//            var profile = (float) Math.sin(x * Math.PI / 2.0);
//
//            var radius = Math.round(foliageRadius * profile);
//
            if (layer == foliageHeight) {
                radius = Math.max(1, foliageRadius - 1);
            }

            var layerPos = center.below(layer - offset);
            this.placeLeavesRow(level, foliageSetter, random, config, layerPos, radius, 0, attachment.doubleTrunk());
        }
    }

    @Override
    protected boolean shouldSkipLocation(@NotNull RandomSource random,
                                         int x,
                                         int y,
                                         int z,
                                         int radius,
                                         boolean giantTrunk) {
        // Make sure the edges are round rather than blocky/square
        return x * x + z * z > radius * radius;
    }
}
