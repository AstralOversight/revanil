package net.pm.revanil.mixin.world.inventory;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(AnvilMenu.class)
public class AnvilMenuMixin {
    @WrapMethod(method = "createResult")
    public void revanil$createResult(Operation<Void> original) {
        AnvilMenu menu = (AnvilMenu)((Object)this);
        ItemStack input = menu.inputSlots.getItem(0);
        menu.onlyRenaming = false;
        menu.cost.set(1);
        int price = 0;
        long tax = 0L;
//        int namingCost = 0;
        if (!input.isEmpty() && EnchantmentHelper.canStoreEnchantments(input)) {
            ItemStack result = input.copy();
            ItemStack addition = menu.inputSlots.getItem(1);
            ItemEnchantments.Mutable enchantments = new ItemEnchantments.Mutable(EnchantmentHelper.getEnchantmentsForCrafting(result));
            tax += (long)(Integer)input.getOrDefault(DataComponents.REPAIR_COST, 0) + (long)(Integer)addition.getOrDefault(DataComponents.REPAIR_COST, 0);
            menu.repairItemCountCost = 0;
            if (!addition.isEmpty()) {
                boolean usingBook = addition.has(DataComponents.STORED_ENCHANTMENTS);
                if (result.isDamageableItem() && input.isValidRepairItem(addition)) {
                    int repairAmount = Math.min(result.getDamageValue(), result.getMaxDamage() / 2);
                    if (repairAmount <= 0) {
                        menu.resultSlots.setItem(0, ItemStack.EMPTY);
                        menu.cost.set(0);
                        return;
                    }

                    int count;
                    for(count = 0; repairAmount > 0 && count < addition.getCount(); ++count) {
                        int resultDamage = result.getDamageValue() - repairAmount;
                        result.setDamageValue(resultDamage);
                        ++price;
                        repairAmount = Math.min(result.getDamageValue(), result.getMaxDamage() / 2);
                    }

                    menu.repairItemCountCost = count;
                } else if (addition.is(input.getItem())) { // Item merging requires both to be the same item type.
                    if (!usingBook && (!result.is(addition.getItem()) || !result.isDamageableItem())) {
                        menu.resultSlots.setItem(0, ItemStack.EMPTY);
                        menu.cost.set(0);
                        return;
                    }

                    if (result.isDamageableItem() && !usingBook) {
                        int remaining1 = input.getMaxDamage() - input.getDamageValue();
                        int remaining2 = addition.getMaxDamage() - addition.getDamageValue();
                        int additional = remaining2 + result.getMaxDamage() * 20 / 100;
                        int remaining = remaining1 + additional;
                        int resultDamage = result.getMaxDamage() - remaining;
                        if (resultDamage < 0) {
                            resultDamage = 0;
                        }

                        if (resultDamage < result.getDamageValue()) {
                            result.setDamageValue(resultDamage);
                            price += 2;
                        }
                    }

                    ItemEnchantments additionalEnchantments = EnchantmentHelper.getEnchantmentsForCrafting(addition);
                    boolean isAnyEnchantmentCompatible = false;
                    boolean isAnyEnchantmentNotCompatible = false;

                    for(Object2IntMap.Entry<Holder<Enchantment>> entry : additionalEnchantments.entrySet()) {
                        Holder<Enchantment> enchantmentHolder = (Holder)entry.getKey();
                        int current = enchantments.getLevel(enchantmentHolder);
                        int level = entry.getIntValue();
                        level = Math.max(level, current); // No upgrading via Anvil
                        Enchantment enchantment = (Enchantment)enchantmentHolder.value();
                        boolean compatible = enchantment.canEnchant(input);
                        if (menu.player.hasInfiniteMaterials() || input.is(Items.ENCHANTED_BOOK)) {
                            compatible = true;
                        }

                        for(Holder<Enchantment> other : enchantments.keySet()) {
                            if (!other.equals(enchantmentHolder) && !Enchantment.areCompatible(enchantmentHolder, other)) {
                                compatible = false;
                                ++price;
                            }
                        }

                        if (!compatible) {
                            isAnyEnchantmentNotCompatible = true;
                        } else {
                            isAnyEnchantmentCompatible = true;
                            if (level > enchantment.getMaxLevel()) {
                                level = enchantment.getMaxLevel();
                            }

                            enchantments.set(enchantmentHolder, level);
                            int fee = enchantment.getAnvilCost();
                            if (usingBook) {
                                fee = Math.max(1, fee / 2);
                            }

                            price += fee * level;
                            if (input.getCount() > 1) {
                                price *= input.getCount();
                            }
                        }
                    }

                    if (isAnyEnchantmentNotCompatible && !isAnyEnchantmentCompatible) {
                        menu.resultSlots.setItem(0, ItemStack.EMPTY);
                        menu.cost.set(0);
                        return;
                    }
                }
            }

            // No item renaming in the anvil anymore.
//            if (menu.itemName != null && !StringUtil.isBlank(menu.itemName)) {
//                if (!menu.itemName.equals(input.getHoverName().getString())) {
//                    namingCost = 1;
//                    price += namingCost;
//                    result.set(DataComponents.CUSTOM_NAME, Component.literal(menu.itemName));
//                }
//            } else if (input.has(DataComponents.CUSTOM_NAME)) {
//                namingCost = 1;
//                price += namingCost;
//                result.remove(DataComponents.CUSTOM_NAME);
//            }

            int finalPrice = price <= 0 ? 0 : (int) Mth.clamp(tax + (long)price, 0L, 2147483647L);
            menu.cost.set(finalPrice);
            if (price <= 0) {
                result = ItemStack.EMPTY;
            }

            // No item renaming in the anvil anymore.
//            if (namingCost == price && namingCost > 0) {
//                if (menu.cost.get() >= 40) {
//                    menu.cost.set(39);
//                }
//
//                menu.onlyRenaming = true;
//            }

            if (menu.cost.get() >= 40 && !menu.player.hasInfiniteMaterials()) {
                result = ItemStack.EMPTY;
            }

            if (!result.isEmpty()) {
                int baseCost = (Integer)result.getOrDefault(DataComponents.REPAIR_COST, 0);
                if (baseCost < (Integer)addition.getOrDefault(DataComponents.REPAIR_COST, 0)) {
                    baseCost = (Integer)addition.getOrDefault(DataComponents.REPAIR_COST, 0);
                }

//                if (namingCost != price || namingCost == 0) {
//                    baseCost = AnvilMenu.calculateIncreasedRepairCost(baseCost);
//                }

                result.set(DataComponents.REPAIR_COST, baseCost);
                EnchantmentHelper.setEnchantments(result, enchantments.toImmutable());
            }

            menu.resultSlots.setItem(0, result);
            menu.broadcastChanges();
        } else {
            menu.resultSlots.setItem(0, ItemStack.EMPTY);
            menu.cost.set(0);
        }
    }
}
