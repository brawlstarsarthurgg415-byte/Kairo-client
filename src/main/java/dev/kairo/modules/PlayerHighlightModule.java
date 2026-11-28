package dev.kairo.modules;

import dev.kairo.core.Category;
import dev.kairo.core.KModule;
import dev.kairo.core.ModuleManager;
import dev.kairo.core.Setting;
import dev.kairo.ui.Gfx;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;

/**
 * Destaque de jogadores VISIVEIS. Pinta o modelo do jogador com a cor escolhida (fixa ou arco-iris).
 * E so uma cor aplicada ao modelo que o jogo ja desenha: partes atras de blocos continuam escondidas
 * pelo proprio mundo. Nao e wallhack/ESP: nada aparece atraves de parede.
 */
public final class PlayerHighlightModule extends KModule {
    private final Setting mode = add(Setting.choice("mode", "Modo", 0, "Cor fixa", "Arco-íris"));
    private final Setting color = add(Setting.color("color", "Cor", 0xFF5555));
    private final Setting strength = add(Setting.integer("strength", "Intensidade (%)", 80, 10, 100, 5));
    private final Setting speed = add(Setting.integer("speed", "Velocidade do arco-íris", 4, 1, 10, 1));
    private final Setting skipTeam = add(Setting.bool("skipteam", "Ignorar jogadores do meu time", true));

    public PlayerHighlightModule() {
        super("highlight", "Destaque de jogadores",
            "Pinta jogadores visíveis de vermelho, de uma cor ou arco-íris. Só o que está à vista: nada através de paredes.",
            Category.PVP, false);
    }

    /** Usado pelo mixin do renderizador. Retorna a cor (ARGB) do modelo ou a original. */
    public static int tint(LivingEntity e, int original) {
        PlayerHighlightModule m = ModuleManager.get(PlayerHighlightModule.class);
        if (!m.isEnabled() || !(e instanceof PlayerEntity p)) return original;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (p == mc.player || p.isInvisible()) return original;
        if (m.skipTeam.bool() && mc.player != null && p.isTeammate(mc.player)) return original;
        int rgb;
        if (m.mode.get() == 1) {
            float hue = ((System.currentTimeMillis() * m.speed.get()) / 4000f + p.getId() * 0.083f) % 1f;
            rgb = Gfx.hsv(hue, 1f, 1f);
        } else {
            rgb = m.color.get();
        }
        return Gfx.mix(original, 0xFF000000 | rgb, m.strength.get() / 100f);
    }
}
