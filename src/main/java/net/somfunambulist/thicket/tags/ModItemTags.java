package net.somfunambulist.thicket.tags;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.somfunambulist.thicket.Thicket;

public class ModItemTags {

    public static final TagKey<Item> POCKET_KNIVES = TagKey.create(Registries.ITEM, Thicket.modPrefix("pocket_knives"));
    public static final TagKey<Item> HAZEL_LOGS = TagKey.create(Registries.ITEM, Thicket.modPrefix("hazel_logs"));
    public static final TagKey<Item> MYRRH_LOGS = TagKey.create(Registries.ITEM, Thicket.modPrefix("myrrh_logs"));
    public static final TagKey<Item> BOSWELLIA_LOGS = TagKey.create(Registries.ITEM, Thicket.modPrefix("boswellia_logs"));
    public static final TagKey<Item> SASSAFRAS_LOGS = TagKey.create(Registries.ITEM, Thicket.modPrefix("sassafras_logs"));
    public static final TagKey<Item> PEAR_LOGS = TagKey.create(Registries.ITEM, Thicket.modPrefix("pear_logs"));

}
