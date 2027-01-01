package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public final class WorldInfoHudModule extends Module {
    public WorldInfoHudModule() {
        super("World Info HUD", "Mostra dimensao, horario e dificuldade.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;

            String dimension = client.world.getRegistryKey().getValue().getPath();
            String time = formatTime(client.world.getTimeOfDay());
            String difficulty = client.world.getDifficulty().getName();
            String[] lines = {
                    "WORLD",
                    "DIM: " + dimension,
                    "TIME: " + time,
                    "DIFFICULTY: " + difficulty
            };

            int width = 0;
            for (String line : lines) width = Math.max(width, client.textRenderer.getWidth(line));
            int x = 8;
            int y = 124;
            context.fill(x - 4, y - 4, x + width + 4, y + lines.length * 12 + 2, 0x990D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            for (int i = 0; i < lines.length; i++) {
                int color = i == 0 ? 0xFFC58AFF : 0xFFE8E4F0;
                context.drawTextWithShadow(client.textRenderer, lines[i], x, y + i * 12, color);
            }
        });
    }

    private String formatTime(long worldTime) {
        long dayTime = Math.floorMod(worldTime, 24000L);
        int hours = (int) ((dayTime / 1000L + 6L) % 24L);
        int minutes = (int) ((dayTime % 1000L) * 60L / 1000L);
        return String.format("%02d:%02d", hours, minutes);
    }
}
