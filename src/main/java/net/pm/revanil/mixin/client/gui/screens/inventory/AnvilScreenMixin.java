package net.pm.revanil.mixin.client.gui.screens.inventory;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.inventory.AnvilScreen;
import net.minecraft.client.gui.screens.inventory.ItemCombinerScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AnvilScreen.class)
public abstract class AnvilScreenMixin extends ItemCombinerScreen<AnvilMenu> {
    // We need this I guess if we also want to extend the parent.
    public AnvilScreenMixin(AnvilMenu menu, Inventory inventory, Component title, Identifier menuResource) {
        super(menu, inventory, title, menuResource);
    }

    @WrapMethod(method = "subInit")
    void revanil$noNameField(Operation<Void> original) {
        AnvilScreen screen = ((AnvilScreen)((Object)this));
        screen.name = new EditBox(screen.getFont(), -10, -10, 0, 0, Component.empty());
        screen.name.setCanLoseFocus(false);
        screen.name.setTextColor(-1);
        screen.name.setTextColorUneditable(-1);
        screen.name.setInvertHighlightedTextColor(false);
        screen.name.setBordered(false);
        screen.name.setMaxLength(50);
        screen.name.setResponder(screen::onNameChanged);
        screen.name.setValue("");
        screen.addRenderableWidget(screen.name);
        screen.name.setEditable(false);
    }

    @WrapMethod(method = "setInitialFocus")
    void revanil$focusSlot0(Operation<Void> original) {}

    @WrapOperation(method = "extractLabels", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;hasInfiniteMaterials()Z"))
    boolean revanil$NoTooExpensive(LocalPlayer instance, Operation<Boolean> original) {
        return true;
    }

    @WrapMethod(method = "extractBackground")
    void revanil$dontShowField(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a, Operation<Void> original) {
        super.extractBackground(graphics, mouseX, mouseY, a);
    }

    @WrapMethod(method = "slotChanged")
    void revanil$dontRefocus(AbstractContainerMenu container, int slotIndex, ItemStack itemStack, Operation<Void> original) {}
}
