package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;

public final class PreciseCoordinatesHudModule extends Module {
    public PreciseCoordinatesHudModule() {
        super("Precise Coordinates", "Mostra as coordenadas XYZ com casas decimais.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null) return;
            String label = String.format("X %.3f  Y %.3f  Z %.3f",
                    client.player.getX(), client.player.getY(), client.player.getZ());
            int width = client.textRenderer.getWidth(label);
            int x = 8, y = 256;
            context.fill(x - 4, y - 4, x + width + 4, y + 14, 0xAA0D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, 0xFFE8E4F0);
        });
    }
}
