package site.minechook.chestsearch.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.concurrent.Callable;

public class DrawingContentsAndSlots {

    public static void onExtractContents(final GuiGraphicsExtractor graphics, final int mouseX, final int mouseY, final float deltaTicks, EditBox chestSearch$searchField, int leftPos, int imageWidth, int topPos, Callable<Boolean> chestSearch$isNotChestScreen, CallbackInfo ci) throws Exception {
        if (!SettingsMenu.enabled) return;

        if (chestSearch$isNotChestScreen.call()) return;

        chestSearch$searchField.setX(leftPos + imageWidth - chestSearch$searchField.getWidth() - 4);
        chestSearch$searchField.setY(topPos + chestSearch$searchField.getHeight() - 14);

        //? if >= 26.4 {
        chestSearch$searchField.extractWidgetRenderState(graphics);
        //? else {
        /*chestSearch$searchField.extractWidgetRenderState(graphics, mouseX, mouseY, deltaTicks);
        *///? }
    }

    private static void drawColourOnSlot(final GuiGraphicsExtractor graphics, final int slotX, final int slotY, final int leftPos, final int topPos, final int highlightcolour) {
        // in the 26.4 version of the code as extractSlot doesn't give us the slot position in context we have to offset it by left pos and top pos - Minechook
        //? if >=26.4 {
        graphics.fill(leftPos + slotX, topPos + slotY, leftPos + slotX + 16, topPos + slotY + 16, highlightcolour);
        //? } else {
        /*graphics.fill(slotX, slotY, slotX + 16, slotY + 16, highlightcolour);
        *///? }
    }

    public static void onExtractSlot(final GuiGraphicsExtractor graphics, final Slot slot, final int leftPos, final int topPos, EditBox chestSearch$searchField, Callable<Integer> chestSearch$getHighlightColour, CallbackInfo ci) throws Exception {
        if (chestSearch$searchField.getValue().isEmpty()) return;
        ItemStack item = slot.getItem();

        if (item.isEmpty()) return;

        int highlightcolour = chestSearch$getHighlightColour.call();
        highlightcolour = (highlightcolour & 0x00FFFFFF) | ((SettingsMenu.opacity & 0xFF) << 24);

        if (item.getHoverName().getString().toLowerCase().contains(chestSearch$searchField.getValue().toLowerCase())) {
            drawColourOnSlot(graphics, slot.x, slot.y, leftPos, topPos, highlightcolour);
            return;
        }

        ItemEnchantments enchantments = item.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);
        for (Holder<Enchantment> enchantmentHolder : enchantments.keySet()) {
            String enchantName = Enchantment.getFullname(enchantmentHolder, enchantments.getLevel(enchantmentHolder))
                    .getString()
                    .toLowerCase();

            if (enchantName.contains(chestSearch$searchField.getValue().toLowerCase())) {
                drawColourOnSlot(graphics, slot.x, slot.y, leftPos, topPos, highlightcolour);
                return;
            }
        }

        ItemEnchantments bookEnchantments = item.getOrDefault(DataComponents.STORED_ENCHANTMENTS, ItemEnchantments.EMPTY);
        for (Holder<Enchantment> enchantmentHolder : bookEnchantments.keySet()) {
            String enchantName = Enchantment.getFullname(enchantmentHolder, bookEnchantments.getLevel(enchantmentHolder))
                    .getString()
                    .toLowerCase();

            if (enchantName.contains(chestSearch$searchField.getValue().toLowerCase())) {
                drawColourOnSlot(graphics, slot.x, slot.y, leftPos, topPos, highlightcolour);
                return;
            }
        }
    }
}
