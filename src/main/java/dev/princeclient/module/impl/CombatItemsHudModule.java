package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

import java.util.ArrayList;
import java.util.List;

public final class CombatItemsHudModule extends Module {
    public CombatItemsHudModule() {
        super("Combat Items HUD", "Mostra a quantidade de itens uteis para PvP no inventario.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;

            List<String> lines = new ArrayList<>();
            lines.add("COMBAT ITEMS");
            lines.add("Pearls: " + count(client, Items.ENDER_PEARL));
            lines.add("Golden Apples: " + (count(client, Items.GOLDEN_APPLE)
                    + count(client, Items.ENCHANTED_GOLDEN_APPLE)));
            lines.add("Arrows: " + count(client, Items.ARROW));
            lines.add("XP Bottles: " + count(client, Items.EXPERIENCE_BOTTLE));

            int width = 0;
            for (String line : lines) width = Math.max(width, client.textRenderer.getWidth(line));
            int x = client.getWindow().getScaledWidth() - width - 12;
            int y = client.getWindow().getScaledHeight() - lines.size() * 12 - 12;
            context.fill(x - 4, y - 4, x + width + 4, y + lines.size() * 12 + 2, 0x990D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            for (int i = 0; i < lines.size(); i++) {
                int color = i == 0 ? 0xFFC58AFF : 0xFFE8E4F0;
                context.drawTextWithShadow(client.textRenderer, lines.get(i), x, y + i * 12, color);
            }
        });
    }

    private int count(MinecraftClient client, Item item) {
        int total = 0;
        for (int slot = 0; slot < 36; slot++) {
            var stack = client.player.getInventory().getStack(slot);
            if (stack.isOf(item)) total += stack.getCount();
        }
        var offhand = client.player.getOffHandStack();
        if (offhand.isOf(item)) total += offhand.getCount();
        return total;
    }
}
