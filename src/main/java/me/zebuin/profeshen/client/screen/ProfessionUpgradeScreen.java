package me.zebuin.profeshen.client.screen;

import me.zebuin.profeshen.content.blocks.ProfessionBlockMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class ProfessionUpgradeScreen extends AbstractContainerScreen<ProfessionBlockMenu> {
    private final String profession;
    private float scrollOffset = 0.0f;
    private float targetScroll = 0.0f;
    private boolean isDragging = false;
    private int lastMouseX;
    private float maxScrollOffset = -300f;
    private boolean isSliderDragging = false;

    public ProfessionUpgradeScreen(ProfessionBlockMenu menu, Inventory inventory, Component title, String profession) {
        super(menu, inventory, title);
        this.profession = profession;
        this.imageWidth = 450;
        this.imageHeight = 200;
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        guiGraphics.blit(ResourceLocation.parse("profeshen:textures/gui/container/profession_block1.png"),
                leftPos, topPos, imageWidth, imageHeight, 0, 0, 280, 280, 280, 280);
    }

    @Override
    protected void init() {
        super.init();

    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            if (isMouseOverScrollArea(mouseX, mouseY)) {
                this.isDragging = true;
                this.lastMouseX = (int) mouseX;
                return true;
            } else if (isMouseOverSlider(mouseX, mouseY)) {
                this.isSliderDragging = true;
                updateScrollFromSlider(mouseX);
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (button == 0) {
            this.isDragging = false;
            this.isSliderDragging = false;
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        if (this.isDragging) {
            int deltaX = (int) mouseX - this.lastMouseX;
            this.scrollOffset -= deltaX * 0.5f;
            this.lastMouseX = (int) mouseX;
            updateScrollBounds();
            return true;
        } else if (this.isSliderDragging) {
            updateScrollFromSlider(mouseX);
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        this.scrollOffset += scrollY * 20f;
        updateScrollBounds();
        return true;
    }

    private void updateScrollBounds() {
        this.scrollOffset = Math.max(maxScrollOffset, Math.min(0f, this.scrollOffset));
    }

    private void updateScrollFromSlider(double mouseX) {
        int sliderX = leftPos + 50;
        int sliderWidth = imageWidth - 100;
        float progress = (float) (mouseX - sliderX) / sliderWidth;
        this.scrollOffset = maxScrollOffset * (1 - progress);
        updateScrollBounds();
    }

    private boolean isMouseOverScrollArea(double mouseX, double mouseY) {
        return mouseX >= leftPos && mouseX <= leftPos + imageWidth &&
                mouseY >= topPos + 50 && mouseY <= topPos + 150;
    }

    private boolean isMouseOverSlider(double mouseX, double mouseY) {
        int sliderY = topPos + 170;
        int sliderHeight = 8;
        return mouseX >= leftPos + 50 && mouseX <= leftPos + imageWidth - 50 &&
                mouseY >= sliderY && mouseY <= sliderY + sliderHeight;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(guiGraphics, mouseX, mouseY, partialTick);
        super.render(guiGraphics, mouseX, mouseY, partialTick);


        int scrollAreaX = leftPos + 10;
        int scrollAreaY = topPos + 50;
        int scrollAreaWidth = imageWidth - 20;
        int scrollAreaHeight = 120;


        guiGraphics.enableScissor(scrollAreaX, scrollAreaY, scrollAreaX + scrollAreaWidth, scrollAreaY + scrollAreaHeight);

        guiGraphics.pose().pushPose();
        guiGraphics.pose().translate(this.scrollOffset, 0, 0);


        guiGraphics.drawString(font, "Улучшение профессии: " + profession, leftPos + 50, topPos + 50, 0xFFFFFF, false);

        guiGraphics.pose().popPose();

        guiGraphics.disableScissor();


        renderSlider(guiGraphics, mouseX, mouseY);

        renderTooltip(guiGraphics, mouseX, mouseY);
    }

    private void renderSlider(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        int sliderX = leftPos + 50;
        int sliderY = topPos + 170;
        int sliderWidth = imageWidth - 100;
        int sliderHeight = 8;

        // Фон ползунка
        guiGraphics.fill(sliderX, sliderY, sliderX + sliderWidth, sliderY + sliderHeight, 0xFF555555);

        // Бегунок
        float progress = 1 - (scrollOffset / maxScrollOffset);
        int thumbX = sliderX + (int) (progress * sliderWidth) - 4;
        int thumbColor = isMouseOverSlider(mouseX, mouseY) || isSliderDragging ? 0xFFFFFFFF : 0xFFAAAAAA;

        guiGraphics.fill(thumbX, sliderY - 2, thumbX + 8, sliderY + sliderHeight + 2, thumbColor);
    }
}
