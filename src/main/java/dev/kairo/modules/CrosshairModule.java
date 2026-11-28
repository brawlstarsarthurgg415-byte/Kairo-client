package dev.kairo.modules;

import dev.kairo.core.Category;
import dev.kairo.core.KModule;
import dev.kairo.core.Setting;
import dev.kairo.ui.Gfx;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;

/**
 * Mira personalizada. Quando ativa, InGameHudMixin cancela a mira vanilla (nunca ha duas miras).
 * Desenhada em PIXELS REAIS da tela (nao em pixels do GUI), com bordas suaves: circulos redondos e
 * linhas nitidas em qualquer escala de interface. drawAt() serve o jogo e a previa.
 */
public final class CrosshairModule extends KModule {
    private final Setting style = add(Setting.choice("style", "Estilo", 2,
        "Cruz", "Ponto", "Círculo", "Cruz + ponto", "Cruz em T", "Quadrado", "Círculo + ponto"));
    private final Setting length = add(Setting.integer("length", "Tamanho", 5, 1, 30, 1));
    private final Setting thickness = add(Setting.integer("thickness", "Espessura", 2, 1, 8, 1));
    private final Setting gap = add(Setting.integer("gap", "Espaçamento", 1, 0, 20, 1));
    private final Setting color = add(Setting.color("color", "Cor", 0x55FF55));
    private final Setting alpha = add(Setting.integer("alpha", "Opacidade (%)", 100, 10, 100, 10));
    private final Setting outline = add(Setting.bool("outline", "Contorno preto", true));
    private final Setting rounded = add(Setting.bool("rounded", "Pontas arredondadas", true));

    public CrosshairModule() {
        super("crosshair", "Mira personalizada", "Substitui a mira do jogo. Círculo suave, cruz, ponto, T e quadrado.",
            Category.VISUAL, false);
    }

    public void draw(DrawContext ctx) {
        drawAt(ctx, ctx.getScaledWindowWidth() / 2, ctx.getScaledWindowHeight() / 2);
    }

    /** (gx, gy) = centro em coordenadas do GUI. */
    public void drawAt(DrawContext ctx, int gx, int gy) {
        float s = (float) MinecraftClient.getInstance().getWindow().getScaleFactor();
        MatrixStack m = ctx.getMatrices();
        m.push();
        m.scale(1f / s, 1f / s, 1f);
        float cx = gx * s, cy = gy * s;
        float t = Math.max(1f, thickness.get() * s * 0.5f);
        float len = length.get() * s;
        float g = gap.get() * s;
        int a = alpha.get() * 255 / 100;
        float ow = outline.bool() ? Math.max(1f, s * 0.5f) : 0f;
        if (ow > 0f) shapes(ctx, cx, cy, t, len, g, ow, a << 24);
        shapes(ctx, cx, cy, t, len, g, 0f, (a << 24) | color.get());
        m.pop();
    }

    private void shapes(DrawContext c, float cx, float cy, float t, float len, float g, float e, int col) {
        int st = style.get();
        float h = t / 2f;
        if (st == 0 || st == 3 || st == 4) {
            bar(c, cx - g - len, cy - h, cx - g, cy + h, e, col);
            bar(c, cx + g, cy - h, cx + g + len, cy + h, e, col);
            bar(c, cx - h, cy + g, cx + h, cy + g + len, e, col);
            if (st != 4) bar(c, cx - h, cy - g - len, cx + h, cy - g, e, col);
        }
        if (st == 1 || st == 3 || st == 6) {
            Gfx.ring(c, cx, cy, t * 0.85f + e, 0f, col);
        }
        if (st == 2 || st == 6) {
            float r = len + g;
            Gfx.ring(c, cx, cy, r + h + e, Math.max(0f, r - h - e), col);
        }
        if (st == 5) {
            float half = len + g;
            bar(c, cx - half, cy - half, cx + half, cy - half + t, e, col);
            bar(c, cx - half, cy + half - t, cx + half, cy + half, e, col);
            bar(c, cx - half, cy - half + t, cx - half + t, cy + half - t, e, col);
            bar(c, cx + half - t, cy - half + t, cx + half, cy + half - t, e, col);
        }
    }

    private void bar(DrawContext c, float x1, float y1, float x2, float y2, float e, int col) {
        int ix1 = Math.round(x1 - e), iy1 = Math.round(y1 - e), ix2 = Math.round(x2 + e), iy2 = Math.round(y2 + e);
        int w = ix2 - ix1, h = iy2 - iy1;
        if (w <= 0 || h <= 0) return;
        Gfx.roundRect(c, ix1, iy1, w, h, rounded.bool() ? Math.min(w, h) / 2 : 0, col);
    }
}
