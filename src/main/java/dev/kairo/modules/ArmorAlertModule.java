package dev.kairo.modules;

import dev.kairo.core.Category;
import dev.kairo.core.Setting;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;

/** Avisa na tela quando uma peca de armadura esta perto de quebrar. */
public final class ArmorAlertModule extends HudModule {
    private static final EquipmentSlot[] SLOTS = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
    private static final String[] NAMES = {"Capacete", "Peitoral", "Calça", "Bota"};
    private static final List<String> DEMO = List.of("ARMADURA FRACA: Peitoral 12%");

    private final Setting limit = add(Setting.integer("limit", "Avisar abaixo de (%)", 15, 5, 50, 5));

    public ArmorAlertModule() {
        super("armoralert", "Alerta de armadura", "Avisa quando a armadura está quase quebrando.",
            Category.PVP, false, 500, 120);
        color.withDefault(0xFF5555);
    }

    @Override
    protected List<String> compute(MinecraftClient mc) {
        if (mc.player == null) return List.of();
        List<String> out = new ArrayList<>();
        for (int i = 0; i < SLOTS.length; i++) {
            ItemStack st = mc.player.getEquippedStack(SLOTS[i]);
            if (st.isEmpty() || !st.isDamageable()) continue;
            int pct = (st.getMaxDamage() - st.getDamage()) * 100 / st.getMaxDamage();
            if (pct <= limit.get()) out.add("ARMADURA FRACA: " + NAMES[i] + " " + pct + "%");
        }
        return out;
    }

    @Override
    protected List<String> demo() { return DEMO; }
}
