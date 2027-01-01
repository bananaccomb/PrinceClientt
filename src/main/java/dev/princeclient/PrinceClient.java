package dev.princeclient;

import dev.princeclient.gui.ClickGuiScreen;
import dev.princeclient.module.ModuleManager;
import dev.princeclient.module.ModuleRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PrinceClient implements ClientModInitializer {
    public static final String NAME = "Prince Client";
    public static final String VERSION = "1.0.0";
    public static final Logger LOGGER = LoggerFactory.getLogger(NAME);
    public static ModuleManager MODULES;

    private static KeyBinding clickGuiKey;

    @Override
    public void onInitializeClient() {
        MODULES = new ModuleManager();
        ModuleRegistry.registerAll(MODULES);

        clickGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.princeclient.clickgui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.princeclient"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (clickGuiKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new ClickGuiScreen());
                } else if (client.currentScreen instanceof ClickGuiScreen) {
                    client.setScreen(null);
                }
            }
        });

        LOGGER.info("{} v{} iniciado!", NAME, VERSION);
        LOGGER.info("{} módulos registrados.", MODULES.getModules().size());
        LOGGER.info("ClickGUI: Right Shift");
    }
}
