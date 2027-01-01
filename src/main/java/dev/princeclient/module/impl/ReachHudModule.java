package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.EntityHitResult;

public final class ReachHudModule extends Module {
    public ReachHudModule() {
        super("Reach HUD", "Mostra a distancia ate a entidade apontada; apenas informativo.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;
            if (!(client.crosshairTarget instanceof EntityHitResult hit)) return;

            Entity target = hit.getEntity();
            if (target == client.player || !target.isAlive()) return;

            double distance = client.player.getCameraPosVec(tickCounter.getTickDelta(true))
                    .distanceTo(target.getBoundingBox().getCenter());
            String name = target.getName().getString();
            String distanceText = String.format("DISTANCE: %.2f blocks", distance);
            String type = target instanceof LivingEntity ? "LIVING ENTITY" : "ENTITY";

            int width = Math.max(client.textRenderer.getWidth(name),
                    Math.max(client.textRenderer.getWidth(distanceText), client.textRenderer.getWidth(type)));
            int x = (client.getWindow().getScaledWidth() - width) / 2;
            int y = client.getWindow().getScaledHeight() / 2 + 72;
            context.fill(x - 7, y - 5, x + width + 7, y + 42, 0xCC0D0B14);
            context.fill(x - 7, y - 5, x + width + 7, y - 3, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, name, x, y, 0xFFFFFFFF);
            context.drawTextWithShadow(client.textRenderer, type, x, y + 12, 0xFFB77AFF);
            context.drawTextWithShadow(client.textRenderer, distanceText, x, y + 26, 0xFFE8E4F0);
        });
    }
}
