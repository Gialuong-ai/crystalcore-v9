package com.crystalcpvp.core.module;

import com.crystalcpvp.core.setting.Setting;

import java.util.ArrayList;
import java.util.List;

/**
 * Lop nen cho moi module. Chi quan ly trang thai bat/tat + keybind + setting.
 * Logic thuc thi (render hay thao tac) do lop con quyet dinh, KHONG dat o day.
 */
public abstract class Module {

    private final String name;
    private final Category category;
    private final int defaultKey;

    private boolean enabled = false;
    private int keyBind;

    protected final List<Setting<?>> settings = new ArrayList<>();

    protected Module(String name, Category category, int defaultKey) {
        this.name = name;
        this.category = category;
        this.defaultKey = defaultKey;
        this.keyBind = defaultKey;
    }

    public final void toggle() {
        setEnabled(!enabled);
    }

    public final void setEnabled(boolean value) {
        if (this.enabled == value) return;
        this.enabled = value;
        if (value) onEnable(); else onDisable();
    }

    /** Goi khi module chuyen tu tat -> bat. */
    protected void onEnable() {}

    /** Goi khi module chuyen tu bat -> tat (don dep trang thai, huy timer...). */
    protected void onDisable() {}

    public boolean isEnabled() { return enabled; }
    public String getName() { return name; }
    public Category getCategory() { return category; }
    public int getKeyBind() { return keyBind; }
    public int getDefaultKey() { return defaultKey; }
    public void setKeyBind(int keyBind) { this.keyBind = keyBind; }
    public List<Setting<?>> getSettings() { return settings; }

    protected <T extends Setting<?>> T register(T setting) {
        settings.add(setting);
        return setting;
    }
}
