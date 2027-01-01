package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;

public final class PlayerVelocityHudModule extends Module {
    public PlayerVelocityHudModule() {
        super("Player Velocity HUD", "Mostra velocidade horizontal e vertical em blocos por tick.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null) return;
            var velocity = client.player.getVelocity();
            double horizontal = Math.sqrt(velocity.x * velocity.x + velocity.z * velocity.z) * 20.0;
            double vertical = velocity.y * 20.0;
            String label = String.format("VELOCITY: %.2f H | %.2f V", horizontal, vertical);
            int width = client.textRenderer.getWidth(label);
            int x = 8, y = 146;
            context.fill(x - 4, y - 4, x + width + 4, y + 14, 0xAA0D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, 0xFFE8E4F0);
        });
    }
}
