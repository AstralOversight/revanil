package net.pm.revanil.data;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ItemLike;
import net.pm.revanil.Revanil;

import java.util.concurrent.CompletableFuture;

public class REnchantmentTags extends FabricTagsProvider<Enchantment> {
    public static final TagKey<Enchantment> ANHIL = TagKey.create(Registries.ENCHANTMENT, Identifier.fromNamespaceAndPath(Revanil.MOD_ID, "exclusive_set/anhil"));
    public static final TagKey<Enchantment> INFER = TagKey.create(Registries.ENCHANTMENT, Identifier.fromNamespaceAndPath(Revanil.MOD_ID, "exclusive_set/infer"));
    public static final TagKey<Enchantment> OVERT = TagKey.create(Registries.ENCHANTMENT, Identifier.fromNamespaceAndPath(Revanil.MOD_ID, "exclusive_set/overt"));
    public static final TagKey<Enchantment> SANCT = TagKey.create(Registries.ENCHANTMENT, Identifier.fromNamespaceAndPath(Revanil.MOD_ID, "exclusive_set/sanct"));

    public REnchantmentTags(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, Registries.ENCHANTMENT, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        tag(SANCT)
                .add(Enchantments.UNBREAKING); // Sturdy // TODO: Make more durability?
        tag(OVERT) // Refinement
                .add(Enchantments.PUNCH) // Attract // TODO: Rename
                .add(Enchantments.BREACH)
                .add(Enchantments.DENSITY)
                .add(Enchantments.EFFICIENCY) // TODO: Check
                .add(Enchantments.FORTUNE) // TODO: Make..? Supported item
                .add(Enchantments.INFINITY) // TODO: Make..?
                .add(Enchantments.KNOCKBACK)
                .add(Enchantments.LOYALTY)
                .add(Enchantments.LUCK_OF_THE_SEA) // TODO: Make it the double drop thing
                .add(Enchantments.LUNGE) // TODO: Check
                .add(Enchantments.LURE)
                .add(Enchantments.MULTISHOT) // TODO: Move to Infer? Check
                .add(Enchantments.PIERCING) // TODO: Move to Infer? Check
                .add(Enchantments.POWER) // TODO: Merge with Strength
                .add(Enchantments.PROTECTION) // TODO: Make
                .add(Enchantments.QUICK_CHARGE) // TODO: Make; Supported items
                .add(Enchantments.RIPTIDE)
                .add(Enchantments.SHARPNESS) // TODO: Figure something out...
                .add(Enchantments.SILK_TOUCH)
                .add(Enchantments.SWEEPING_EDGE) // TODO: Supported items
                .add(Enchantments.THORNS) // TODO: Make do fraction of damage
                .add(Enchantments.WIND_BURST); // TODO: Make
        tag(INFER) // Specialization
                .add(Enchantments.FEATHER_FALLING) // Agility // TODO: Make: Reduces air friction
                .add(Enchantments.AQUA_AFFINITY) // TODO: Make
                .add(Enchantments.BANE_OF_ARTHROPODS) // TODO: Make
                .add(Enchantments.BLAST_PROTECTION) // TODO: Make
                .add(Enchantments.CHANNELING) // TODO: Make: applicable to all weapons; strike with lightning w/out thunderstorm at higher level?
                .add(Enchantments.DEPTH_STRIDER) // TODO: Make
                .add(Enchantments.FIRE_ASPECT) // TODO: Make: smelt *some* items (ores, sand, logs, more?)
                .add(Enchantments.FIRE_PROTECTION) // TODO: Make
                .add(Enchantments.FLAME) // Frost Aspect // TODO: Make
                .add(Enchantments.FROST_WALKER) // TODO: Make
                .add(Enchantments.IMPALING) // TODO: Make
                // TODO: Magic Protection
                .add(Enchantments.PROJECTILE_PROTECTION) // TODO: Make
                .add(Enchantments.RESPIRATION) // TODO: Make
                .add(Enchantments.SMITE) // TODO: Make
                .add(Enchantments.SOUL_SPEED) // TODO: Make
                .add(Enchantments.SWIFT_SNEAK) // TODO: Make
                .add(Enchantments.LOOTING); // Toxic // TODO: Gives poison?
        tag(ANHIL)
                .add(Enchantments.BINDING_CURSE) // TODO: Make: moving it's inventory slot deals damage; CAN be unequipped; prevents item from being dropped on death.
                .add(Enchantments.MENDING) // Tangibility // TODO: Make: eats your xp to repair itself????? heal durability slowly over time??? Prevents Items from disappearing when breaking like the elytra? IDK
                .add(Enchantments.VANISHING_CURSE); // TODO: Make: makes the item unbreakable; does vanish when you die...
    }

    public Identifier id(ItemLike item) {
        return BuiltInRegistries.ITEM.getKey(item.asItem());
    }
}
