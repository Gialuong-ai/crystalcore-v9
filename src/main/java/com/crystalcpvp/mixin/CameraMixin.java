package com.crystalcpvp.mixin;

import com.crystalcpvp.core.event.EventBus;
import com.crystalcpvp.core.event.events.CameraSetupEvent;
import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * TODO 1.21.x: Camera#update(...) la noi tinh lai goc camera moi frame.
 * Chu ky tham so (BlockView, Entity, boolean, boolean, float) kha on dinh qua
 * nhieu version nhung van kiem tra lai descriptor that su khi build, vi Mojang
 * co the doi thu tu/kieu tham so giua cac minor version.
 */
@Mixin(Camera.class)
public abstract class CameraMixin {

    @Inject(method = "update", at = @At("TAIL"))
    private void crystalcpvp$onCameraUpdate(CallbackInfo ci) {
        // De lay yaw/pitch that, them @Shadow private float yaw; @Shadow private float pitch;
        // roi truyen vao day thay vi gia tri 0f/0f mac dinh.
        EventBus.get().post(new CameraSetupEvent(0f, 0f));
    }
}
