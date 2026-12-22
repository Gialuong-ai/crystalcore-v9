package com.crystalcpvp.core.module;

import com.crystalcpvp.core.util.TimerUtil;

/**
 * Lop nen cho cac module "thao tac" (tuong tac inventory/world): chay theo
 * state machine + cooldown giua cac hanh dong + kiem tra dieu kien kich hoat
 * truoc khi chuyen trang thai. Module cu the se ke thua lop nay va tu dinh
 * nghia enum trang thai + logic transition rieng (khong trien khai o day).
 */
public abstract class StateMachineModule extends Module {

    private final TimerUtil cooldown = new TimerUtil();
    private long cooldownMillis = 0;

    protected StateMachineModule(String name, Category category, int defaultKey) {
        super(name, category, defaultKey);
    }

    protected final void setCooldown(long millis) {
        this.cooldownMillis = millis;
    }

    protected final boolean canAct() {
        return cooldown.hasElapsed(cooldownMillis);
    }

    protected final void markActed() {
        cooldown.reset();
    }

    /**
     * Dieu kien tien quyet rieng cua module (vd: dang trong tran dau, co item
     * can thiet, khong dang trong GUI khac...). Module con BAT BUOC trien khai.
     */
    protected abstract boolean checkPreconditions();

    /**
     * Mot buoc cua state machine, goi moi tick khi module dang bat va
     * checkPreconditions() == true. Hanh dong world/inventory thuc su nam o day,
     * do module con tu viet.
     */
    protected abstract void tickState();

    public final void onModuleTick() {
        if (!isEnabled() || !checkPreconditions()) return;
        tickState();
    }
}
