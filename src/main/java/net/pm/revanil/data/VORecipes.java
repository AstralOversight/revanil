package net.pm.revanil.data;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Blocks;
import net.pm.revanil.Revanil;
import net.pm.revanil.world.item.RItems;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class VORecipes extends FabricRecipeProvider {
    public VORecipes(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    static final Map<Item, Item> IRON_UPGRADE = new LinkedHashMap<>();
    static final Map<Item, Item> GOLD_UPGRADE = new LinkedHashMap<>();
    static final Map<Item, Item> DIAMOND_UPGRADE = new LinkedHashMap<>();
    static final Map<Item, Item> NETHERITE_UPGRADE = new LinkedHashMap<>();
    public static void mapUpgrades() {
        IRON_UPGRADE.put(Items.WOODEN_AXE, Items.IRON_AXE);
        IRON_UPGRADE.put(Items.WOODEN_HOE, Items.IRON_HOE);
        IRON_UPGRADE.put(Items.WOODEN_PICKAXE, Items.IRON_PICKAXE);
        IRON_UPGRADE.put(Items.WOODEN_SHOVEL, Items.IRON_SHOVEL);
        IRON_UPGRADE.put(Items.WOODEN_SWORD, Items.IRON_SWORD);
        IRON_UPGRADE.put(Items.WOODEN_SPEAR, Items.IRON_SPEAR);
        IRON_UPGRADE.put(Items.LEATHER_HELMET, Items.IRON_HELMET);
        IRON_UPGRADE.put(Items.LEATHER_CHESTPLATE, Items.IRON_CHESTPLATE);
        IRON_UPGRADE.put(Items.LEATHER_LEGGINGS, Items.IRON_LEGGINGS);
        IRON_UPGRADE.put(Items.LEATHER_BOOTS, Items.IRON_BOOTS);
        IRON_UPGRADE.put(Items.LEATHER_HORSE_ARMOR, Items.IRON_HORSE_ARMOR);
        IRON_UPGRADE.put(Items.NAUTILUS_SHELL, Items.IRON_NAUTILUS_ARMOR);
        GOLD_UPGRADE.put(Items.WOODEN_AXE, Items.GOLDEN_AXE);
        GOLD_UPGRADE.put(Items.WOODEN_HOE, Items.GOLDEN_HOE);
        GOLD_UPGRADE.put(Items.WOODEN_PICKAXE, Items.GOLDEN_PICKAXE);
        GOLD_UPGRADE.put(Items.WOODEN_SHOVEL, Items.GOLDEN_SHOVEL);
        GOLD_UPGRADE.put(Items.WOODEN_SWORD, Items.GOLDEN_SWORD);
        GOLD_UPGRADE.put(Items.WOODEN_SPEAR, Items.GOLDEN_SPEAR);
        GOLD_UPGRADE.put(Items.LEATHER_HELMET, Items.GOLDEN_HELMET);
        GOLD_UPGRADE.put(Items.LEATHER_CHESTPLATE, Items.GOLDEN_CHESTPLATE);
        GOLD_UPGRADE.put(Items.LEATHER_LEGGINGS, Items.GOLDEN_LEGGINGS);
        GOLD_UPGRADE.put(Items.LEATHER_BOOTS, Items.GOLDEN_BOOTS);
        GOLD_UPGRADE.put(Items.LEATHER_HORSE_ARMOR, Items.GOLDEN_HORSE_ARMOR);
        GOLD_UPGRADE.put(Items.NAUTILUS_SHELL, Items.GOLDEN_NAUTILUS_ARMOR);
        DIAMOND_UPGRADE.put(Items.IRON_AXE, Items.DIAMOND_AXE);
        DIAMOND_UPGRADE.put(Items.IRON_HOE, Items.DIAMOND_HOE);
        DIAMOND_UPGRADE.put(Items.IRON_PICKAXE, Items.DIAMOND_PICKAXE);
        DIAMOND_UPGRADE.put(Items.IRON_SHOVEL, Items.DIAMOND_SHOVEL);
        DIAMOND_UPGRADE.put(Items.IRON_SWORD, Items.DIAMOND_SWORD);
        DIAMOND_UPGRADE.put(Items.IRON_SPEAR, Items.DIAMOND_SPEAR);
        DIAMOND_UPGRADE.put(Items.IRON_HELMET, Items.DIAMOND_HELMET);
        DIAMOND_UPGRADE.put(Items.IRON_CHESTPLATE, Items.DIAMOND_CHESTPLATE);
        DIAMOND_UPGRADE.put(Items.IRON_LEGGINGS, Items.DIAMOND_LEGGINGS);
        DIAMOND_UPGRADE.put(Items.IRON_BOOTS, Items.DIAMOND_BOOTS);
        DIAMOND_UPGRADE.put(Items.IRON_HORSE_ARMOR, Items.DIAMOND_HORSE_ARMOR);
        DIAMOND_UPGRADE.put(Items.IRON_NAUTILUS_ARMOR, Items.DIAMOND_NAUTILUS_ARMOR);
        NETHERITE_UPGRADE.put(Items.GOLDEN_AXE, Items.NETHERITE_AXE);
        NETHERITE_UPGRADE.put(Items.GOLDEN_HOE, Items.NETHERITE_HOE);
        NETHERITE_UPGRADE.put(Items.GOLDEN_PICKAXE, Items.NETHERITE_PICKAXE);
        NETHERITE_UPGRADE.put(Items.GOLDEN_SHOVEL, Items.NETHERITE_SHOVEL);
        NETHERITE_UPGRADE.put(Items.GOLDEN_SWORD, Items.NETHERITE_SWORD);
        NETHERITE_UPGRADE.put(Items.GOLDEN_SPEAR, Items.NETHERITE_SPEAR);
        NETHERITE_UPGRADE.put(Items.GOLDEN_HELMET, Items.NETHERITE_HELMET);
        NETHERITE_UPGRADE.put(Items.GOLDEN_CHESTPLATE, Items.NETHERITE_CHESTPLATE);
        NETHERITE_UPGRADE.put(Items.GOLDEN_LEGGINGS, Items.NETHERITE_LEGGINGS);
        NETHERITE_UPGRADE.put(Items.GOLDEN_BOOTS, Items.NETHERITE_BOOTS);
        NETHERITE_UPGRADE.put(Items.GOLDEN_HORSE_ARMOR, Items.NETHERITE_HORSE_ARMOR);
        NETHERITE_UPGRADE.put(Items.GOLDEN_NAUTILUS_ARMOR, Items.NETHERITE_NAUTILUS_ARMOR);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                shaped(RecipeCategory.TOOLS, Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE, 2)
                        .pattern("OMO")
                        .pattern("MXM")
                        .pattern("OMO")
                        .define('O', Items.GOLD_INGOT)
                        .define('M', Items.NETHERITE_INGOT)
                        .define('X', Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE)
                        .group(BuiltInRegistries.ITEM.getKey(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE.asItem()).toString())
                        .unlockedBy("has_material", has(Items.NETHERITE_INGOT))
                        .save(output);

                //Upgrade template usages & new recycling
                mapUpgrades();
                genSmithing(RItems.IRON_UPGRADE_SMITHING_TEMPLATE, IRON_UPGRADE, ItemTags.IRON_TOOL_MATERIALS, Items.IRON_INGOT, true, false);
                genSmithing(RItems.GOLD_UPGRADE_SMITHING_TEMPLATE, GOLD_UPGRADE, ItemTags.GOLD_TOOL_MATERIALS, Items.GOLD_INGOT, true, false);
                genSmithing(RItems.DIAMOND_UPGRADE_SMITHING_TEMPLATE, DIAMOND_UPGRADE, ItemTags.DIAMOND_TOOL_MATERIALS, Items.DIAMOND, false, false);
                genSmithing(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE, NETHERITE_UPGRADE, ItemTags.NETHERITE_TOOL_MATERIALS, Items.NETHERITE_INGOT, true, true);

                shaped(RecipeCategory.REDSTONE, Blocks.TNT)
                        .pattern("G#")
                        .pattern("#G")
                        .define('G', Items.GUNPOWDER)
                        .define('#', ItemTags.SAND)
                        .unlockedBy("has_material", has(Items.GUNPOWDER))
                        .save(output);

                shaped(RecipeCategory.TOOLS, Items.STONE_AXE)
                        .pattern("FF")
                        .pattern("FS")
                        .pattern(" S")
                        .define('F', Items.FLINT)
                        .define('S', Items.STICK)
                        .unlockedBy("has_material", has(Items.FLINT))
                        .save(output);
                shaped(RecipeCategory.TOOLS, Items.STONE_HOE)
                        .pattern("FF")
                        .pattern(" S")
                        .pattern(" S")
                        .define('F', Items.FLINT)
                        .define('S', Items.STICK)
                        .unlockedBy("has_material", has(Items.FLINT))
                        .save(output);
                shaped(RecipeCategory.TOOLS, Items.STONE_PICKAXE)
                        .pattern("FFF")
                        .pattern(" S ")
                        .pattern(" S ")
                        .define('F', Items.FLINT)
                        .define('S', Items.STICK)
                        .unlockedBy("has_material", has(Items.FLINT))
                        .save(output);
                shaped(RecipeCategory.TOOLS, Items.STONE_SHOVEL)
                        .pattern("F")
                        .pattern("S")
                        .pattern("S")
                        .define('F', Items.FLINT)
                        .define('S', Items.STICK)
                        .unlockedBy("has_material", has(Items.FLINT))
                        .save(output);
                shaped(RecipeCategory.TOOLS, Items.STONE_SWORD)
                        .pattern("F")
                        .pattern("F")
                        .pattern("S")
                        .define('F', Items.FLINT)
                        .define('S', Items.STICK)
                        .unlockedBy("has_material", has(Items.FLINT))
                        .save(output);
                shaped(RecipeCategory.TOOLS, Items.STONE_SPEAR)
                        .pattern("  F")
                        .pattern(" S ")
                        .pattern("S  ")
                        .define('F', Items.FLINT)
                        .define('S', Items.STICK)
                        .unlockedBy("has_material", has(Items.FLINT))
                        .save(output);
            }

            public void genSmithing(Item template, Map<Item, Item> upgrades, TagKey<Item> material, Item matRep, boolean reduce, boolean appendSmithing) {
                //Create the smithing recipe for each item.
                for (Item key : upgrades.keySet()) {
                    SmithingTransformRecipeBuilder.smithing(Ingredient.of(template), Ingredient.of(key), tag(material), RecipeCategory.TOOLS, upgrades.get(key))
                            .unlocks("has_template", has(template))
                            .save(output, getSimpleRecipeName(upgrades.get(key))+(appendSmithing?"_smithing":""));
                }

                if (reduce) {
                    //Reducing back to material
                    SimpleCookingRecipeBuilder.smelting(Ingredient.of(upgrades.values().stream()), RecipeCategory.MISC, CookingBookCategory.MISC, matRep, 0.5f, 200)
                            .unlockedBy("has_material", has(template))
                            .save(output, getSimpleRecipeName(matRep) + "_reduction_from_smelting");
                    SimpleCookingRecipeBuilder.blasting(Ingredient.of(upgrades.values().stream()), RecipeCategory.MISC, CookingBookCategory.MISC, matRep, 0.5f, 100)
                            .unlockedBy("has_material", has(template))
                            .save(output, getSimpleRecipeName(matRep) + "_reduction_from_blasting");
                }
            }
        };
    }

    @Override
    public String getName() {
        return Revanil.MOD_ID+"_override_recipes";
    }

    @Override
    public Identifier getRecipeIdentifier(Identifier identifier) {
        return Identifier.fromNamespaceAndPath("minecraft", identifier.getPath());
    }
}
