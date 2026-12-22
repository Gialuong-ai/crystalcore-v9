package com.crystalcpvp.gui;

import com.crystalcpvp.core.module.Module;
import com.crystalcpvp.core.module.ModuleManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Ve danh sach module dang bat + mot bo dem dung chung tren man hinh (vd "Pop Totem").
 * Chi ve, khong tu dong tang bo dem - module thao tac thuc te goi
 * HudRenderer.incrementPopTotemCounter() khi hanh dong that su xay ra.
 */
public final class HudRenderer {

    private static final AtomicInteger popTotemCounter = new AtomicInteger(0);

    private HudRenderer() {}

    public static void incrementPopTotemCounter() {
        popTotemCounter.incrementAndGet();
    }

    public static void resetPopTotemCounter() {
        popTotemCounter.set(0);
    }

    public static int getPopTotemCounter() {
        return popTotemCounter.get();
    }

    public static void render(DrawContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        TextRenderer font = client.textRenderer;

        int x = 4;
        int y = 4;
        int color = 0xFFFFFF;

        List<Module> enabled = ModuleManager.get().getModules().stream()
                .filter(Module::isEnabled)
                .toList();

        for (Module m : enabled) {
            context.drawTextWithShadow(font, m.getName(), x, y, color);
            y += font.fontHeight + 2;
        }

        context.drawTextWithShadow(font, "Pop Totem: " + popTotemCounter.get(), x, y + 4, 0xFFD700);
    }
}
