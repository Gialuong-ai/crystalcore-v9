package com.crystalcpvp.mixin;

import com.crystalcpvp.core.module.ModuleManager;
import net.minecraft.client.Keyboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * TODO 1.21.x: "onKey" la noi GLFW bao key event (window, key, scancode, action, modifiers)
 * ve client. Tham so nay kha on dinh nhung van nen doi chieu lai khi nang version.
 */
@Mixin(Keyboard.class)
public abstract class KeyboardMixin {

    private static final int GLFW_PRESS = 1;

    @Inject(method = "onKey", at = @At("HEAD"))
    private void crystalcpvp$onKey(long window, int key, int scancode, int action, int modifiers, CallbackInfo ci) {
        if (action == GLFW_PRESS) {
            ModuleManager.get().onKeyPress(key);
        }
    }
}
