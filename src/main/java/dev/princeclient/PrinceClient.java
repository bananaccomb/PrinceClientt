package dev.princeclient;

import dev.princeclient.module.ModuleManager;
import dev.princeclient.module.ModuleRegistry;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PrinceClient implements ClientModInitializer {
    public static final String NAME = "Prince Client";
    public static final String VERSION = "1.0.0";
    public static final Logger LOGGER = LoggerFactory.getLogger(NAME);
    public static ModuleManager MODULES;

    @Override
    public void onInitializeClient() {
        MODULES = new ModuleManager();
        ModuleRegistry.registerAll(MODULES);
        LOGGER.info("{} v{} iniciado!", NAME, VERSION);
        LOGGER.info("{} módulos registrados.", MODULES.getModules().size());
    }
}
