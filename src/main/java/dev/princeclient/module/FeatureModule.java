
package dev.princeclient.module;

public class FeatureModule extends Module {

    public FeatureModule(
            String name,
            String description,
            ModuleCategory category
    ) {
        super(name, description, category);
    }

    @Override
    protected void onEnable() {
        System.out.println("[Prince Client] " + getName() + " ativado!");
    }

    @Override
    protected void onDisable() {
        System.out.println("[Prince Client] " + getName() + " desativado!");
    }
}
