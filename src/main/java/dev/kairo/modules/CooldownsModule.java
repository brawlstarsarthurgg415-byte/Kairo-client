package dev.kairo.modules;

import dev.kairo.core.Category;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

/** Recargas de itens (pérola, escudo, fruta do coro, maçã dourada) em porcentagem restante. */
public final class CooldownsModule extends HudModule {
    private static final Item[] ITEMS = {Items.ENDER_PEARL, Items.SHIELD, Items.CHORUS_FRUIT, Items.GOLDEN_APPLE};
    private static final String[] NAMES = {"Pérola", "Escudo", "Fruta do coro", "Maçã dourada"};
    private static final List<String> DEMO = List.of("Pérola: 65%", "Escudo: 30%");

    public CooldownsModule() {
        super("cooldowns", "Recargas", "Mostra o tempo de recarga de pérola, escudo e outros itens.",
            Category.PVP, false, 500, 330);
    }

    @Override
    protected List<String> compute(MinecraftClient mc) {
        if (mc.player == null) return List.of();
        List<String> out = new ArrayList<>(4);
        for (int i = 0; i < ITEMS.length; i++) {
            float p = mc.player.getItemCooldownManager().getCooldownProgress(ITEMS[i], 0f);
            if (p > 0f) out.add(NAMES[i] + ": " + Math.round(p * 100) + "%");
        }
        return out;
    }

    @Override
    protected List<String> demo() { return DEMO; }
}
