package com.crystalcpvp.core.module;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

public final class ModuleManager {

    private static final ModuleManager INSTANCE = new ModuleManager();

    private final List<Module> modules = new ArrayList<>();
    private final Map<String, Module> byName = new HashMap<>();

    private ModuleManager() {}

    public static ModuleManager get() {
        return INSTANCE;
    }

    public void register(Module module) {
        modules.add(module);
        byName.put(module.getName().toLowerCase(Locale.ROOT), module);
    }

    public List<Module> getModules() {
        return Collections.unmodifiableList(modules);
    }

    public List<Module> getByCategory(Category category) {
        List<Module> out = new ArrayList<>();
        for (Module m : modules) {
            if (m.getCategory() == category) out.add(m);
        }
        return out;
    }

    public Optional<Module> getByName(String name) {
        return Optional.ofNullable(byName.get(name.toLowerCase(Locale.ROOT)));
    }

    public void onKeyPress(int key) {
        for (Module m : modules) {
            if (m.getKeyBind() == key) m.toggle();
        }
    }

    // TODO: Dang ky cac module cu the (Esp, Freecam, KillAura, AutoTotem, ...) tai day,
    // vi du trong CrystalCpvp#onInitializeClient():
    //     ModuleManager.get().register(new TenModuleCuaBan());
    // Khong co module nao duoc dang ky san trong khung nay.
}
