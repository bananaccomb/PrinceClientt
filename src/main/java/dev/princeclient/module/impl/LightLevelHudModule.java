package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public final class LightLevelHudModule extends Module {
    public LightLevelHudModule() {
        super("Light Level HUD", "Mostra o nivel de luz no local onde voce esta.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;

            int light = client.world.getLightLevel(client.player.getBlockPos());
            String label = "LIGHT: " + light + "/15";
            int x = 8;
            int y = 64;
            int width = client.textRenderer.getWidth(label);
            context.fill(x - 4, y - 4, x + width + 4, y + 14, 0x990D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, light <= 7 ? 0xFFFF7777 : 0xFFE8E4F0);
        });
    }
}
