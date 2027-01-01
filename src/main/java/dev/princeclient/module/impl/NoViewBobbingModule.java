package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.minecraft.client.MinecraftClient;

public final class NoViewBobbingModule extends Module {
    private boolean previousValue;

    public NoViewBobbingModule() {
        super("No View Bobbing", "Remove o balanco da camera ao andar.", ModuleCategory.VISUALS);
    }

    @Override
    protected void onEnable() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null) return;
        previousValue = client.options.getBobView().getValue();
        client.options.getBobView().setValue(false);
    }

    @Override
    protected void onDisable() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null) client.options.getBobView().setValue(previousValue);
    }
}
