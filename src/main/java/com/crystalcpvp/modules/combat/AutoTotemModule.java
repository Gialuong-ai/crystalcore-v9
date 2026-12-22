package com.crystalcpvp.modules.combat;

import com.crystalcpvp.core.module.Category;
import com.crystalcpvp.core.module.StateMachineModule;
import com.crystalcpvp.core.setting.NumberSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;

public final class AutoTotemModule extends StateMachineModule {
    public final NumberSetting delayMs = register(new NumberSetting("Delay (ms)", 50.0, 0.0, 300.0, 10.0));
    public final NumberSetting healthThreshold = register(new NumberSetting("Health", 20.0, 1.0, 20.0, 1.0));

    public AutoTotemModule() {
        super("Auto Totem", Category.COMBAT, -1);
    }

    @Override
    protected boolean checkPreconditions() {
        MinecraftClient mc = MinecraftClient.getInstance();
        return mc.player != null && mc.player.getOffHandStack().getItem() != Items.TOTEM_OF_UNDYING;
    }

    @Override
    protected void tickState() {
        setCooldown(delayMs.get().longValue());
        if (!canAct()) return;
        markActed();
    }
}
