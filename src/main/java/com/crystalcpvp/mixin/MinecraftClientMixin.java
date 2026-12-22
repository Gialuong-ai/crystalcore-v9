package com.crystalcpvp.mixin;

import com.crystalcpvp.core.event.EventBus;
import com.crystalcpvp.core.event.events.TickEvent;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * TODO 1.21.x: "tick" la method chinh cua vong lap client (chay moi game tick).
 * Ten method it doi giua cac minor version nhung van nen doi chieu lai qua
 * Yarn mappings/Linkie khi nang version, de phong truong hop bi doi ten/tach method.
 */
@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {

    @Inject(method = "tick", at = @At("HEAD"))
    private void crystalcpvp$onTickStart(CallbackInfo ci) {
        EventBus.get().post(new TickEvent(TickEvent.Phase.START));
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void crystalcpvp$onTickEnd(CallbackInfo ci) {
        EventBus.get().post(new TickEvent(TickEvent.Phase.END));
    }
}
