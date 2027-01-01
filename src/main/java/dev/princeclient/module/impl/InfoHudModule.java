package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;

public final class InfoHudModule extends Module {
    public InfoHudModule() {
        super("Info HUD", "Exibe FPS, coordenadas e direcao na tela.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;
            renderHud(context, client);
        });
    }

    private void renderHud(DrawContext context, MinecraftClient client) {
        int x = 8;
        int y = 8;
        int fps = client.getCurrentFps();
        String coords = String.format("XYZ: %.1f / %.1f / %.1f",
                client.player.getX(), client.player.getY(), client.player.getZ());
        String direction = direction(client.player.getYaw());
        String[] lines = {
                "PRINCE CLIENT",
                "FPS: " + fps,
                coords,
                "Facing: " + direction
        };
        int width = 0;
        for (String line : lines) width = Math.max(width, client.textRenderer.getWidth(line));
        context.fill(x - 4, y - 4, x + width + 8, y + lines.length * 12 + 4, 0x990D0B14);
        context.fill(x - 4, y - 4, x + width + 8, y - 2, 0xFF9B55FF);
        for (int i = 0; i < lines.length; i++) {
            int color = i == 0 ? 0xFFC58AFF : 0xFFE8E4F0;
            context.drawTextWithShadow(client.textRenderer, lines[i], x, y + i * 12, color);
        }
    }

    private String direction(float yaw) {
        int quadrant = MathHelper.floor(yaw / 90.0f + 0.5f) & 3;
        return switch (quadrant) {
            case 0 -> "South";
            case 1 -> "West";
            case 2 -> "North";
            default -> "East";
        };
    }
}
