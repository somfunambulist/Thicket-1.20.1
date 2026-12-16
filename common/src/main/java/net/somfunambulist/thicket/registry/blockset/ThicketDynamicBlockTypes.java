package net.somfunambulist.thicket.registry.blockset;

public enum ThicketDynamicBlockTypes {
    CARVING,
    BANISTER;

    @Override
    public String toString() {
        return this.name().toLowerCase();
    }
}
