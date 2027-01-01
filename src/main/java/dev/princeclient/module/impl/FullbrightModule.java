package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.minecraft.client.MinecraftClient;

public final class FullbrightModule extends Module {
    private double previousGamma = 1.0;

    public FullbrightModule() {
        super("Fullbright", "Aumenta o brilho do jogo enquanto estiver ativado.", ModuleCategory.VISUALS);
    }

    @Override
    protected void onEnable() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null) return;
        previousGamma = client.options.getGamma().getValue();
        client.options.getGamma().setValue(16.0);
    }

    @Override
    protected void onDisable() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null) client.options.getGamma().setValue(previousGamma);
    }
}
