package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;

public final class WorldTimeHudModule extends Module {
    public WorldTimeHudModule() {
        super("World Time HUD", "Mostra o horario do mundo em formato de relogio Minecraft.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;
            long time = Math.floorMod(client.world.getTimeOfDay(), 24000L);
            long totalMinutes = (time * 60L / 1000L + 360L) % 1440L;
            long hour = totalMinutes / 60L;
            long minute = totalMinutes % 60L;
            String label = String.format("WORLD TIME: %02d:%02d", hour, minute);
            int width = client.textRenderer.getWidth(label);
            int x = client.getWindow().getScaledWidth() - width - 12;
            int y = 50;
            context.fill(x - 4, y - 4, x + width + 4, y + 14, 0xAA0D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, 0xFFE8E4F0);
        });
    }
}
