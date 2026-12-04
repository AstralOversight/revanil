package net.pm.revanil.world.item;

import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.pm.revanil.references.RBlockItemIds;
import net.pm.revanil.references.RItemIds;
import net.pm.revanil.world.item.component.RConsumables;
import net.pm.revanil.world.item.component.RFoods;
import net.pm.revanil.world.level.block.RBlocks;

import java.util.function.BiFunction;
import java.util.function.Function;

public class RItems {

    public static final Item IRON_UPGRADE_SMITHING_TEMPLATE = registerItem(RItemIds.IRON_UPGRADE_SMITHING_TEMPLATE, SmithingTemplateItems::createIronUpgrade, new Item.Properties());
    public static final Item GOLD_UPGRADE_SMITHING_TEMPLATE = registerItem(RItemIds.GOLD_UPGRADE_SMITHING_TEMPLATE, SmithingTemplateItems::createGoldUpgrade, new Item.Properties());
    public static final Item DIAMOND_UPGRADE_SMITHING_TEMPLATE = registerItem(RItemIds.DIAMOND_UPGRADE_SMITHING_TEMPLATE, SmithingTemplateItems::createDiamondUpgrade, new Item.Properties());
    public static final Item SOUL_STEEL_UPGRADE_SMITHING_TEMPLATE = registerItem(RItemIds.SOUL_STEEL_UPGRADE_SMITHING_TEMPLATE, SmithingTemplateItems::createDiamondUpgrade, new Item.Properties());

    public static final Item MALACHITE_BLOCK = registerBlock(RBlockItemIds.MALACHITE_BLOCK, RBlocks.MALACHITE_BLOCK);
    public static final Item MALACHITE_CHUNK = registerItem(RItemIds.MALACHITE_CHUNK, Item::new, new Item.Properties());
    public static final Item HEMATITE_BLOCK = registerBlock(RBlockItemIds.HEMATITE_BLOCK, RBlocks.HEMATITE_BLOCK);
    public static final Item HEMATITE_CHUNK = registerItem(RItemIds.HEMATITE_CHUNK, Item::new, new Item.Properties());

    public static final Item SOUL_STEEL_INGOT = registerItem(RItemIds.SOUL_STEEL_INGOT, Item::new, new Item.Properties());
    public static final Item SOUL_STEEL_NUGGET = registerItem(RItemIds.SOUL_STEEL_NUGGET, Item::new, new Item.Properties());
    public static final Item SOUL_STEEL_BLOCK = registerBlock(RBlockItemIds.SOUL_STEEL_BLOCK, RBlocks.SOUL_STEEL_BLOCK);
    public static final Item SOUL_STEEL_AXE = registerItem(RItemIds.SOUL_STEEL_AXE, Item::new, new Item.Properties());
    public static final Item SOUL_STEEL_HOE = registerItem(RItemIds.SOUL_STEEL_HOE, Item::new, new Item.Properties());
    public static final Item SOUL_STEEL_PICKAXE = registerItem(RItemIds.SOUL_STEEL_PICKAXE, Item::new, new Item.Properties());
    public static final Item SOUL_STEEL_SHOVEL = registerItem(RItemIds.SOUL_STEEL_SHOVEL, Item::new, new Item.Properties());
    public static final Item SOUL_STEEL_SWORD = registerItem(RItemIds.SOUL_STEEL_SWORD, Item::new, new Item.Properties());
    public static final Item SOUL_STEEL_SPEAR = registerItem(RItemIds.SOUL_STEEL_SPEAR, Item::new, new Item.Properties());
    public static final Item SOUL_STEEL_HELMET = registerItem(RItemIds.SOUL_STEEL_HELMET, Item::new, new Item.Properties());
    public static final Item SOUL_STEEL_CHESTPLATE = registerItem(RItemIds.SOUL_STEEL_CHESTPLATE, Item::new, new Item.Properties());
    public static final Item SOUL_STEEL_LEGGINGS = registerItem(RItemIds.SOUL_STEEL_LEGGINGS, Item::new, new Item.Properties());
    public static final Item SOUL_STEEL_BOOTS = registerItem(RItemIds.SOUL_STEEL_BOOTS, Item::new, new Item.Properties());
    public static final Item SOUL_STEEL_HORSE_ARMOR = registerItem(RItemIds.SOUL_STEEL_HORSE_ARMOR, Item::new, new Item.Properties());
    public static final Item SOUL_STEEL_NAUTILUS_ARMOR = registerItem(RItemIds.SOUL_STEEL_NAUTILUS_ARMOR, Item::new, new Item.Properties());

    private static Item registerItem(final ResourceKey<Item> id, final Function<Item.Properties, Item> itemFactory, final Item.Properties properties) {
        Item item = itemFactory.apply(properties.setId(id));
        if (item instanceof BlockItem blockItem) {
            blockItem.registerBlocks(Item.BY_BLOCK, item);
        }

        return Registry.register(BuiltInRegistries.ITEM, id, item);
    }

    private static Item registerBlock(final BlockItemId id, final Block block) {
        return registerBlock(id, block, new Item.Properties());
    }

    private static Item registerBlock(final BlockItemId id, final Block block, final Item.Properties properties) {
        return registerBlock(id, block, BlockItem::new, properties);
    }

    private static Item registerBlock(final BlockItemId id, final Block block, final BiFunction<Block, Item.Properties, Item> itemFactory, final Item.Properties properties) {
        return registerItem(id.item(), (p) -> itemFactory.apply(block, p), properties.useBlockDescriptionPrefix().requiredFeatures(block.requiredFeatures()));
    }

    public static void init() {
        DefaultItemComponentEvents.MODIFY.register(modifyContext -> {
            modifyContext.modify(Items.BEETROOT,builder -> builder.set(DataComponents.CONSUMABLE, RConsumables.BEETROOT));
            modifyContext.modify(Items.BEETROOT_SOUP,builder -> builder.set(DataComponents.CONSUMABLE, RConsumables.BEETROOT_SOUP));
            modifyContext.modify(Items.GLISTERING_MELON_SLICE,builder -> {
                builder.set(DataComponents.CONSUMABLE, RConsumables.GLISTERING_MELON_SLICE);
                builder.set(DataComponents.FOOD, RFoods.GLISTERING_MELON_SLICE);
            });
            modifyContext.modify(Items.GLOW_BERRIES,builder -> builder.set(DataComponents.CONSUMABLE, RConsumables.GLOW_BERRIES));
            modifyContext.modify(Items.GOLDEN_CARROT,builder -> builder.set(DataComponents.CONSUMABLE, RConsumables.GOLDEN_CARROT));
            modifyContext.modify(Items.POPPED_CHORUS_FRUIT,builder -> {
                builder.set(DataComponents.CONSUMABLE, RConsumables.POPPED_CHORUS_FRUIT);
                builder.set(DataComponents.FOOD, RFoods.POPPED_CHORUS_FRUIT);
            });
        });

    }
}
