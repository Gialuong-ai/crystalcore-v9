package com.crystalcpvp.mixin;

import com.crystalcpvp.core.event.EventBus;
import com.crystalcpvp.core.event.events.WorldJoinEvent;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * TODO 1.21.x: "onGameJoin" nhan GameJoinS2CPacket khi client chinh thuc vao world.
 * Kiem tra lai ten class packet (namespace net.minecraft.network.packet.s2c.play)
 * va ten method, vi cau truc goi packet co the duoc Mojang to chuc lai.
 */
@Mixin(ClientPlayNetworkHandler.class)
public abstract class ClientPlayNetworkHandlerMixin {

    @Inject(method = "onGameJoin", at = @At("HEAD"))
    private void crystalcpvp$onGameJoin(GameJoinS2CPacket packet, CallbackInfo ci) {
        EventBus.get().post(new WorldJoinEvent());
    }
}
