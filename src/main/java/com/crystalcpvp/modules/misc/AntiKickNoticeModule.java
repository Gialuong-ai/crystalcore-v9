package com.crystalcpvp.modules.misc;

import com.crystalcpvp.core.module.Category;
import com.crystalcpvp.core.module.Module;
import com.crystalcpvp.core.setting.BooleanSetting;

/**
 * Chi ghi log va canh bao phia client khi bi ngat ket noi (khong bypass server).
 */
public final class AntiKickNoticeModule extends Module {
    public final BooleanSetting logReason = register(new BooleanSetting("Log Reason", true));

    public AntiKickNoticeModule() {
        super("Anti Kick", Category.MISC, -1);
    }
}
