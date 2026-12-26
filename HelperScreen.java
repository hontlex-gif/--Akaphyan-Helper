package ru.akaphyan.helper;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class HelperScreen extends Screen {
    private String tab = "Главная";
    protected HelperScreen() { super(Text.literal("Akaphyan.helper")); }

    @Override protected void init() {
        int cx = width / 2, top = height / 2 - 90;
        clearChildren();
        String[] tabs = {"Друзья", "Метки", "Trap Preview", "Cooldown", "Управление"};
        for (int i = 0; i < tabs.length; i++) {
            final String t = tabs[i];
            addDrawableChild(ButtonWidget.builder(Text.literal(t), b -> { tab = t; clearAndInit(); })
                .dimensions(cx - 190 + i * 77, top, 74, 20).build());
        }
        int y = top + 42;
        switch (tab) {
            case "Cooldown" -> {
                addDrawableChild(ButtonWidget.builder(Text.literal("Отображать КД: " + (AkaphyanHelperClient.CONFIG.cooldownHud ? "Да" : "Нет")), b -> {
                    AkaphyanHelperClient.CONFIG.cooldownHud = !AkaphyanHelperClient.CONFIG.cooldownHud; AkaphyanHelperClient.CONFIG.save(); clearAndInit();
                }).dimensions(cx - 120, y, 240, 20).build());
            }
            case "Trap Preview" -> {
                addDrawableChild(ButtonWidget.builder(Text.literal("Предпросмотр: " + (AkaphyanHelperClient.CONFIG.trapPreview ? "Да" : "Нет")), b -> {
                    AkaphyanHelperClient.CONFIG.trapPreview = !AkaphyanHelperClient.CONFIG.trapPreview; AkaphyanHelperClient.CONFIG.save(); clearAndInit();
                }).dimensions(cx - 120, y, 240, 20).build());
                y += 26;
                addDrawableChild(ButtonWidget.builder(Text.literal("Тип: " + (AkaphyanHelperClient.CONFIG.dragonTrap ? "Драконья" : "Обычная")), b -> {
                    AkaphyanHelperClient.CONFIG.dragonTrap = !AkaphyanHelperClient.CONFIG.dragonTrap; AkaphyanHelperClient.CONFIG.save(); clearAndInit();
                }).dimensions(cx - 120, y, 240, 20).build());
            }
            case "Метки" -> {
                addDrawableChild(ButtonWidget.builder(Text.literal("Зелёная стрелка: " + (AkaphyanHelperClient.CONFIG.showMarkArrow ? "Да" : "Нет")), b -> {
                    AkaphyanHelperClient.CONFIG.showMarkArrow = !AkaphyanHelperClient.CONFIG.showMarkArrow; AkaphyanHelperClient.CONFIG.save(); clearAndInit();
                }).dimensions(cx - 120, y, 240, 20).build());
                y += 26;
                addDrawableChild(ButtonWidget.builder(Text.literal("Время метки: " + AkaphyanHelperClient.CONFIG.markSeconds + " сек. (+10)"), b -> {
                    AkaphyanHelperClient.CONFIG.markSeconds = AkaphyanHelperClient.CONFIG.markSeconds >= 3600 ? 5 : Math.min(3600, AkaphyanHelperClient.CONFIG.markSeconds + 10);
                    AkaphyanHelperClient.CONFIG.save(); clearAndInit();
                }).dimensions(cx - 120, y, 240, 20).build());
            }
            case "Управление" -> addDrawableChild(ButtonWidget.builder(Text.literal("Клавиша GUI: O (изменить в Управление Minecraft)"), b -> {}).dimensions(cx - 140, y, 280, 20).build());
            default -> {
                addDrawableChild(ButtonWidget.builder(Text.literal("Добавить друга (локальный список — в разработке)"), b -> {}).dimensions(cx - 150, y, 300, 20).build());
            }
        }
        addDrawableChild(ButtonWidget.builder(Text.literal("Закрыть"), b -> close()).dimensions(cx - 50, top + 120, 100, 20).build());
    }
    @Override public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        renderBackground(ctx, mouseX, mouseY, delta);
        ctx.fill(width/2 - 205, height/2 - 105, width/2 + 205, height/2 + 145, 0xE8171B20);
        ctx.drawCenteredTextWithShadow(textRenderer, "Akaphyan.helper  |  " + tab, width/2, height/2 - 82, 0xFF66FF88);
        super.render(ctx, mouseX, mouseY, delta);
    }
}
