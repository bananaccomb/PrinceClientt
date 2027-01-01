package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public final class BiomeHudModule extends Module {
    public BiomeHudModule() {
        super("Biome HUD", "Mostra o bioma atual e as coordenadas da região.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;

            String biome = client.world.getBiome(client.player.getBlockPos())
                    .getKey()
                    .map(key -> key.getValue().getPath())
                    .orElse("unknown");
            String line = "BIOME: " + biome;
            int x = 8;
            int y = 146;
            int width = client.textRenderer.getWidth(line);
            context.fill(x - 4, y - 4, x + width + 4, y + 14, 0x990D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, line, x, y, 0xFFE8E4F0);
        });
    }
}
