package com.nuclearfall.client;

import com.nuclearfall.NuclearFallMod;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.MultiLineLabel;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class WelcomeScreen extends Screen {
    private MultiLineLabel body = MultiLineLabel.EMPTY;

    public WelcomeScreen() {
        super(Component.translatable("screen." + NuclearFallMod.MODID + ".welcome.title"));
    }

    @Override
    protected void init() {
        int contentWidth = this.width - 40;
        body = MultiLineLabel.create(this.font, Component.translatable("screen." + NuclearFallMod.MODID + ".welcome.body"), contentWidth);

        int btnWidth = 150;
        int btnHeight = 20;
        int y = this.height - 40;
        this.addRenderableWidget(Button.builder(Component.translatable("screen." + NuclearFallMod.MODID + ".welcome.continue"), (b) -> onClose())
                .pos((this.width - btnWidth) / 2, y)
                .size(btnWidth, btnHeight)
                .build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);

        Component title = Component.translatable("screen." + NuclearFallMod.MODID + ".welcome.title");
        graphics.drawCenteredString(this.font, title, this.width / 2, 20, 0xFFFFFF);

        int top = 50;
        body.renderCentered(graphics, this.width / 2, top, this.font.lineHeight, 0xDDDDDD);
    }

    @Override
    public boolean isPauseScreen() {
        return true;
    }
}
