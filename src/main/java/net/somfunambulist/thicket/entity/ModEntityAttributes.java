package net.somfunambulist.thicket.entity;

import net.minecraft.world.entity.monster.Husk;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;

import net.somfunambulist.thicket.Thicket;

@EventBusSubscriber(modid = Thicket.MOD_ID, bus = Bus.MOD)
public final class ModEntityAttributes {
    @SubscribeEvent
    public static void onAttributeCreation(EntityAttributeCreationEvent event) {
        event.put(ModEntities.MUMMY.get(), Husk.createAttributes().build());
    }
}
