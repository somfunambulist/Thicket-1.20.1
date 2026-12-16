package net.somfunambulist.thicket.registry.blockset;

import java.util.Locale;

public enum ThicketDynamicBlockTypes {
    CARVING,
    BANISTER;

    @Override
    public String toString() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
}
