package com.crystalcpvp.core.event.events;

import net.minecraft.entity.Entity;

/**
 * Marker event phat quanh EntityRenderDispatcher#render(...).
 * Khong mang san du lieu ve matrix/light - module render tu lay them qua
 * @Shadow/@Inject rieng neu can (xem comment trong EntityRenderDispatcherMixin).
 */
public final class EntityRenderEvent {

    public final Entity entity;

    public EntityRenderEvent(Entity entity) {
        this.entity = entity;
    }
}
