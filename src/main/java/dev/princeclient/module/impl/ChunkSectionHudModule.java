package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

public final class ChunkSectionHudModule extends Module {
    public ChunkSectionHudModule() {
        super("Chunk Section HUD", "Mostra a secao vertical de 16 blocos onde o jogador esta.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null) return;
            int sectionY = Math.floorDiv(client.player.getBlockY(), 16);
            int localY = Math.floorMod(client.player.getBlockY(), 16);
            String label = "SECTION Y: " + sectionY + " | LOCAL Y: " + localY;
            int width = client.textRenderer.getWidth(label);
            int x = 8, y = 300;
            context.fill(x - 4, y - 4, x + width + 4, y + 14, 0xAA0D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, 0xFFE8E4F0);
        });
    }
}
