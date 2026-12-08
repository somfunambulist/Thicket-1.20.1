package net.somfunambulist.thicket.worldgen.tree;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.somfunambulist.thicket.worldgen.ModFeatures;
import org.jetbrains.annotations.NotNull;

public class PearFoliagePlacer extends FoliagePlacer {
    public static final Codec<PearFoliagePlacer> CODEC = RecordCodecBuilder.create(instance -> foliagePlacerParts(instance).and(IntProvider.codec(1, 16).fieldOf("height").forGetter(placer -> placer.height)).apply(instance, PearFoliagePlacer::new));

    private final IntProvider height;

    public PearFoliagePlacer(IntProvider radius, IntProvider offset, IntProvider height) {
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
        return this.height.sample(random);
    }

    @Override
    protected void createFoliage(@NotNull LevelSimulatedReader level,
                                 @NotNull FoliageSetter foliageSetter,
                                 @NotNull RandomSource random,
                                 @NotNull TreeConfiguration config,
                                 int trunkHeight,
                                 @NotNull FoliageAttachment attachment,
                                 int foliageHeight,
                                 int foliageRadius,
                                 int offset) {

        for (var y = 0; y < foliageHeight; y++) {
            var vertPos = y / (float) Math.max(1, foliageHeight - 1);
            var radFlr = Mth.floor(getLayerRadius(vertPos, foliageRadius));

            for (var x = -radFlr; x <= radFlr; x++) {
                for (var z = -radFlr; z <= radFlr; z++) {
                    if (isCorner(x, z, radFlr) && shouldOmitCorner(y, vertPos, foliageHeight, random)) continue;
                    // The -3 offset here is to ensure the trunk is slightly encompassed by the canopy
                    var pos = attachment.pos().above(y + offset - 3).offset(x, 0, z);
                    tryPlaceLeaf(level, foliageSetter, random, config, pos);
                }
            }
        }
    }

    @Override
    protected boolean shouldSkipLocation(@NotNull RandomSource random,
                                         int x,
                                         int y,
                                         int z,
                                         int radius,
                                         boolean giantTrunk) {
        return false;
    }

    private boolean shouldOmitCorner(int y, float vertPos, int foliageHeight, RandomSource random) {
        var lowerRandomLayer = Math.round((foliageHeight - 1) * 0.2f);
        var upperRandomLayer = foliageHeight - 2;
        if (y == lowerRandomLayer || y == upperRandomLayer) return random.nextBoolean();
        return vertPos < 0.5f;
    }

    private float getLayerRadius(float vertPos, int foliageRadius) {
        if (vertPos >= 1.0f) return 0;
        if (vertPos >= 0.5f) return foliageRadius * 0.5f;
        return foliageRadius;
    }

    private boolean isCorner(int x, int z, int radius) {
        var cornerCut = Math.max(1, radius / 2);
        return Math.abs(x) + Math.abs(z) > (2 * radius - cornerCut);
    }
}
