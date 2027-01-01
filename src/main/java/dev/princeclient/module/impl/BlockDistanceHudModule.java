package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;

public final class BlockDistanceHudModule extends Module {
    public BlockDistanceHudModule() {
        super("Block Distance", "Mostra a distancia ate o bloco apontado.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null || !(client.crosshairTarget instanceof BlockHitResult hit)
                    || client.crosshairTarget.getType() != HitResult.Type.BLOCK) return;
            double distance = client.player.getEyePos().distanceTo(hit.getPos());
            String label = String.format("BLOCK DISTANCE: %.2f m", distance);
            int width = client.textRenderer.getWidth(label);
            int x = 8;
            int y = client.getWindow().getScaledHeight() - 120;
            context.fill(x - 4, y - 4, x + width + 4, y + 14, 0xAA0D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, 0xFFE8E4F0);
        });
    }
}
