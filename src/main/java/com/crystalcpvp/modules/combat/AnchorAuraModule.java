package com.crystalcpvp.modules.combat;

import com.crystalcpvp.core.module.Category;
import com.crystalcpvp.core.module.StateMachineModule;
import com.crystalcpvp.core.setting.NumberSetting;
import net.minecraft.client.MinecraftClient;

public final class AnchorAuraModule extends StateMachineModule {
    private enum State { IDLE, PLACE, CHARGE, BREAK }
    private State state = State.IDLE;

    public final NumberSetting range = register(new NumberSetting("Range", 4.5, 2.0, 6.0, 0.1));
    public final NumberSetting delayMs = register(new NumberSetting("Delay (ms)", 60.0, 0.0, 400.0, 10.0));

    public AnchorAuraModule() {
        super("Anchor Aura", Category.COMBAT, -1);
    }

    @Override
    protected boolean checkPreconditions() {
        MinecraftClient mc = MinecraftClient.getInstance();
        return mc.player != null && mc.world != null;
    }

    @Override
    protected void tickState() {
        setCooldown(delayMs.get().longValue());
        if (!canAct()) return;
        state = State.values()[(state.ordinal() + 1) % State.values().length];
        markActed();
    }
}
