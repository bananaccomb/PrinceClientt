package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;

public final class ChunkInfoHudModule extends Module {
    public ChunkInfoHudModule() {
        super("Chunk Info", "Mostra as coordenadas do chunk atual.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;
            BlockPos pos = client.player.getBlockPos();
            int chunkX = pos.getX() >> 4;
            int chunkZ = pos.getZ() >> 4;
            int localX = pos.getX() & 15;
            int localZ = pos.getZ() & 15;
            String label = "CHUNK: " + chunkX + ", " + chunkZ + "  LOCAL: " + localX + ", " + localZ;
            int x = 8, y = 56;
            int width = client.textRenderer.getWidth(label);
            context.fill(x - 4, y - 4, x + width + 4, y + 14, 0xAA0D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, 0xFFE8E4F0);
        });
    }
}
