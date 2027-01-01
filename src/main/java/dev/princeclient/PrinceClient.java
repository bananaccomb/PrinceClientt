
package dev.princeclient;

import dev.princeclient.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PrinceClient implements ClientModInitializer {

    public static final String NAME = "Prince Client";
    public static final String VERSION = "1.0.0";

    public static final Logger LOGGER =
            LoggerFactory.getLogger(NAME);

    public static ModuleManager MODULES;

    @Override
    public void onInitializeClient() {
        MODULES = new ModuleManager();

        LOGGER.info("Prince Client iniciado!");
        LOGGER.info("Versao: {}", VERSION);
        LOGGER.info("Sistema de modulos carregado!");
    }
}
