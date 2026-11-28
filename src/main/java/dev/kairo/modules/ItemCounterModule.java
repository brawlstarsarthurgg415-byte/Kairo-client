package dev.kairo.modules;

import dev.kairo.core.Category;
import dev.kairo.core.Setting;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

/** Quantidade dos itens que mais importam no PvP: maças, pérolas, poções, totens e blocos. */
public final class ItemCounterModule extends HudModule {
    private static final List<String> DEMO = List.of("Maçãs: 12", "Pérolas: 8", "Poções: 14", "Blocos: 256");

    private final Setting apples = add(Setting.bool("apples", "Maçãs douradas", true));
    private final Setting pearls = add(Setting.bool("pearls", "Pérolas do End", true));
    private final Setting potions = add(Setting.bool("potions", "Poções de arremesso", true));
    private final Setting totems = add(Setting.bool("totems", "Totens", false));
    private final Setting blocks = add(Setting.bool("blocks", "Blocos", true));

    public ItemCounterModule() {
        super("itemcount", "Contador de itens PvP", "Conta maçãs, pérolas, poções, totens e blocos no inventário.",
            Category.PVP, false, 10, 380);
    }

    @Override
    protected List<String> compute(MinecraftClient mc) {
        if (mc.player == null) return List.of();
        int ap = 0, pe = 0, po = 0, to = 0, bl = 0;
        PlayerInventory inv = mc.player.getInventory();
        for (int i = 0; i < inv.size(); i++) {
            ItemStack st = inv.getStack(i);
            if (st.isEmpty()) continue;
            Item it = st.getItem();
            int n = st.getCount();
            if (it == Items.GOLDEN_APPLE || it == Items.ENCHANTED_GOLDEN_APPLE) ap += n;
            else if (it == Items.ENDER_PEARL) pe += n;
            else if (it == Items.SPLASH_POTION) po += n;
            else if (it == Items.TOTEM_OF_UNDYING) to += n;
            else if (it instanceof BlockItem) bl += n;
        }
        List<String> out = new ArrayList<>(5);
        if (apples.bool()) out.add("Maçãs: " + ap);
        if (pearls.bool()) out.add("Pérolas: " + pe);
        if (potions.bool()) out.add("Poções: " + po);
        if (totems.bool()) out.add("Totens: " + to);
        if (blocks.bool()) out.add("Blocos: " + bl);
        return out;
    }

    @Override
    protected List<String> demo() { return DEMO; }
}
