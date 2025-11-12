package me.zebuin.profeshen.client.screen;

import me.zebuin.profeshen.content.blocks.ProfessionBlockMenu;
import me.zebuin.profeshen.network.packets.ProfessionPacket;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class ProfessionBlockScreen extends AbstractContainerScreen<ProfessionBlockMenu> {
    public ProfessionBlockScreen(ProfessionBlockMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.imageWidth = 280;
        this.imageHeight = 300;
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        guiGraphics.blit(ResourceLocation.parse("profeshen:textures/gui/container/profession_block.png"),
                leftPos, topPos, imageWidth, imageHeight, 0, 0, 280, 280, 280, 280);
    }

    @Override
    protected void init() {
        super.init();

        addRenderableWidget(Button.builder(
                        Component.translatable("gui.profeshen.button.take_profession"),
                        button -> {
                            if (minecraft != null && minecraft.getConnection() != null) {
                                // Правильный способ отправки пакета на сервер
                                minecraft.getConnection().send(new ProfessionPacket("farmer"));
                                if (minecraft != null && minecraft.player != null) {
                                    minecraft.player.closeContainer();
                                }
                            }
                        })
                .bounds(leftPos + 14, topPos + 250, 120, 20)
                .build());

        addRenderableWidget(Button.builder(
                        Component.translatable("gui.profeshen.button.exit"),
                        button -> {
                            minecraft.player.closeContainer();
                        })
                .bounds(leftPos + 145, topPos + 250, 120, 20)
                .build());
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(guiGraphics, mouseX, mouseY, partialTick);
        super.render(guiGraphics, mouseX, mouseY, partialTick);

        Component title = Component.translatable("gui.profeshen.title.farmer");
        int titleWidth = this.font.width(title);
        int centerX = this.leftPos + (this.imageWidth - titleWidth) / 2;
        guiGraphics.drawString(font, title, centerX, this.topPos + 20, 0x00FA9A, false);

        Component title1 = Component.translatable("gui.profeshen.title.buffs");
        int leftX = this.leftPos + 14;
        guiGraphics.drawString(font, title1, leftX, topPos + 32, 0x4169E1, false);

        Component title2 = Component.translatable("gui.profeshen.title.without_profession");
        guiGraphics.drawString(font, title2, leftX, topPos + 77, 0xFFFFFF, false);

        Component title3 = Component.translatable("gui.profeshen.title.specialization");
        guiGraphics.drawString(font, title3, centerX - 25, topPos + 135, 0x00FA9A, false);

        Component title4 = Component.translatable("gui.profeshen.title.cool_farmer");
        Component title5 = Component.translatable("gui.profeshen.title.shepherd");
        guiGraphics.drawString(font, title4, centerX - 90, topPos + 150, 0x00FA9A, false);
        guiGraphics.drawString(font, title5, centerX + 70, topPos + 150, 0x00FA9A, false);

        guiGraphics.pose().pushPose();
        float scale = 0.9f;

        int scaledLeftPos = (int)(leftPos / scale);
        int scaledTopPos = (int)(topPos / scale);

        guiGraphics.pose().scale(scale, scale, 1.0f);

        int leftX1 = scaledLeftPos + (int)(13 / scale);
        int leftX2 = scaledLeftPos + (int)(165 / scale);
        int leftX3 = scaledLeftPos + (int)(20 / scale);

        Component text1 = Component.translatable("gui.profeshen.buff.growth_speed", 10);
        Component text2 = Component.translatable("gui.profeshen.buff.double_harvest", 15);
        Component text3 = Component.translatable("gui.profeshen.buff.unique_items");

        guiGraphics.drawString(font, text1, leftX1, scaledTopPos + (int)(45 / scale), 0xFF0000, false);
        guiGraphics.drawString(font, text2, leftX1, scaledTopPos + (int)(55 / scale), 0xFF0000, false);
        guiGraphics.drawString(font, text3, leftX1, scaledTopPos + (int)(65 / scale), 0xFF0000, false);

        Component debaf1 = Component.translatable("gui.profeshen.debuff.cannot_plant");
        Component debaf2 = Component.translatable("gui.profeshen.debuff.low_harvest_chance", 10);
        Component debaf3 = Component.translatable("gui.profeshen.debuff.hoe_durability");
        Component debaf4 = Component.translatable("gui.profeshen.debuff.no_farmer_jewelry");

        guiGraphics.drawString(font, debaf1, leftX1, scaledTopPos + (int)(90 / scale), 0xFF0000, false);
        guiGraphics.drawString(font, debaf2, leftX1, scaledTopPos + (int)(100 / scale), 0xFF0000, false);
        guiGraphics.drawString(font, debaf3, leftX1, scaledTopPos + (int)(110 / scale), 0xFF0000, false);
        guiGraphics.drawString(font, debaf4, leftX1, scaledTopPos + (int)(120 / scale), 0xFF0000, false);

        Component fermer = Component.translatable("gui.profeshen.buff.growth_speed", 20);
        Component fermer2 = Component.translatable("gui.profeshen.buff.double_harvest", 30);
        Component fermer3 = Component.translatable("gui.profeshen.buff.farmer_set");
        Component fermer4 = Component.translatable("gui.profeshen.buff.unique_hoe");
        Component fermer5 = Component.translatable("gui.profeshen.buff.special_jewelry");

        Component postyx = Component.translatable("gui.profeshen.buff.crazy_growth", 18);
        Component postyx2 = Component.translatable("gui.profeshen.buff.sheep_shearing");
        Component postyx3 = Component.translatable("gui.profeshen.buff.shepherd_set");
        Component postyx4 = Component.translatable("gui.profeshen.buff.unique_items");
        Component postyx5 = Component.translatable("gui.profeshen.buff.special_jewelry");

        guiGraphics.drawString(font, fermer, leftX3, scaledTopPos + (int)(163 / scale), 0xFF0000, false);
        guiGraphics.drawString(font, fermer2, leftX3, scaledTopPos + (int)(173 / scale), 0xFF0000, false);
        guiGraphics.drawString(font, fermer3, leftX3, scaledTopPos + (int)(183 / scale), 0xFF0000, false);
        guiGraphics.drawString(font, fermer4, leftX3, scaledTopPos + (int)(193 / scale), 0xFF0000, false);
        guiGraphics.drawString(font, fermer5, leftX3, scaledTopPos + (int)(203 / scale), 0xFF0000, false);

        guiGraphics.drawString(font, postyx, leftX2, scaledTopPos + (int)(163 / scale), 0xFF0000, false);
        guiGraphics.drawString(font, postyx2, leftX2, scaledTopPos + (int)(173 / scale), 0xFF0000, false);
        guiGraphics.drawString(font, postyx3, leftX2, scaledTopPos + (int)(183 / scale), 0xFF0000, false);
        guiGraphics.drawString(font, postyx4, leftX2, scaledTopPos + (int)(193 / scale), 0xFF0000, false);
        guiGraphics.drawString(font, postyx5, leftX2, scaledTopPos + (int)(203 / scale), 0xFF0000, false);

        guiGraphics.pose().popPose();
        renderTooltip(guiGraphics, mouseX, mouseY);
    }
}