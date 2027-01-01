
package dev.princeclient.module;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class ModuleManager {

    private final List<Module> modules = new ArrayList<>();

    public void register(Module module) {
        modules.add(module);
    }

    public Optional<Module> getModule(String name) {
        return modules.stream()
                .filter(module ->
                        module.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    public List<Module> getModules() {
        return Collections.unmodifiableList(modules);
    }

    public List<Module> getModules(ModuleCategory category) {
        return modules.stream()
                .filter(module ->
                        module.getCategory() == category)
                .toList();
    }

    public void disableAll() {
        modules.forEach(module -> module.setEnabled(false));
    }
}
