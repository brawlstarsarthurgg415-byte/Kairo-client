package dev.kairo.modules;

import dev.kairo.core.Category;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;

/** Alvo: nome, vida, armadura e distancia da entidade que voce esta mirando (dentro do alcance normal do jogo). */
public final class TargetHudModule extends HudModule {
    private static final List<String> DEMO = List.of("Steve", "Vida: 14.5 / 20", "Armadura: 15", "Distância: 2.4 m");
    private static final int HOLD_TICKS = 40;

    private float fraction;
    private int holdLeft;
    private List<String> last = List.of();

    public TargetHudModule() {
        super("target", "Alvo (vida e armadura)", "Mostra vida, armadura e distância de quem você está mirando.",
            Category.PVP, false, 500, 250);
    }

    @Override
    protected List<String> compute(MinecraftClient mc) {
        if (mc.player == null) return List.of();
        Entity t = mc.targetedEntity;
        if (t instanceof LivingEntity le && le.isAlive()) {
            fraction = Math.max(0f, Math.min(1f, le.getHealth() / Math.max(1f, le.getMaxHealth())));
            last = List.of(le.getName().getString(),
                String.format("Vida: %.1f / %.0f", le.getHealth(), le.getMaxHealth()),
                "Armadura: " + le.getArmor(),
                String.format("Distância: %.1f m", mc.player.distanceTo(le)));
            holdLeft = HOLD_TICKS;
        } else if (holdLeft > 0) {
            holdLeft--;
        } else {
            return List.of();
        }
        return last;
    }

    @Override
    protected List<String> demo() { return DEMO; }

    @Override
    public int height(MinecraftClient mc, Mode mode) {
        int h = super.height(mc, mode);
        return h == 0 ? 0 : h + 7;
    }

    @Override
    public void draw(DrawContext ctx, MinecraftClient mc, Mode mode) {
        super.draw(ctx, mc, mode);
        int w = width(mc, mode), h = height(mc, mode);
        if (w <= 0) return;
        float f = mode == Mode.DEMO ? 0.72f : fraction;
        int bx = 4, by = h - 7, bw = w - 8;
        ctx.fill(bx, by, bx + bw, by + 3, 0xFF2A2A2A);
        int col = f > 0.5f ? 0xFF55FF55 : f > 0.25f ? 0xFFFFFF55 : 0xFFFF5555;
        ctx.fill(bx, by, bx + Math.round(bw * f), by + 3, col);
    }
}
