package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.BlockState;

public final class BlockInfoHudModule extends Module {
    public BlockInfoHudModule() {
        super("Block Info", "Mostra o bloco apontado e suas coordenadas.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;
            if (!(client.crosshairTarget instanceof BlockHitResult hit)
                    || client.crosshairTarget.getType() != HitResult.Type.BLOCK) return;

            BlockPos pos = hit.getBlockPos();
            BlockState state = client.world.getBlockState(pos);
            String blockName = state.getBlock().getName().getString();
            String coords = pos.getX() + ", " + pos.getY() + ", " + pos.getZ();
            String id = state.getBlock().getRegistryEntry().registryKey().getValue().toString();
            String[] lines = {"BLOCK INFO", blockName, coords, id};
            int width = 0;
            for (String line : lines) width = Math.max(width, client.textRenderer.getWidth(line));
            int x = 8;
            int y = client.getWindow().getScaledHeight() - 62;
            context.fill(x - 4, y - 4, x + width + 4, y + lines.length * 12 + 2, 0x990D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            for (int i = 0; i < lines.length; i++) {
                int color = i == 0 ? 0xFFC58AFF : 0xFFE8E4F0;
                context.drawTextWithShadow(client.textRenderer, lines[i], x, y + i * 12, color);
            }
        });
    }
}
