package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;

public final class WorldAgeHudModule extends Module {
    public WorldAgeHudModule() {
        super("World Age HUD", "Mostra o total de dias e ticks desde a criacao do mundo.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;
            long ticks = client.world.getTime();
            long days = ticks / 24000L;
            long dayTicks = Math.floorMod(ticks, 24000L);
            String label = "WORLD AGE: " + days + "d " + dayTicks + "t";
            int width = client.textRenderer.getWidth(label);
            int x = client.getWindow().getScaledWidth() - width - 12;
            int y = 72;
            context.fill(x - 4, y - 4, x + width + 4, y + 14, 0xAA0D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, 0xFFE8E4F0);
        });
    }
}
