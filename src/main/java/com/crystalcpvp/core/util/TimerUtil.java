package com.crystalcpvp.core.util;

/**
 * Bo dem thoi gian/cooldown don gian dua tren System.currentTimeMillis(),
 * dung cho state machine cua module (vd gioi han so lan hanh dong/giay).
 */
public final class TimerUtil {

    private long lastMillis = System.currentTimeMillis();

    public void reset() {
        lastMillis = System.currentTimeMillis();
    }

    public boolean hasElapsed(long millis) {
        return System.currentTimeMillis() - lastMillis >= millis;
    }

    public long elapsed() {
        return System.currentTimeMillis() - lastMillis;
    }
}
