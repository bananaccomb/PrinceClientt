package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.EntityHitResult;

public final class TargetNameHudModule extends Module {
    public TargetNameHudModule() {
        super("Target Name HUD", "Exibe o nome da entidade que esta sob a mira.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || !(client.crosshairTarget instanceof EntityHitResult hit)
                    || hit.getEntity() == client.player) return;
            String label = "TARGET: " + hit.getEntity().getName().getString();
            int width = client.textRenderer.getWidth(label);
            int x = (client.getWindow().getScaledWidth() - width) / 2;
            int y = client.getWindow().getScaledHeight() / 2 + 248;
            context.fill(x - 5, y - 4, x + width + 5, y + 14, 0xCC0D0B14);
            context.fill(x - 5, y - 4, x + width + 5, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, 0xFFE8E4F0);
        });
    }
}
