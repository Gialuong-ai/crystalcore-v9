package com.crystalcpvp;

import com.crystalcpvp.core.config.ConfigManager;
import com.crystalcpvp.core.event.EventBus;
import com.crystalcpvp.core.event.events.TickEvent;
import com.crystalcpvp.core.module.Module;
import com.crystalcpvp.core.module.ModuleManager;
import com.crystalcpvp.core.module.StateMachineModule;
import com.crystalcpvp.gui.HudRenderer;
import com.crystalcpvp.modules.combat.*;
import com.crystalcpvp.modules.misc.*;
import com.crystalcpvp.modules.movement.PhaseModule;
import com.crystalcpvp.modules.render.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.loader.api.FabricLoader;

public final class CrystalCpvp implements ClientModInitializer {

    public static final String MOD_ID = "crystal-cpvp";
    public static final String CLIENT_NAME = "Obsidian Client";

    private static ConfigManager configManager;

    @Override
    public void onInitializeClient() {
        configManager = new ConfigManager(FabricLoader.getInstance().getGameDir());

        // Render / Visuals
        ModuleManager.get().register(new EspModule());
        ModuleManager.get().register(new FreecamModule());
        ModuleManager.get().register(new FreelockModule());
        ModuleManager.get().register(new HitboxModule());
        ModuleManager.get().register(new NameTagsModule());

        // Combat
        ModuleManager.get().register(new AnchorMacroModule());
        ModuleManager.get().register(new AnchorAuraModule());
        ModuleManager.get().register(new CrystalMacroModule());
        ModuleManager.get().register(new CrystalAuraModule());
        ModuleManager.get().register(new AutoTotemModule());
        ModuleManager.get().register(new PopTotemModule());
        ModuleManager.get().register(new AutoPearlSilentModule());
        ModuleManager.get().register(new KillAuraModule());
        ModuleManager.get().register(new AutoClickModule());
        ModuleManager.get().register(new AutoMendModule());
        ModuleManager.get().register(new AutoXpModule());

        // Movement
        ModuleManager.get().register(new PhaseModule());
        ModuleManager.get().register(new VelocityModule());

        // Misc
        ModuleManager.get().register(new AutoEzModule());
        ModuleManager.get().register(new AntiKickNoticeModule());
        ModuleManager.get().register(new AntiBanNoticeModule());

        configManager.load();

        HudRenderCallback.EVENT.register((drawContext, tickCounter) ->
                HudRenderer.render(drawContext));

        EventBus.get().subscribe(TickEvent.class, event -> {
            if (event.phase != TickEvent.Phase.END) return;
            for (Module m : ModuleManager.get().getModules()) {
                if (m instanceof StateMachineModule stateMachineModule) {
                    stateMachineModule.onModuleTick();
                }
            }
        });

        Runtime.getRuntime().addShutdownHook(new Thread(() -> configManager.save()));
    }

    public static ConfigManager getConfigManager() {
        return configManager;
    }
}
