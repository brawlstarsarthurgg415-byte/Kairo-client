package dev.kairo.modules;

import dev.kairo.core.Category;
import dev.kairo.core.Setting;
import dev.kairo.util.InputTracker;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;

/** Combo, acertos, melhor combo, pico de CPS e tempo de sessao. Tudo vem das suas proprias acoes. */
public final class StatsModule extends HudModule {
    private static int hits, combo, bestCombo, peakCps, lastHurt;
    private static final long START = System.currentTimeMillis();
    private static final List<String> DEMO = List.of("Acertos: 42", "Combo: 5 (melhor 9)", "CPS pico: 11", "Sessão: 12:34");

    private final Setting showHits = add(Setting.bool("hits", "Mostrar acertos", true));
    private final Setting showCombo = add(Setting.bool("combo", "Mostrar combo", true));
    private final Setting showPeak = add(Setting.bool("peak", "Mostrar pico de CPS", true));
    private final Setting showTime = add(Setting.bool("time", "Mostrar tempo de sessão", true));

    public StatsModule() {
        super("stats", "Combo e estatísticas", "Acertos, combo atual/melhor, pico de CPS e tempo de sessão.",
            Category.PVP, false, 1000, 400);
    }

    /** Chamado quando voce ataca uma entidade (callback do Fabric API). */
    public static void registerHit() {
        hits++;
        combo++;
        bestCombo = Math.max(bestCombo, combo);
    }

    /** Todo tick, mesmo com o modulo desligado, para o combo nao perder a conta. */
    public static void globalTick(MinecraftClient mc) {
        if (mc.player == null) return;
        int hurt = mc.player.hurtTime;
        if (hurt > 0 && lastHurt == 0) combo = 0; // voce levou dano: o combo acaba
        lastHurt = hurt;
        peakCps = Math.max(peakCps, InputTracker.LEFT.cps(System.currentTimeMillis()));
    }

    @Override
    protected List<String> compute(MinecraftClient mc) {
        List<String> out = new ArrayList<>(4);
        if (showHits.bool()) out.add("Acertos: " + hits);
        if (showCombo.bool()) out.add("Combo: " + combo + " (melhor " + bestCombo + ")");
        if (showPeak.bool()) out.add("CPS pico: " + peakCps);
        if (showTime.bool()) {
            long s = (System.currentTimeMillis() - START) / 1000L;
            out.add(String.format("Sessão: %d:%02d", s / 60, s % 60));
        }
        return out;
    }

    @Override
    protected List<String> demo() { return DEMO; }
}
