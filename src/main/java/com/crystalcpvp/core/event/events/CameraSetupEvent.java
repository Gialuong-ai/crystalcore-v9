package com.crystalcpvp.core.event.events;

/**
 * Phat ra sau Camera#update() moi frame.
 * TODO 1.21.x: neu module can doc/ghi yaw-pitch that cua Camera, them @Shadow
 * tuong ung trong CameraMixin va truyen gia tri vao day thay vi 0f/0f mac dinh.
 */
public final class CameraSetupEvent {

    private float yaw;
    private float pitch;
    private boolean cancelled = false;

    public CameraSetupEvent(float yaw, float pitch) {
        this.yaw = yaw;
        this.pitch = pitch;
    }

    public float getYaw() { return yaw; }
    public float getPitch() { return pitch; }
    public void setYaw(float yaw) { this.yaw = yaw; }
    public void setPitch(float pitch) { this.pitch = pitch; }
    public boolean isCancelled() { return cancelled; }
    public void setCancelled(boolean cancelled) { this.cancelled = cancelled; }
}
