package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.hit.EntityHitResult;

public final class EntityDistanceHudModule extends Module {
    public EntityDistanceHudModule() {
        super("Entity Distance", "Mostra a distancia exata ate a entidade apontada.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null || !(client.crosshairTarget instanceof EntityHitResult hit)) return;
            Entity target = hit.getEntity();
            if (target == client.player) return;
            double distance = client.player.getEyePos().distanceTo(target.getPos());
            String label = String.format("DISTANCE: %.2f m", distance);
            int width = client.textRenderer.getWidth(label);
            int x = (client.getWindow().getScaledWidth() - width) / 2;
            int y = client.getWindow().getScaledHeight() / 2 + 62;
            context.fill(x - 6, y - 4, x + width + 6, y + 14, 0xCC0D0B14);
            context.fill(x - 6, y - 4, x + width + 6, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, 0xFFE8E4F0);
        });
    }
}
