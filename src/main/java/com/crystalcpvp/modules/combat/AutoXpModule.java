package com.crystalcpvp.modules.combat;

import com.crystalcpvp.core.module.Category;
import com.crystalcpvp.core.module.StateMachineModule;
import com.crystalcpvp.core.util.InventoryHelper;
import com.crystalcpvp.core.setting.BooleanSetting;
import com.crystalcpvp.core.setting.NumberSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public final class AutoXpModule extends StateMachineModule {
    public final NumberSetting delayMs = register(new NumberSetting("Delay (ms)", 40.0, 0.0, 200.0, 10.0));
    public final BooleanSetting silentSwap = register(new BooleanSetting("Silent Swap", true));

    public AutoXpModule() {
        super("Auto XP", Category.COMBAT, -1);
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

        MinecraftClient mc = MinecraftClient.getInstance();
        int xpSlot = InventoryHelper.findHotbarSlot(Items.EXPERIENCE_BOTTLE);
        if (xpSlot == -1) return;

        int savedSlot = mc.player.getInventory().selectedSlot;
        mc.player.getInventory().selectedSlot = xpSlot;
        mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
        if (silentSwap.get()) {
            mc.player.getInventory().selectedSlot = savedSlot;
        }
        markActed();
    }
}
