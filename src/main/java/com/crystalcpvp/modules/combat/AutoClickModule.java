package com.crystalcpvp.modules.combat;

import com.crystalcpvp.core.module.Category;
import com.crystalcpvp.core.module.StateMachineModule;
import com.crystalcpvp.core.setting.NumberSetting;
import net.minecraft.client.MinecraftClient;

public final class AutoClickModule extends StateMachineModule {
    public final NumberSetting cps = register(new NumberSetting("CPS", 12.0, 1.0, 20.0, 1.0));
    public final NumberSetting jitter = register(new NumberSetting("Jitter", 2.0, 0.0, 5.0, 0.5));

    public AutoClickModule() {
        super("Auto Click", Category.COMBAT, -1);
    }

    @Override
    protected boolean checkPreconditions() {
        MinecraftClient mc = MinecraftClient.getInstance();
        return mc.player != null && mc.currentScreen == null;
    }

    @Override
    protected void tickState() {
        long delay = (long) (1000.0 / Math.max(1.0, cps.get()));
        setCooldown(delay);
        if (!canAct()) return;
        markActed();
    }
}
