package com.gemstones.model;

//Перелічення категорій дорогоцінного каміння.
public enum GemstoneCategory {
    PRECIOUS("Дорогоцінний"),
    SEMI_PRECIOUS("Напівкоштовний"),
    ORNAMENTAL("Виробний");

    private final String displayName;

    GemstoneCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}