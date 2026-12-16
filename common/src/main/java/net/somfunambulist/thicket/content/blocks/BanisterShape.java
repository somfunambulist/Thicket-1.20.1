package net.somfunambulist.thicket.content.blocks;

import net.minecraft.util.StringRepresentable;

public enum BanisterShape implements StringRepresentable {
    BASIC,
    SLOPE;

    @Override
    public String toString() {
        return this.name().toLowerCase();
    }

    @Override
    public String getSerializedName() {
        return this.name().toLowerCase();
    }
}
