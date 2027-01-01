package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;

public final class CustomCrosshairModule extends Module {
    public CustomCrosshairModule() {
        super("Custom Crosshair", "Substitui visualmente a mira por uma cruz roxa minimalista.", ModuleCategory.VISUALS);

        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;

            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.options.hudHidden) return;

            int centerX = client.getWindow().getScaledWidth() / 2;
            int centerY = client.getWindow().getScaledHeight() / 2;
            int arm = 4;
            int gap = 3;
            int thickness = 1;

            // O fundo escuro cobre a mira vanilla sem escurecer uma area grande.
            context.fill(centerX - 2, centerY - 2, centerX + 3, centerY + 3, 0xD9000000);

            // Contorno escuro para manter contraste em qualquer cenario.
            context.fill(centerX - gap - arm - 1, centerY - 1,
                    centerX - gap, centerY + 2, 0xFF090711);
            context.fill(centerX + gap, centerY - 1,
                    centerX + gap + arm + 1, centerY + 2, 0xFF090711);
            context.fill(centerX - 1, centerY - gap - arm - 1,
                    centerX + 2, centerY - gap, 0xFF090711);
            context.fill(centerX - 1, centerY + gap,
                    centerX + 2, centerY + gap + arm + 1, 0xFF090711);

            // Quatro bracos roxos com um pequeno espaco no centro.
            context.fill(centerX - gap - arm, centerY, centerX - gap, centerY + thickness, 0xFFC58AFF);
            context.fill(centerX + gap, centerY, centerX + gap + arm, centerY + thickness, 0xFFC58AFF);
            context.fill(centerX, centerY - gap - arm, centerX + thickness, centerY - gap, 0xFFC58AFF);
            context.fill(centerX, centerY + gap, centerX + thickness, centerY + gap + arm, 0xFFC58AFF);
        });
    }
}
