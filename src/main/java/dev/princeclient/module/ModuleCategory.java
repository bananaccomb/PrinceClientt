
package dev.princeclient.module;

public enum ModuleCategory {
    COMBAT("Combat"),
    VISUALS("Visuals"),
    ANIMATIONS("Animations"),
    COSMETICS("Cosmetics"),
    WORLD("World"),
    RENDER("Render"),
    MISC("Misc");

    private final String displayName;

    ModuleCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
