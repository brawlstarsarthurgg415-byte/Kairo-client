package dev.kairo.modules;

import dev.kairo.core.Category;
import dev.kairo.core.Setting;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

/** Grafico dos ultimos segundos de FPS: ajuda a ver travadas (stutter) no celular. */
public final class FpsGraphModule extends HudModule {
    private static final int N = 60;
    private static final int[] DEMO = new int[N];
    static {
        for (int i = 0; i < N; i++) DEMO[i] = 90 + (int) (40 * Math.sin(i / 5.0)) - (i % 17 == 0 ? 45 : 0);
    }

    private final int[] samples = new int[N];
    private int pos;
    private final Setting height = add(Setting.integer("height", "Altura do gráfico", 30, 20, 60, 5));

    public FpsGraphModule() {
        super("fpsgraph", "Gráfico de FPS", "Gráfico dos últimos 3 segundos de FPS para achar travadas.",
            Category.PERFORMANCE, false, 10, 450);
    }

    @Override
    public void onTick(MinecraftClient mc) {
        samples[pos] = mc.getCurrentFps();
        pos = (pos + 1) % N;
    }

    @Override
    protected List<String> compute(MinecraftClient mc) { return List.of(); }

    @Override
    protected List<String> demo() { return List.of(); }

    @Override
    public int width(MinecraftClient mc, Mode mode) { return N * 2 + 8; }

    @Override
    public int height(MinecraftClient mc, Mode mode) { return height.get() + 14; }

    @Override
    public void draw(DrawContext ctx, MinecraftClient mc, Mode mode) {
        int w = width(mc, mode), h = height(mc, mode), gh = height.get();
        drawPanel(ctx, 0, 0, w, h);
        int max = 60;
        int[] data = mode == Mode.DEMO ? DEMO : samples;
        int start = mode == Mode.DEMO ? 0 : pos;
        for (int i = 0; i < N; i++) max = Math.max(max, data[(start + i) % N]);
        for (int i = 0; i < N; i++) {
            int v = data[(start + i) % N];
            int bh = Math.max(1, v * gh / max);
            int col = v >= 60 ? 0xFF55FF55 : v >= 30 ? 0xFFFFFF55 : 0xFFFF5555;
            int x = 4 + i * 2;
            ctx.fill(x, 12 + gh - bh, x + 2, 12 + gh, col);
        }
        int cur = mode == Mode.DEMO ? DEMO[N - 1] : mc.getCurrentFps();
        drawLabel(ctx, mc.textRenderer, "FPS " + cur, 4, 2, 0xFF000000 | color.get());
    }
}
