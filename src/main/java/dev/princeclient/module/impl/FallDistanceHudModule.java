package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;

public final class FallDistanceHudModule extends Module {
    public FallDistanceHudModule() {
        super("Fall Distance HUD", "Exibe a distancia da queda atual.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null || client.player.isOnGround()) return;
            float distance = client.player.fallDistance;
            if (distance < 0.1f) return;
            String label = String.format("FALL: %.1f BLOCKS", distance);
            int x = 8, y = client.getWindow().getScaledHeight() - 98;
            int width = client.textRenderer.getWidth(label);
            context.fill(x - 4, y - 4, x + width + 4, y + 14, 0xAA0D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, distance >= 3.0f ? 0xFFFF7777 : 0xFFE8E4F0);
        });
    }
}
