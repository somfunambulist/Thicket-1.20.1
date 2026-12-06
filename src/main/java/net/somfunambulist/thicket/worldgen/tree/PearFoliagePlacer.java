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
                                 @NotNull FoliageAttachment attachment,
                                 int foliageHeight,
                                 int foliageRadius,
                                 int offset) {
        for (var y = 0; y < height; y++) {
            var vertPos = y / (float) Math.max(1, height - 1);
            var radFlr = Mth.floor(getLayerRadius(vertPos, foliageRadius));

            for (var x = -radFlr; x <= radFlr; x++) {
                for (var z = -radFlr; z <= radFlr; z++) {
                    var corner = Math.abs(x) == radFlr && Math.abs(z) == radFlr;
                    if (corner && shouldOmitCorner(vertPos, radFlr, random)) continue;

                    var pos = attachment.pos().above(y + offset).offset(x, 0, z);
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

    private boolean shouldOmitCorner(float vertPos, int radius, RandomSource random) {
        // TODO: stop making assumptions on radius.
        if (radius == 2) {
            if (vertPos > 0.1f && vertPos < 0.3f) return random.nextBoolean();
            return true;
        }

        if (radius == 1) {
            if (vertPos >= 0.7f) return random.nextBoolean();
        }

        return false;
    }

    private float getLayerRadius(float vertPos, int foliageRadius) {
        if (vertPos >= 0.8f) return Mth.lerp(((vertPos - 0.8f) / 0.2f), foliageRadius * 0.5f, 0);
        if (vertPos >= 0.5f) return foliageRadius * 0.5f;
        return foliageRadius;
    }

    private float smoothstep(float t) {
        return t * t * (3.0f - 2.0f * t);
    }
}
