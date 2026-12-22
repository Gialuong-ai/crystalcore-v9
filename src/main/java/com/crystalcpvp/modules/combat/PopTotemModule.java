package com.crystalcpvp.modules.combat;

import com.crystalcpvp.core.module.Category;
import com.crystalcpvp.core.module.Module;
import com.crystalcpvp.core.setting.BooleanSetting;
import com.crystalcpvp.gui.HudRenderer;

public final class PopTotemModule extends Module {
    public final BooleanSetting chatAlert = register(new BooleanSetting("Chat Alerts", true));
    public final BooleanSetting soundAlert = register(new BooleanSetting("Alert Sound", false));

    public PopTotemModule() {
        super("Pop Totem", Category.COMBAT, -1);
    }

    public void onTotemPop() {
        if (isEnabled()) {
            HudRenderer.incrementPopTotemCounter();
        }
    }
}
