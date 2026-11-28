package dev.kairo.modules;

import dev.kairo.core.Category;
import dev.kairo.core.KModule;
import dev.kairo.core.Setting;
import dev.kairo.ui.Gfx;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

/** Borda vermelha pulsante quando a vida esta baixa. Efeito so visual, nas bordas da tela. */
public final class LowHealthModule extends KModule {
    private final Setting threshold = add(Setting.integer("threshold", "Vida baixa abaixo de (corações)", 4, 1, 10, 1));
    private final Setting intensity = add(Setting.integer("intensity", "Intensidade (%)", 60, 10, 100, 10));
    private final Setting pulse = add(Setting.bool("pulse", "Pulsar", true));
    private final Setting color = add(Setting.color("color", "Cor", 0xFF5555));

    public LowHealthModule() {
        super("lowhealth", "Alerta de vida baixa", "Bordas da tela pulsam em vermelho quando sua vida está baixa.",
            Category.VISUAL, false);
    }

    @Override
    public void onRender(DrawContext ctx, MinecraftClient mc) {
        if (mc.player == null || mc.player.getHealth() > threshold.get() * 2f || !mc.player.isAlive()) return;
        float k = intensity.get() / 100f;
        if (pulse.bool()) k *= 0.55f + 0.45f * (float) Math.sin(System.currentTimeMillis() / 220.0);
        int a = Math.round(150 * Math.max(0f, k));
        int edge = (a << 24) | color.get();
        int w = ctx.getScaledWindowWidth(), h = ctx.getScaledWindowHeight();
        int t = Math.max(12, h / 7);
        ctx.fillGradient(0, 0, w, t, edge, 0x00000000);
        ctx.fillGradient(0, h - t, w, h, 0x00000000, edge);
        for (int i = 0; i < t; i += 2) {
            int ea = Math.round(a * (1f - i / (float) t));
            int c = (ea << 24) | color.get();
            ctx.fill(i, 0, i + 2, h, c);
            ctx.fill(w - i - 2, 0, w - i, h, c);
        }
    }
}
