package com.crystalcpvp.modules.combat;

import com.crystalcpvp.core.module.Category;
import com.crystalcpvp.core.module.StateMachineModule;
import com.crystalcpvp.core.setting.BooleanSetting;
import com.crystalcpvp.core.setting.NumberSetting;
import net.minecraft.client.MinecraftClient;

public final class AnchorMacroModule extends StateMachineModule {
    private enum State { IDLE, CHARGE, DETONATE, RESTORE }
    private State state = State.IDLE;

    public final NumberSetting delayMs = register(new NumberSetting("Delay (ms)", 50.0, 0.0, 300.0, 10.0));
    public final BooleanSetting autoRestore = register(new BooleanSetting("Auto Restore", true));

    public AnchorMacroModule() {
        super("Anchor Macro", Category.COMBAT, -1);
    }

    @Override
    protected boolean checkPreconditions() {
        MinecraftClient mc = MinecraftClient.getInstance();
        return mc.player != null && mc.world != null && mc.currentScreen == null;
    }

    @Override
    protected void tickState() {
        setCooldown(delayMs.get().longValue());
        if (!canAct()) return;
        switch (state) {
            case IDLE -> state = State.CHARGE;
            case CHARGE -> { state = State.DETONATE; markActed(); }
            case DETONATE -> { state = State.RESTORE; markActed(); }
            case RESTORE -> { state = State.IDLE; markActed(); }
        }
    }
}
