package com.crystalcpvp.modules.render;

import com.crystalcpvp.core.module.Category;
import com.crystalcpvp.core.module.Module;
import com.crystalcpvp.core.setting.BooleanSetting;
import com.crystalcpvp.core.setting.NumberSetting;

public final class NameTagsModule extends Module {
    public final BooleanSetting showHealth = register(new BooleanSetting("Health", true));
    public final BooleanSetting showArmor = register(new BooleanSetting("Armor", true));
    public final BooleanSetting showPing = register(new BooleanSetting("Ping", false));
    public final BooleanSetting showDistance = register(new BooleanSetting("Distance", true));
    public final NumberSetting scale = register(new NumberSetting("Scale", 1.0, 0.5, 3.0, 0.1));

    public NameTagsModule() {
        super("NameTags", Category.RENDER, -1);
    }
}
