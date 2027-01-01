package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;

public final class ServerAddressHudModule extends Module {
    public ServerAddressHudModule() {
        super("Server Address HUD", "Mostra o endereco do servidor conectado.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null) return;
            var server = client.getCurrentServerEntry();
            String address = server == null ? "SINGLEPLAYER" : server.address;
            String label = "SERVER: " + address;
            int width = client.textRenderer.getWidth(label);
            int x = 8, y = 212;
            context.fill(x - 4, y - 4, x + width + 4, y + 14, 0xAA0D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, 0xFFE8E4F0);
        });
    }
}
