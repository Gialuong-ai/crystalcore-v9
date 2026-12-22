package com.crystalcpvp.core.setting;

import java.util.List;

public final class ModeSetting extends Setting<String> {

    private final List<String> modes;

    public ModeSetting(String name, List<String> modes, String defaultMode) {
        super(name, defaultMode);
        this.modes = modes;
    }

    public List<String> getModes() { return modes; }

    public void cycleNext() {
        int idx = modes.indexOf(get());
        set(modes.get((idx + 1) % modes.size()));
    }
}
