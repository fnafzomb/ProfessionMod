package me.zebuin.profeshen.client.screen;

import me.zebuin.profeshen.content.blocks.ShopMenu;

import me.zebuin.profeshen.network.packets.ShopSellPacket;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.ArrayList;
import java.util.List;

public class ShopScreen extends AbstractContainerScreen<ShopMenu> {

    public ShopScreen(ShopMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }


    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;
        guiGraphics.blit(ResourceLocation.parse(""),
                leftPos, topPos, imageWidth, imageHeight, 0, 0, 280, 280, 280, 280);
        // Временный фон


        // Получаем товары из меню
        ArrayList<ShopMenu.ShopItem> shopItems = menu.getShopItems();

        // Отображаем товары (3x3 сетка)
        for (int i = 0; i < shopItems.size(); i++) {
            int row = i / 9;    // Номер ряда (0, 1, 2)
            int col = i % 9;    // Номер колонки (0-8)

            int slotX = x + 8 + col * 18;      // X: слева направо
            int slotY = y + 18 + row * 18;
            // Рендерим предмет
            ShopMenu.ShopItem item = shopItems.get(i);
            guiGraphics.renderItem(new ItemStack(item.item), slotX, slotY);

            // Рендерим цену (пока просто текст)

        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        // Сначала проверяем наши товары
        if (button == 0) {
            int x = (this.width - this.imageWidth) / 2;
            int y = (this.height - this.imageHeight) / 2;

            ArrayList<ShopMenu.ShopItem> shopItems = menu.getShopItems();

            for (int i = 0; i < shopItems.size(); i++) {
                int row = i / 9;
                int col = i % 9;

                int slotX = x + 8 + col * 18;
                int slotY = y + 18 + row * 18;

                if (mouseX >= slotX && mouseX < slotX + 16 &&
                        mouseY >= slotY && mouseY < slotY + 16) {

                    PacketDistributor.sendToServer(new ShopSellPacket(i));
                    return true; // ✅ Не передаем клик дальше
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }
    @Override
    protected void renderTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        super.renderTooltip(guiGraphics, mouseX, mouseY);

        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;

        ArrayList<ShopMenu.ShopItem> shopItems = menu.getShopItems();

        for (int i = 0; i < shopItems.size(); i++) {
            int row = i / 9;
            int col = i % 9;

            int slotX = x + 8 + col * 18;
            int slotY = y + 18 + row * 18;

            if (mouseX >= slotX && mouseX < slotX + 16 &&
                    mouseY >= slotY && mouseY < slotY + 16) {

                ShopMenu.ShopItem shopItem = shopItems.get(i);
                List<Component> tooltip = new ArrayList<>();

                tooltip.add(Component.translatable(shopItem.item.getDescriptionId()));
                tooltip.add(Component.translatable( "gui.profeshen.sell")
                        .append(Component.literal(String.valueOf(shopItem.price)))
                        .append(Component.translatable("gui.profeshen.money")));
                tooltip.add(Component.translatable("gui.profeshen.sell_ok"));

                // Преобразуем Component в FormattedCharSequence
                List<FormattedCharSequence> formattedTooltip = new ArrayList<>();
                for (Component line : tooltip) {
                    formattedTooltip.add(line.getVisualOrderText());
                }

                guiGraphics.renderTooltip(this.font, formattedTooltip, mouseX, mouseY);
                return;
            }
        }
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(guiGraphics, mouseX, mouseY, partialTick);
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }
}