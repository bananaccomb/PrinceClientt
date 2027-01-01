package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;

public final class NetherCoordsHudModule extends Module {
    public NetherCoordsHudModule() {
        super("Nether Coordinates", "Calcula as coordenadas equivalentes entre Overworld e Nether.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;
            String dimension = client.world.getRegistryKey().getValue().getPath();
            if (!dimension.equals("overworld") && !dimension.equals("the_nether")) return;
            double scale = dimension.equals("overworld") ? 0.125 : 8.0;
            int xCoord = (int) Math.floor(client.player.getX() * scale);
            int zCoord = (int) Math.floor(client.player.getZ() * scale);
            String label = (dimension.equals("overworld") ? "NETHER" : "OVERWORLD")
                    + " X: " + xCoord + " Z: " + zCoord;
            int width = client.textRenderer.getWidth(label);
            int x = 8;
            int y = 80;
            context.fill(x - 4, y - 4, x + width + 4, y + 14, 0xAA0D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, 0xFFE8E4F0);
        });
    }
}
