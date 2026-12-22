package com.crystalcpvp.modules.misc;

import com.crystalcpvp.core.module.Category;
import com.crystalcpvp.core.module.Module;
import com.crystalcpvp.core.setting.BooleanSetting;
import com.crystalcpvp.core.setting.NumberSetting;

public final class AutoEzModule extends Module {
    public final NumberSetting delayMs = register(new NumberSetting("Delay (ms)", 1500.0, 500.0, 5000.0, 100.0));
    public final BooleanSetting randomMsg = register(new BooleanSetting("Random Msg", true));

    public AutoEzModule() {
        super("Auto EZ", Category.MISC, -1);
    }
}
