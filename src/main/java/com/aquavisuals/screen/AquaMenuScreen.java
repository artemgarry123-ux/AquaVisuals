package com.aquavisuals.screen;

import com.aquavisuals.config.AquaConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class AquaMenuScreen extends Screen {
    private int currentTab = 0;
    private float animationProgress = 0.0f;
    private final String[] tabs = {"Главное", "Небо", "Эффекты убийства", "Подсветка", "Прицел", "Производительность"};

    public AquaMenuScreen() {
        super(Text.literal("AquaVisuals"));
    }

    @Override
    protected void init() {
        super.init();
        // Tabs buttons
        int tabWidth = 120;
        for (int i = 0; i < tabs.length; i++) {
            final int tab = i;
            this.addDrawableChild(ButtonWidget.builder(Text.literal(tabs[i]), button -> {
                currentTab = tab;
            }).dimensions(10 + i * (tabWidth + 5), 30, tabWidth, 20).build());
        }

        // Example settings buttons based on tab - simplified
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Сохранить"), button -> {
            AquaConfig.save();
            this.close();
        }).dimensions(this.width / 2 - 50, this.height - 30, 100, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Smooth appearance animation
        animationProgress = Math.min(1.0f, animationProgress + delta * 0.05f);
        float alpha = animationProgress;

        // Dark background with water-like feel (simple gradient-ish)
        context.fill(0, 0, this.width, this.height, (int)(alpha * 180) << 24 | 0x0A0A0A);

        // Title with glow effect simulation
        context.drawCenteredTextWithShadow(this.textRenderer, "AquaVisuals", this.width / 2, 10, 0xFFFFFF);

        // Render tab content
        int y = 60;
        switch (currentTab) {
            case 0 -> context.drawText(this.textRenderer, "Настройки меню и клавиши", 20, y, 0xCCCCCC, false);
            case 1 -> {
                context.drawText(this.textRenderer, "Цвет неба и звёзды", 20, y, 0xCCCCCC, false);
                context.drawText(this.textRenderer, "Звёзды: " + (AquaConfig.data.starsEnabled ? "Вкл" : "Выкл"), 20, y + 20, 0xAAAAAA, false);
            }
            case 2 -> context.drawText(this.textRenderer, "Эффект убийства: " + AquaConfig.data.killEffect, 20, y, 0xCCCCCC, false);
            case 3 -> context.drawText(this.textRenderer, "Подсветка блоков (неоновые стили)", 20, y, 0xCCCCCC, false);
            case 4 -> context.drawText(this.textRenderer, "Форма прицела и настройки", 20, y, 0xCCCCCC, false);
            case 5 -> context.drawText(this.textRenderer, "Снижение частиц: " + AquaConfig.data.particleReduction + "%", 20, y, 0xCCCCCC, false);
        }

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
