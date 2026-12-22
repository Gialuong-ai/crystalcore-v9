package com.crystalcpvp.modules.misc;

import com.crystalcpvp.core.module.Category;
import com.crystalcpvp.core.module.Module;
import com.crystalcpvp.core.setting.BooleanSetting;

/**
 * Canh bao nhip do thao tac phia client (khong the vuot qua xac thuc server).
 */
public final class AntiBanNoticeModule extends Module {
    public final BooleanSetting rateLimitWarn = register(new BooleanSetting("Rate Warn", true));

    public AntiBanNoticeModule() {
        super("Anti Ban", Category.MISC, -1);
    }
}
