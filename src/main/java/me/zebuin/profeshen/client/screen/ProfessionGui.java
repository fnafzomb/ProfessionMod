package me.zebuin.profeshen.client.screen;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ProfessionGui extends Screen {
    private final String profession;

    public ProfessionGui(String profession) {
        super(Component.literal("Улучшение профессии"));
        this.profession = profession;
    }

    @Override
    protected void init() {
        // Кнопки для улучшения профессии
        addRenderableWidget(Button.builder(
                        Component.literal("Улучшить " + profession),
                        button -> {
                            // Логика улучшения
                            this.minecraft.setScreen(null);
                        })
                .bounds(this.width / 2 - 100, this.height / 2 - 40, 200, 20)
                .build());

        addRenderableWidget(Button.builder(
                        Component.literal("Закрыть"),
                        button -> this.minecraft.setScreen(null))
                .bounds(this.width / 2 - 100, this.height / 2 + 20, 200, 20)
                .build());
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(guiGraphics, mouseX, mouseY, partialTick);
        guiGraphics.drawCenteredString(this.font, "Улучшение профессии: " + this.profession, this.width / 2, 50, 0xFFFFFF);
        super.render(guiGraphics, mouseX, mouseY, partialTick);
    }
}