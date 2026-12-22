package com.crystalcpvp.mixin;

import com.crystalcpvp.core.event.EventBus;
import com.crystalcpvp.core.event.events.EntityRenderEvent;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * TODO 1.21.x: EntityRenderDispatcher#render(...) bi overload va tham so da doi
 * nhieu lan qua cac version (vd refactor "Entity Render State"). Method nay CHAC
 * CHAN can doi chieu lai descriptor chinh xac truoc khi build - neu bi overload,
 * phai ghi ro full descriptor trong @Inject(method = "render(Lnet/minecraft/...;)V").
 * O day chi inject HEAD khong bat tham so goc, de tranh loi lech signature.
 */
@Mixin(EntityRenderDispatcher.class)
public abstract class EntityRenderDispatcherMixin {

    @Inject(method = "render", at = @At("HEAD"))
    private void crystalcpvp$onEntityRenderStart(CallbackInfo ci) {
        // Khong co du lieu entity cu the o day (tranh capture sai tham so).
        // Module render (vd ESP) neu tu trien khai nen tu viet mixin rieng
        // voi signature chinh xac da kiem chung, hoac dung Fabric API render events.
        EventBus.get().post(new EntityRenderEvent(null));
    }
}
