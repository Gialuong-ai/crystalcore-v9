package com.crystalcpvp.modules.combat;

import com.crystalcpvp.core.module.Category;
import com.crystalcpvp.core.module.StateMachineModule;
import com.crystalcpvp.core.setting.BooleanSetting;
import com.crystalcpvp.core.setting.NumberSetting;
import net.minecraft.client.MinecraftClient;

public final class KillAuraModule extends StateMachineModule {
    public final NumberSetting range = register(new NumberSetting("Range", 3.5, 2.0, 6.0, 0.1));
    public final NumberSetting fov = register(new NumberSetting("FOV", 180.0, 30.0, 360.0, 5.0));
    public final BooleanSetting playersOnly = register(new BooleanSetting("Players Only", true));

    public KillAuraModule() {
        super("Kill Aura", Category.COMBAT, -1);
    }

    @Override
    protected boolean checkPreconditions() {
        MinecraftClient mc = MinecraftClient.getInstance();
        return mc.player != null && mc.world != null && mc.player.getAttackCooldownProgress(0.5f) >= 1.0f;
    }

    @Override
    protected void tickState() {
        setCooldown(50L);
        if (!canAct()) return;
        markActed();
    }
}
