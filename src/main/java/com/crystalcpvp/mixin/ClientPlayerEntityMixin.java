package com.crystalcpvp.mixin;

import com.crystalcpvp.core.event.EventBus;
import com.crystalcpvp.core.event.events.PlayerTickEvent;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * TODO 1.21.x: ClientPlayerEntity#tick() co the bi tach thanh nhieu method con
 * (vd tickMovement) tuy version. Kiem tra lai method muc tieu truoc khi build.
 */
@Mixin(ClientPlayerEntity.class)
public abstract class ClientPlayerEntityMixin {

    @Inject(method = "tick", at = @At("TAIL"))
    private void crystalcpvp$onPlayerTick(CallbackInfo ci) {
        EventBus.get().post(new PlayerTickEvent());
    }
}
