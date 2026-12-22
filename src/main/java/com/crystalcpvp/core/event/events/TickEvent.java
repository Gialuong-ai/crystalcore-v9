package com.crystalcpvp.core.event.events;

/** Phat ra o dau/cuoi moi tick client (xem MinecraftClientMixin). */
public final class TickEvent {

    public enum Phase { START, END }

    public final Phase phase;

    public TickEvent(Phase phase) {
        this.phase = phase;
    }
}
