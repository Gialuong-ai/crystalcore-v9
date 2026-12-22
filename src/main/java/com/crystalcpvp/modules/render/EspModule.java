package com.crystalcpvp.modules.render;

import com.crystalcpvp.core.module.Category;
import com.crystalcpvp.core.module.Module;
import com.crystalcpvp.core.setting.BooleanSetting;
import com.crystalcpvp.core.setting.NumberSetting;

public final class EspModule extends Module {
    public final BooleanSetting players = register(new BooleanSetting("Players", true));
    public final BooleanSetting crystals = register(new BooleanSetting("Crystals", true));
    public final BooleanSetting storage = register(new BooleanSetting("Storage", true));
    public final BooleanSetting throughWalls = register(new BooleanSetting("Through Walls", true));
    public final NumberSetting lineWidth = register(new NumberSetting("Line Width", 1.5, 0.5, 5.0, 0.1));
    public final NumberSetting fillOpacity = register(new NumberSetting("Fill Opacity", 0.15, 0.0, 1.0, 0.05));

    public EspModule() {
        super("ESP", Category.RENDER, -1);
    }
}
