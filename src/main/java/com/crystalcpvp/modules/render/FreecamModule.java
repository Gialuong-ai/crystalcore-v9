package com.crystalcpvp.modules.render;

import com.crystalcpvp.core.module.Category;
import com.crystalcpvp.core.module.Module;
import com.crystalcpvp.core.setting.NumberSetting;

public final class FreecamModule extends Module {
    public final NumberSetting speed = register(new NumberSetting("Speed", 1.0, 0.2, 5.0, 0.1));

    public FreecamModule() {
        super("Freecam", Category.RENDER, -1);
    }
}
