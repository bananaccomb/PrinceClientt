package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.EntityHitResult;

public final class TargetArmorHudModule extends Module {
    public TargetArmorHudModule() {
        super("Target Armor HUD", "Mostra a durabilidade da armadura do jogador mirado.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || !(client.crosshairTarget instanceof EntityHitResult hit)
                    || !(hit.getEntity() instanceof PlayerEntity target) || target == client.player) return;
            String[] slots = {"FEET", "LEGS", "CHEST", "HEAD"};
            int x = (client.getWindow().getScaledWidth() - 150) / 2;
            int y = client.getWindow().getScaledHeight() / 2 + 96;
            context.fill(x - 6, y - 4, x + 156, y + 58, 0xCC0D0B14);
            context.fill(x - 6, y - 4, x + 156, y - 2, 0xFF9B55FF);
            for (int i = 0; i < 4; i++) {
                ItemStack stack = target.getInventory().armor.get(i);
                String value = stack.isEmpty() ? slots[i] + ": EMPTY"
                        : slots[i] + ": " + (stack.getMaxDamage() > 0
                        ? Math.max(0, stack.getMaxDamage() - stack.getDamage()) + " DUR"
                        : stack.getName().getString());
                context.drawTextWithShadow(client.textRenderer, value, x, y + i * 12 + 2,
                        stack.isEmpty() ? 0xFF888888 : 0xFFE8E4F0);
            }
        });
    }
}
