package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.EntityHitResult;

public final class TargetInfoModule extends Module {
    public TargetInfoModule() {
        super("Target Info", "Mostra informacoes da entidade sob a mira; somente visual.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;
            if (!(client.crosshairTarget instanceof EntityHitResult hit)) return;
            Entity target = hit.getEntity();
            if (target == client.player) return;
            render(context, client, target);
        });
    }

    private void render(DrawContext context, MinecraftClient client, Entity target) {
        String name = target.getName().getString();
        String health = target instanceof LivingEntity living
                ? String.format("HP: %.1f / %.1f", living.getHealth(), living.getMaxHealth())
                : "Entity";
        String type = target instanceof PlayerEntity ? "PLAYER" : target.getType().getName().getString();
        int width = Math.max(client.textRenderer.getWidth(name), Math.max(
                client.textRenderer.getWidth(health), client.textRenderer.getWidth(type)));
        int x = (client.getWindow().getScaledWidth() - width) / 2;
        int y = client.getWindow().getScaledHeight() / 2 + 28;
        context.fill(x - 8, y - 6, x + width + 8, y + 38, 0xCC0D0B14);
        context.fill(x - 8, y - 6, x + width + 8, y - 4, 0xFF9B55FF);
        context.drawTextWithShadow(client.textRenderer, name, x, y, 0xFFFFFFFF);
        context.drawTextWithShadow(client.textRenderer, type, x, y + 12, 0xFFB77AFF);
        context.drawTextWithShadow(client.textRenderer, health, x, y + 24, 0xFFE8E4F0);
    }
}
