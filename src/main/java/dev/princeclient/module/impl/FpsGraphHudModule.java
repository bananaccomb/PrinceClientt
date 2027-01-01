package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;

public final class FpsGraphHudModule extends Module {
    private final int[] samples = new int[60];
    private int sampleIndex;
    private int tickCounter;

    public FpsGraphHudModule() {
        super("FPS Graph", "Exibe um grafico compacto do historico recente de FPS.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounterDelta) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.options.hudHidden) return;

            if (++this.tickCounter >= 3) {
                samples[sampleIndex] = Math.max(0, client.getCurrentFps());
                sampleIndex = (sampleIndex + 1) % samples.length;
                this.tickCounter = 0;
            }

            int width = 126, height = 42;
            int x = client.getWindow().getScaledWidth() - width - 10;
            int y = client.getWindow().getScaledHeight() - height - 58;
            context.fill(x, y, x + width, y + height, 0xAA0D0B14);
            context.fill(x, y, x + width, y + 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, "FPS HISTORY", x + 5, y + 5, 0xFFC58AFF);

            int graphTop = y + 17, graphBottom = y + height - 5;
            int graphHeight = graphBottom - graphTop;
            for (int i = 0; i < samples.length; i++) {
                int value = samples[(sampleIndex + i) % samples.length];
                int barHeight = Math.min(graphHeight, value * graphHeight / 240);
                int barX = x + 4 + i * 2;
                context.fill(barX, graphBottom - barHeight, barX + 1, graphBottom, 0xFFB77AFF);
            }
        });
    }
}
