package com.crystalcpvp.core.module;

public enum Category {
    FAVORITES("Favorites"),
    COMBAT("Combat"),
    MOVEMENT("Movement"),
    RENDER("Visuals"),
    MISC("Misc");

    private final String displayName;

    Category(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
