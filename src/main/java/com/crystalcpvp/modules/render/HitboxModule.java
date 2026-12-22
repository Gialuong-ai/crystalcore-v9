package com.crystalcpvp.modules.render;

import com.crystalcpvp.core.module.Category;
import com.crystalcpvp.core.module.Module;
import com.crystalcpvp.core.setting.BooleanSetting;
import com.crystalcpvp.core.setting.NumberSetting;

public final class HitboxModule extends Module {
    public final BooleanSetting playersOnly = register(new BooleanSetting("Players Only", true));
    public final NumberSetting expand = register(new NumberSetting("Expand", 0.1, 0.0, 1.0, 0.05));

    public HitboxModule() {
        super("Hitbox", Category.RENDER, -1);
    }
}
