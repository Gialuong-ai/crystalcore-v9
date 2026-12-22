package com.crystalcpvp.modules.combat;

import com.crystalcpvp.core.module.Category;
import com.crystalcpvp.core.module.StateMachineModule;
import com.crystalcpvp.core.util.InventoryHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public final class AutoPearlSilentModule extends StateMachineModule {
    private enum State { IDLE, THROW, RESTORE }
    private State state = State.IDLE;
    private int savedSlot = -1;

    public AutoPearlSilentModule() {
        super("Auto Pearl Silent", Category.COMBAT, -1);
    }

    @Override
    protected void onEnable() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) {
            setEnabled(false);
            return;
        }
        int slot = InventoryHelper.findHotbarSlot(Items.ENDER_PEARL);
        if (slot == -1) {
            setEnabled(false);
            return;
        }
        savedSlot = mc.player.getInventory().selectedSlot;
        mc.player.getInventory().selectedSlot = slot;
        state = State.THROW;
    }

    @Override
    protected boolean checkPreconditions() {
        return MinecraftClient.getInstance().player != null && MinecraftClient.getInstance().interactionManager != null;
    }

    @Override
    protected void tickState() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (state == State.THROW) {
            mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
            state = State.RESTORE;
        } else if (state == State.RESTORE) {
            if (savedSlot != -1) {
                mc.player.getInventory().selectedSlot = savedSlot;
            }
            state = State.IDLE;
            setEnabled(false);
        }
    }
}
