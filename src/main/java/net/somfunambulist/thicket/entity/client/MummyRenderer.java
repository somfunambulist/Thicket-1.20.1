package net.somfunambulist.thicket.entity.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HuskRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.Zombie;
import net.somfunambulist.thicket.Thicket;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nonnull;

public class MummyRenderer extends HuskRenderer {
    private static final ResourceLocation TEXTURE = new ResourceLocation(Thicket.MOD_ID, "textures/entity/mummy.png");

    public MummyRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Nonnull
    @Override
    public ResourceLocation getTextureLocation(@NotNull Zombie _unused) {
        return TEXTURE;
    }
}
