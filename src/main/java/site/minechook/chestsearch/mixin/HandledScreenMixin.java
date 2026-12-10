package site.minechook.chestsearch.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.gui.screens.inventory.ShulkerBoxScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import site.minechook.chestsearch.client.ChestSearchClient;
import net.minecraft.client.input.KeyEvent;
import site.minechook.chestsearch.client.SettingsMenu;

import java.awt.*;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;


@Mixin(value = AbstractContainerScreen.class, priority = 101)
public class HandledScreenMixin {

    @Shadow
    protected int imageWidth;
    @Shadow
    protected int leftPos;
    @Shadow
    protected int topPos;

    @Unique
    EditBox chestSearch$searchField;

    Callable<Boolean> focusBox = () -> {
        AbstractContainerScreen<?> screen = (AbstractContainerScreen<?>) (Object) this;
        Thread.sleep(40);
        screen.setFocused(chestSearch$searchField);
        return true;
    };

    @Unique
    private int chestSearch$getHighlightColor() {
        return (int) Long.decode(SettingsMenu.colour).longValue();
    }

    @Unique
    private boolean chestSearch$isNotChestScreen() {
        AbstractContainerScreen<?> screen = (AbstractContainerScreen<?>) (Object) this;
        return !(screen instanceof ContainerScreen) && !(screen instanceof ShulkerBoxScreen);
    }

    @Inject(method = "init", at = @At("TAIL"))
    public void onInit(CallbackInfo ci) {
        chestSearch$searchField = new EditBox(Minecraft.getInstance().font, 100, 15, Component.literal("Search"));
        chestSearch$searchField.setMaxLength(20);
        chestSearch$searchField.setEditable(true);
        chestSearch$searchField.setVisible(true);
    }

    @Inject(method = "extractContents", at = @At("TAIL"))
    public void onRender(final GuiGraphicsExtractor graphics, final int mouseX, final int mouseY, final float deltaTicks, CallbackInfo ci) {

        if (!SettingsMenu.enabled) return;

        if (chestSearch$isNotChestScreen()) return;

        chestSearch$searchField.setX(this.leftPos + this.imageWidth - chestSearch$searchField.getWidth() - 4);
        chestSearch$searchField.setY(this.topPos + chestSearch$searchField.getHeight() - 14);

        chestSearch$searchField.extractWidgetRenderState(graphics, mouseX, mouseY, deltaTicks);
    }

    @Inject(method = "extractSlot", at = @At("TAIL"))
    public void onExtractSlot(final GuiGraphicsExtractor graphics, final Slot slot, final int mouseX, final int mouseY, CallbackInfo ci) {
        if (chestSearch$searchField.getValue().isEmpty()) return;
        ItemStack item = slot.getItem();

        if (item.isEmpty()) return;

        int highlightColor = chestSearch$getHighlightColor();
        highlightColor = (highlightColor & 0x00FFFFFF) | ((SettingsMenu.opacity & 0xFF) << 24);

        if (item.getHoverName().getString().toLowerCase().contains(chestSearch$searchField.getValue().toLowerCase())) {
            graphics.fill(slot.x, slot.y, slot.x + 16, slot.y + 16, highlightColor);
            return;
        }

        ItemEnchantments enchantments = item.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);
        for (Holder<Enchantment> enchantmentHolder : enchantments.keySet()) {
            String enchantName = Enchantment.getFullname(enchantmentHolder, enchantments.getLevel(enchantmentHolder))
                    .getString()
                    .toLowerCase();

            if (enchantName.contains(chestSearch$searchField.getValue().toLowerCase())) {
                graphics.fill(slot.x, slot.y, slot.x + 16, slot.y + 16, highlightColor);
                return;
            }
        }

        ItemEnchantments bookEnchantments = item.getOrDefault(DataComponents.STORED_ENCHANTMENTS, ItemEnchantments.EMPTY);
        for (Holder<Enchantment> enchantmentHolder : bookEnchantments.keySet()) {
            String enchantName = Enchantment.getFullname(enchantmentHolder, bookEnchantments.getLevel(enchantmentHolder))
                    .getString()
                    .toLowerCase();

            if (enchantName.contains(chestSearch$searchField.getValue().toLowerCase())) {
                graphics.fill(slot.x, slot.y, slot.x + 16, slot.y + 16, highlightColor);
                return;
            }
        }
    }

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    public void onKeyPressed(final KeyEvent event, CallbackInfoReturnable<Boolean> cir) {
        if (chestSearch$isNotChestScreen() || !SettingsMenu.enabled || chestSearch$searchField == null) return;

        AbstractContainerScreen<?> screen = (AbstractContainerScreen<?>) (Object) this;
        if (ChestSearchClient.getKeyMapping().matches(event)) {
            ExecutorService executor = Executors.newSingleThreadExecutor();
            Future<Boolean> future = executor.submit(focusBox);
            cir.setReturnValue(true);
        } else if (chestSearch$searchField.isFocused()) {
            if (event.isEscape()) {
                if (!SettingsMenu.exitImmediately) {
                    screen.setFocused(null);
                }
                else {
                    screen.onClose();
                }
            }
            else chestSearch$searchField.keyPressed(event);
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    public void onMouseClicked(final MouseButtonEvent event, final boolean doubleClick, CallbackInfoReturnable<Boolean> cir) {
        if (chestSearch$isNotChestScreen() || !SettingsMenu.enabled || chestSearch$searchField == null) return;

        AbstractContainerScreen<?> screen = (AbstractContainerScreen<?>) (Object) this;
        if (event.x() > chestSearch$searchField.getX() && event.x() < chestSearch$searchField.getX() + chestSearch$searchField.getWidth() && event.y() > chestSearch$searchField.getY() && event.y() < chestSearch$searchField.getY() + chestSearch$searchField.getHeight()) {
            screen.setFocused(chestSearch$searchField);
            cir.setReturnValue(true);
        }
        else screen.setFocused(null);
    }
}
