package com.crystalcpvp.modules.movement;

import com.crystalcpvp.core.module.Category;
import com.crystalcpvp.core.module.Module;
import com.crystalcpvp.core.setting.NumberSetting;

public final class PhaseModule extends Module {
    public final NumberSetting offset = register(new NumberSetting("Offset", 0.06, 0.01, 0.5, 0.01));

    public PhaseModule() {
        super("Phase", Category.MOVEMENT, -1);
    }
}
