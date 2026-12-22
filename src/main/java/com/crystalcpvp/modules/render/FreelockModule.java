package com.crystalcpvp.modules.render;

import com.crystalcpvp.core.module.Category;
import com.crystalcpvp.core.module.Module;
import com.crystalcpvp.core.setting.BooleanSetting;

public final class FreelockModule extends Module {
    public final BooleanSetting autoReset = register(new BooleanSetting("Auto Reset", true));

    public FreelockModule() {
        super("Freelock", Category.RENDER, -1);
    }
}
