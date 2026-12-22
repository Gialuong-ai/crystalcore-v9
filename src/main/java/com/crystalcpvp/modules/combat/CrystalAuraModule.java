package com.crystalcpvp.modules.combat;

import com.crystalcpvp.core.module.Category;
import com.crystalcpvp.core.module.StateMachineModule;
import com.crystalcpvp.core.setting.BooleanSetting;
import com.crystalcpvp.core.setting.NumberSetting;
import net.minecraft.client.MinecraftClient;

public final class CrystalAuraModule extends StateMachineModule {
    public final NumberSetting range = register(new NumberSetting("Range", 4.5, 2.0, 6.0, 0.1));
    public final NumberSetting minDamage = register(new NumberSetting("Min Damage", 6.0, 1.0, 20.0, 0.5));
    public final BooleanSetting antiSuicide = register(new BooleanSetting("Anti Suicide", true));

    public CrystalAuraModule() {
        super("Crystal Aura", Category.COMBAT, -1);
    }

    @Override
    protected boolean checkPreconditions() {
        MinecraftClient mc = MinecraftClient.getInstance();
        return mc.player != null && mc.world != null;
    }

    @Override
    protected void tickState() {
        setCooldown(50L);
        if (!canAct()) return;
        markActed();
    }
}
