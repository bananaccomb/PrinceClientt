package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public final class DurabilityAlertModule extends Module {
    public DurabilityAlertModule() {
        super("Durability Alert", "Avisa quando equipamento equipado chega a 25% de durabilidade ou menos.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;
            render(context, client);
        });
    }

    private void render(DrawContext context, MinecraftClient client) {
        List<String> warnings = new ArrayList<>();
        addIfLow(warnings, client.player.getMainHandStack());
        addIfLow(warnings, client.player.getOffHandStack());
        for (ItemStack stack : client.player.getArmorItems()) {
            addIfLow(warnings, stack);
        }
        if (warnings.isEmpty()) return;

        String title = "LOW DURABILITY";
        int width = client.textRenderer.getWidth(title);
        for (String warning : warnings) width = Math.max(width, client.textRenderer.getWidth(warning));
        int x = (client.getWindow().getScaledWidth() - width) / 2;
        int y = 8;
        int height = 14 + warnings.size() * 12;
        context.fill(x - 8, y - 5, x + width + 8, y + height, 0xDD160B12);
        context.fill(x - 8, y - 5, x + width + 8, y - 3, 0xFFFF5555);
        context.drawTextWithShadow(client.textRenderer, title, x, y, 0xFFFF7777);
        for (int i = 0; i < warnings.size(); i++) {
            context.drawTextWithShadow(client.textRenderer, warnings.get(i), x, y + 14 + i * 12, 0xFFFFDADA);
        }
    }

    private void addIfLow(List<String> warnings, ItemStack stack) {
        if (stack.isEmpty() || !stack.isDamageable()) return;
        int remaining = stack.getMaxDamage() - stack.getDamage();
        int percent = Math.round(remaining * 100.0f / stack.getMaxDamage());
        if (percent <= 25) {
            warnings.add(stack.getName().getString() + ": " + percent + "%");
        }
    }
}
