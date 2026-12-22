package com.crystalcpvp.modules.combat;

import com.crystalcpvp.core.module.Category;
import com.crystalcpvp.core.module.StateMachineModule;
import com.crystalcpvp.core.setting.NumberSetting;
import net.minecraft.client.MinecraftClient;

public final class CrystalMacroModule extends StateMachineModule {
    private enum State { IDLE, PLACE, ATTACK }
    private State state = State.IDLE;

    public final NumberSetting placeDelay = register(new NumberSetting("Place Delay", 40.0, 0.0, 250.0, 5.0));
    public final NumberSetting breakDelay = register(new NumberSetting("Break Delay", 40.0, 0.0, 250.0, 5.0));

    public CrystalMacroModule() {
        super("Crystal Macro", Category.COMBAT, -1);
    }

    @Override
    protected boolean checkPreconditions() {
        MinecraftClient mc = MinecraftClient.getInstance();
        return mc.player != null && mc.world != null && mc.currentScreen == null;
    }

    @Override
    protected void tickState() {
        long delay = (state == State.PLACE) ? placeDelay.get().longValue() : breakDelay.get().longValue();
        setCooldown(delay);
        if (!canAct()) return;
        state = (state == State.PLACE) ? State.ATTACK : State.PLACE;
        markActed();
    }
}
