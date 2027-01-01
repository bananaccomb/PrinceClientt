package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;

import java.util.List;

public final class EntityCounterHudModule extends Module {
    public EntityCounterHudModule() {
        super("Entity Counter", "Conta jogadores, criaturas hostis e outras criaturas vivas proximas.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;

            List<LivingEntity> nearby = client.world.getEntitiesByClass(
                    LivingEntity.class,
                    client.player.getBoundingBox().expand(32.0),
                    entity -> entity.isAlive() && entity != client.player
            );

            int players = 0;
            int hostile = 0;
            int other = 0;
            for (LivingEntity entity : nearby) {
                if (entity instanceof PlayerEntity) players++;
                else if (entity instanceof HostileEntity) hostile++;
                else other++;
            }

            String[] lines = {
                    "ENTITIES  (32m)",
                    "Players: " + players,
                    "Hostile: " + hostile,
                    "Other: " + other
            };
            int width = 0;
            for (String line : lines) width = Math.max(width, client.textRenderer.getWidth(line));
            int x = 8;
            int y = 176;
            context.fill(x - 4, y - 4, x + width + 4, y + lines.length * 12 + 2, 0x990D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            for (int i = 0; i < lines.length; i++) {
                int color = i == 0 ? 0xFFC58AFF : 0xFFE8E4F0;
                context.drawTextWithShadow(client.textRenderer, lines[i], x, y + i * 12, color);
            }
        });
    }
}
