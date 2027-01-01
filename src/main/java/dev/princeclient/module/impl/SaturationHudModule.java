package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;

public final class SaturationHudModule extends Module {
    public SaturationHudModule() {
        super("Saturation HUD", "Mostra o nivel de saturacao da fome.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;
            float saturation = client.player.getHungerManager().getSaturationLevel();
            String label = String.format("SATURATION: %.1f", saturation);
            int x = 8, y = client.getWindow().getScaledHeight() - 58;
            int width = client.textRenderer.getWidth(label);
            context.fill(x - 4, y - 4, x + width + 4, y + 14, 0x990D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, saturation <= 2 ? 0xFFFF7777 : 0xFFE8E4F0);
        });
    }
}
