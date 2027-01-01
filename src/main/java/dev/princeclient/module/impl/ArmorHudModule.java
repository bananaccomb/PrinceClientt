package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public final class ArmorHudModule extends Module {
    public ArmorHudModule() {
        super("Armor HUD", "Mostra a durabilidade das pecas de armadura.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;
            render(context, client);
        });
    }

    private void render(DrawContext context, MinecraftClient client) {
        List<String> lines = new ArrayList<>();
        for (ItemStack stack : client.player.getArmorItems()) {
            if (stack.isEmpty()) continue;
            int remaining = stack.getMaxDamage() - stack.getDamage();
            int percent = Math.round(remaining * 100.0f / stack.getMaxDamage());
            lines.add(stack.getName().getString() + ": " + percent + "%");
        }
        if (lines.isEmpty()) lines.add("Armor: empty");

        int width = 0;
        for (String line : lines) width = Math.max(width, client.textRenderer.getWidth(line));
        int x = client.getWindow().getScaledWidth() - width - 12;
        int y = 8;
        context.fill(x - 4, y - 4, x + width + 4, y + lines.size() * 12 + 2, 0x990D0B14);
        context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
        for (int i = 0; i < lines.size(); i++) {
            context.drawTextWithShadow(client.textRenderer, lines.get(i), x, y + i * 12, 0xFFE8E4F0);
        }
    }
}
