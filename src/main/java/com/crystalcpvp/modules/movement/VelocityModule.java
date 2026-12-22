package com.crystalcpvp.modules.movement;

import com.crystalcpvp.core.module.Category;
import com.crystalcpvp.core.module.Module;
import com.crystalcpvp.core.setting.BooleanSetting;
import com.crystalcpvp.core.setting.ModeSetting;
import com.crystalcpvp.core.setting.NumberSetting;

import java.util.List;

public final class VelocityModule extends Module {
    public final ModeSetting mode = register(new ModeSetting("Mode", List.of("Normal", "Cancel", "Scale"), "Scale"));
    public final NumberSetting horizontal = register(new NumberSetting("Horizontal %", 0.0, 0.0, 100.0, 5.0));
    public final NumberSetting vertical = register(new NumberSetting("Vertical %", 0.0, 0.0, 100.0, 5.0));
    public final BooleanSetting explosions = register(new BooleanSetting("Explosions", true));

    public VelocityModule() {
        super("Velocity", Category.MOVEMENT, -1);
    }

    public double getHorizontalScale() {
        if (!isEnabled()) return 1.0;
        return switch (mode.get()) {
            case "Cancel" -> 0.0;
            case "Scale" -> horizontal.get() / 100.0;
            default -> 1.0;
        };
    }

    public double getVerticalScale() {
        if (!isEnabled()) return 1.0;
        return switch (mode.get()) {
            case "Cancel" -> 0.0;
            case "Scale" -> vertical.get() / 100.0;
            default -> 1.0;
        };
    }
}
