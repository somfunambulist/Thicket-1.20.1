package net.somfunambulist.thicket.entity.custom;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Husk;
import net.minecraft.world.level.Level;
import net.somfunambulist.thicket.entity.ModEntities;

public class Mummy extends Husk {
    public Mummy(EntityType<? extends Husk> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    public Mummy(Level level) {
        super(ModEntities.MUMMY.get(), level);
    }
}
