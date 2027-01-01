package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.util.hit.EntityHitResult;
import java.util.ArrayList;
import java.util.List;

public final class TargetEffectsHudModule extends Module {
    public TargetEffectsHudModule() {
        super("Target Effects HUD", "Lista efeitos de pocao ativos na entidade mir ada.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || !(client.crosshairTarget instanceof EntityHitResult hit)
                    || !(hit.getEntity() instanceof LivingEntity target) || target == client.player) return;
            List<String> lines = new ArrayList<>();
            for (StatusEffectInstance effect : target.getStatusEffects()) {
                String name = effect.getEffectType().value().getName().getString();
                int seconds = Math.max(0, effect.getDuration()) / 20;
                lines.add(name + " " + (effect.getAmplifier() + 1) + " (" + seconds + "s)");
            }
            if (lines.isEmpty()) return;
            int width = 0;
            for (String line : lines) width = Math.max(width, client.textRenderer.getWidth(line));
            int x = client.getWindow().getScaledWidth() - width - 14;
            int y = 90;
            context.fill(x - 5, y - 5, x + width + 5, y + lines.size() * 12 + 2, 0xCC0D0B14);
            context.fill(x - 5, y - 5, x + width + 5, y - 3, 0xFF9B55FF);
            for (int i = 0; i < lines.size(); i++) {
                context.drawTextWithShadow(client.textRenderer, lines.get(i), x, y + i * 12, 0xFFE8E4F0);
            }
        });
    }
}
