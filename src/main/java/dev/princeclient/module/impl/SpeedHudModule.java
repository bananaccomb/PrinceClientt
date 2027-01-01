package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public final class SpeedHudModule extends Module {
    public SpeedHudModule() {
        super("Speed HUD", "Mostra sua velocidade horizontal em blocos por segundo.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;
            double dx = client.player.getX() - client.player.prevX;
            double dz = client.player.getZ() - client.player.prevZ;
            double bps = Math.sqrt(dx * dx + dz * dz) * 20.0;
            String label = String.format("SPEED: %.2f b/s", bps);
            int x = 8;
            int y = 22;
            int width = client.textRenderer.getWidth(label);
            context.fill(x - 4, y - 4, x + width + 4, y + 14, 0x990D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, 0xFFE8E4F0);
        });
    }
}
