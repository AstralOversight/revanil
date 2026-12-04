package net.pm.revanil.references;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.JukeboxSong;
import net.minecraft.world.item.equipment.trim.TrimPattern;
import net.minecraft.world.level.block.ColorCollection;
import net.minecraft.world.level.block.entity.DecoratedPotPattern;
import net.pm.revanil.Revanil;

public class RItemIds {
    public static final ResourceKey<Item> IRON_UPGRADE_SMITHING_TEMPLATE = create("iron_upgrade_smithing_template");
    public static final ResourceKey<Item> GOLD_UPGRADE_SMITHING_TEMPLATE = create("gold_upgrade_smithing_template");
    public static final ResourceKey<Item> DIAMOND_UPGRADE_SMITHING_TEMPLATE = create("diamond_upgrade_smithing_template");
    public static final ResourceKey<Item> SOUL_STEEL_UPGRADE_SMITHING_TEMPLATE = create("soul_steel_upgrade_smithing_template");

    public static final ResourceKey<Item> MALACHITE_CHUNK = create("malachite_chunk");
    public static final ResourceKey<Item> HEMATITE_CHUNK = create("hematite_chunk");

    public static final ResourceKey<Item> SOUL_STEEL_INGOT = create("soul_steel_ingot");
    public static final ResourceKey<Item> SOUL_STEEL_NUGGET = create("soul_steel_nugget");
    public static final ResourceKey<Item> SOUL_STEEL_AXE = create("soul_steel_axe");
    public static final ResourceKey<Item> SOUL_STEEL_HOE = create("soul_steel_hoe");
    public static final ResourceKey<Item> SOUL_STEEL_PICKAXE = create("soul_steel_pickaxe");
    public static final ResourceKey<Item> SOUL_STEEL_SHOVEL = create("soul_steel_shovel");
    public static final ResourceKey<Item> SOUL_STEEL_SWORD = create("soul_steel_sword");
    public static final ResourceKey<Item> SOUL_STEEL_SPEAR = create("soul_steel_spear");
    public static final ResourceKey<Item> SOUL_STEEL_HELMET = create("soul_steel_helmet");
    public static final ResourceKey<Item> SOUL_STEEL_CHESTPLATE = create("soul_steel_chestplate");
    public static final ResourceKey<Item> SOUL_STEEL_LEGGINGS = create("soul_steel_leggings");
    public static final ResourceKey<Item> SOUL_STEEL_BOOTS = create("soul_steel_boots");
    public static final ResourceKey<Item> SOUL_STEEL_HORSE_ARMOR = create("soul_steel_horse_armor");
    public static final ResourceKey<Item> SOUL_STEEL_NAUTILUS_ARMOR = create("soul_steel_nautilus_armor");

    private static ResourceKey<Item> create(final String name) {
        return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Revanil.MOD_ID, name));
    }

    private static ResourceKey<Item> createPotterySherd(final ResourceKey<DecoratedPotPattern> sherd) {
        return sherd.dependent(Registries.ITEM, "_pottery_sherd");
    }

    private static ResourceKey<Item> createArmorTrimSmithingTemplate(final ResourceKey<TrimPattern> template) {
        return template.dependent(Registries.ITEM, "_armor_trim_smithing_template");
    }

    private static ResourceKey<Item> createMusicDisc(final ResourceKey<JukeboxSong> music) {
        return music.dependent(Registries.ITEM, (path) -> "music_disc_" + path);
    }

    private static ResourceKey<Item> createSpawnEgg(final ResourceKey<EntityType<?>> entity) {
        return entity.dependent(Registries.ITEM, "_spawn_egg");
    }

    private static ColorCollection<ResourceKey<Item>> createSimpleColored(final String baseName) {
        return ColorCollection.prefixWithColor(ColorCollection.create(baseName)).map(RItemIds::create);
    }
}
