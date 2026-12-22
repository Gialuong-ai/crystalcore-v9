package com.crystalcpvp.gui;

import com.crystalcpvp.CrystalCpvp;
import com.crystalcpvp.core.module.Category;
import com.crystalcpvp.core.module.Module;
import com.crystalcpvp.core.module.ModuleManager;
import com.crystalcpvp.core.setting.BooleanSetting;
import com.crystalcpvp.core.setting.ModeSetting;
import com.crystalcpvp.core.setting.NumberSetting;
import com.crystalcpvp.core.setting.Setting;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.List;

/**
 * ClickGUI 3 cot phong cach dark modern giong anh mau:
 * - Cot trai: Logo "Obsidian Client" + danh sach Category
 * - Cot giua: Luoi 2 cot cac the Module voi nut toggle
 * - Cot phai: Bang cau hinh Setting chi tiet cua Module dang chon
 */
public final class ClickGuiScreen extends Screen {

    private Category selectedCategory = Category.COMBAT;
    private Module selectedModule = null;

    private static final int BG_DARK = 0xE6101116;
    private static final int PANEL_BG = 0xCC181A22;
    private static final int CARD_BG = 0xCC20232E;
    private static final int ACCENT = 0xFF6C5CE7;
    private static final int TEXT_MAIN = 0xFFFFFFFF;
    private static final int TEXT_DIM = 0xFF9AA0B0;

    public ClickGuiScreen() {
        super(Text.literal(CrystalCpvp.CLIENT_NAME));
    }

    @Override
    protected void init() {
        List<Module> list = ModuleManager.get().getByCategory(selectedCategory);
        if (selectedModule == null && !list.isEmpty()) {
            selectedModule = list.get(0);
        }
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        int winW = Math.min(width - 40, 620);
        int winH = Math.min(height - 40, 340);
        int wx = (width - winW) / 2;
        int wy = (height - winH) / 2;

        // Nen cua so chinh
        ctx.fill(wx, wy, wx + winW, wy + winH, BG_DARK);
        ctx.fill(wx, wy, wx + 130, wy + winH, PANEL_BG);
        ctx.fill(wx + winW - 170, wy, wx + winW, wy + winH, PANEL_BG);

        // Header logo & ten moi: Obsidian Client
        ctx.drawTextWithShadow(textRenderer, "✦ " + CrystalCpvp.CLIENT_NAME, wx + 12, wy + 14, TEXT_MAIN);
        ctx.drawTextWithShadow(textRenderer, "1.21.4 ~ 1.21.11", wx + 12, wy + 26, TEXT_DIM);

        // Cot 1: Categories
        int cy = wy + 52;
        for (Category c : Category.values()) {
            boolean active = (c == selectedCategory);
            if (active) {
                ctx.fill(wx + 8, cy - 3, wx + 122, cy + 13, 0x336C5CE7);
                ctx.fill(wx + 8, cy - 3, wx + 11, cy + 13, ACCENT);
            }
            ctx.drawTextWithShadow(textRenderer, c.getDisplayName(), wx + 18, cy + 1, active ? TEXT_MAIN : TEXT_DIM);
            cy += 22;
        }

        // Cot 2: Luoi 2 cot cac module
        int midX = wx + 142;
        int midW = winW - 130 - 170 - 24;
        int cardW = (midW - 8) / 2;
        int cardH = 38;
        List<Module> modules = ModuleManager.get().getByCategory(selectedCategory);
        for (int i = 0; i < modules.size(); i++) {
            Module m = modules.get(i);
            int col = i % 2;
            int row = i / 2;
            int cx = midX + col * (cardW + 8);
            int ry = wy + 16 + row * (cardH + 8);
            if (ry + cardH > wy + winH - 10) break;

            ctx.fill(cx, ry, cx + cardW, ry + cardH, (m == selectedModule) ? 0xCC2A2E3D : CARD_BG);
            ctx.drawTextWithShadow(textRenderer, m.getName(), cx + 8, ry + 10, TEXT_MAIN);

            // Nut toggle switch
            int swX = cx + cardW - 28;
            int swY = ry + 13;
            ctx.fill(swX, swY, swX + 20, swY + 10, m.isEnabled() ? ACCENT : 0xFF3A3F50);
            int knobX = m.isEnabled() ? swX + 11 : swX + 2;
            ctx.fill(knobX, swY + 2, knobX + 7, swY + 8, 0xFFFFFFFF);
        }

        // Cot 3: Panel setting ben phai
        int rx = wx + winW - 160;
        if (selectedModule != null) {
            ctx.drawTextWithShadow(textRenderer, selectedModule.getName(), rx, wy + 16, TEXT_MAIN);
            ctx.drawTextWithShadow(textRenderer, selectedModule.isEnabled() ? "ON" : "OFF",
                    wx + winW - 30, wy + 16, selectedModule.isEnabled() ? 0xFF55FF55 : TEXT_DIM);

            int sy = wy + 40;
            for (Setting<?> s : selectedModule.getSettings()) {
                ctx.drawTextWithShadow(textRenderer, s.getName(), rx, sy, TEXT_DIM);
                if (s instanceof BooleanSetting bs) {
                    int swX = wx + winW - 32;
                    ctx.fill(swX, sy - 1, swX + 18, sy + 9, bs.get() ? ACCENT : 0xFF3A3F50);
                } else if (s instanceof NumberSetting ns) {
                    String val = String.format("%.2f", ns.get());
                    ctx.drawTextWithShadow(textRenderer, val, wx + winW - 42, sy, TEXT_MAIN);
                } else if (s instanceof ModeSetting ms) {
                    ctx.drawTextWithShadow(textRenderer, ms.get(), wx + winW - 55, sy, TEXT_MAIN);
                }
                sy += 20;
            }
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int winW = Math.min(width - 40, 620);
        int winH = Math.min(height - 40, 340);
        int wx = (width - winW) / 2;
        int wy = (height - winH) / 2;

        // Chon Category
        int cy = wy + 52;
        for (Category c : Category.values()) {
            if (mouseX >= wx + 8 && mouseX <= wx + 122 && mouseY >= cy - 3 && mouseY <= cy + 13) {
                selectedCategory = c;
                List<Module> list = ModuleManager.get().getByCategory(c);
                selectedModule = list.isEmpty() ? null : list.get(0);
                return true;
            }
            cy += 22;
        }

        // Chon / Toggle Module
        int midX = wx + 142;
        int midW = winW - 130 - 170 - 24;
        int cardW = (midW - 8) / 2;
        int cardH = 38;
        List<Module> modules = ModuleManager.get().getByCategory(selectedCategory);
        for (int i = 0; i < modules.size(); i++) {
            Module m = modules.get(i);
            int col = i % 2;
            int row = i / 2;
            int cx = midX + col * (cardW + 8);
            int ry = wy + 16 + row * (cardH + 8);
            if (mouseX >= cx && mouseX <= cx + cardW && mouseY >= ry && mouseY <= ry + cardH) {
                selectedModule = m;
                if (button == 0) {
                    m.toggle();
                }
                return true;
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
