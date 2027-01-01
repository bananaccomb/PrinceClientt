package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;

public final class PlayerRotationHudModule extends Module {
    public PlayerRotationHudModule() {
        super("Player Rotation HUD", "Mostra yaw e pitch atuais da camera.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null) return;
            String label = String.format("ROTATION: YAW %.1f | PITCH %.1f",
                    client.player.getYaw(), client.player.getPitch());
            int width = client.textRenderer.getWidth(label);
            int x = 8, y = 168;
            context.fill(x - 4, y - 4, x + width + 4, y + 14, 0xAA0D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, 0xFFE8E4F0);
        });
    }
}
