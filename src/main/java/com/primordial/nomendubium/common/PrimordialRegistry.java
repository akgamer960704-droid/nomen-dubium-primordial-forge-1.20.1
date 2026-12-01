package com.primordial.nomendubium.common;

import dev.xylonity.nomendubium.common.entity.variant.ChimeraPartCategory;
import dev.xylonity.nomendubium.common.item.fossil.util.FossilCategory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.Nullable;

public final class PrimordialRegistry {

    private static final Map<String, PrimordialPartDef> PARTS = new LinkedHashMap<>();
    private static final Map<ChimeraPartCategory, List<PrimordialPartDef>> PARTS_BY_CATEGORY = new EnumMap<>(ChimeraPartCategory.class);

    private static final Map<String, PrimordialCosmeticDef> COSMETICS = new LinkedHashMap<>();
    private static final List<PrimordialCosmeticDef> ALL_COSMETICS = new ArrayList<>();

    private static final List<Supplier<Item>> CORE_TAB_ITEMS = new ArrayList<>();
    private static final List<Supplier<Item>> COSMETIC_TAB_ITEMS = new ArrayList<>();

    static {
        for (ChimeraPartCategory c : ChimeraPartCategory.values()) {
            PARTS_BY_CATEGORY.put(c, new ArrayList<>());
        }
    }

    private PrimordialRegistry() {}

    public static PrimordialPartDef registerPart(PrimordialPartDef def) {
        PARTS.put(def.id(), def);
        PARTS_BY_CATEGORY.get(def.category()).add(def);
        return def;
    }

    public static PrimordialCosmeticDef registerCosmetic(PrimordialCosmeticDef def) {
        COSMETICS.put(def.id(), def);
        ALL_COSMETICS.add(def);
        return def;
    }

    public static void addCoreTabItem(Supplier<Item> item) {
        CORE_TAB_ITEMS.add(item);
    }

    public static void addCosmeticTabItem(Supplier<Item> item) {
        COSMETIC_TAB_ITEMS.add(item);
    }

    @Nullable
    public static PrimordialPartDef getPart(@Nullable String id) {
        if (id == null || id.isEmpty()) {
            return null;
        }
        return PARTS.get(id);
    }

    @Nullable
    public static PrimordialCosmeticDef getCosmetic(@Nullable String id) {
        if (id == null || id.isEmpty()) {
            return null;
        }
        return COSMETICS.get(id);
    }

    public static List<PrimordialPartDef> getParts(ChimeraPartCategory category) {
        return Collections.unmodifiableList(PARTS_BY_CATEGORY.get(category));
    }

    public static List<PrimordialCosmeticDef> getAllCosmetics() {
        return Collections.unmodifiableList(ALL_COSMETICS);
    }

    public static List<Supplier<Item>> getCoreTabItems() {
        return Collections.unmodifiableList(CORE_TAB_ITEMS);
    }

    public static List<Supplier<Item>> getCosmeticTabItems() {
        return Collections.unmodifiableList(COSMETIC_TAB_ITEMS);
    }

    @Nullable
    public static Item rollPaleontologyReward(FossilCategory category, RandomSource random) {
        final ChimeraPartCategory partCat = switch (category) {
            case BODY -> ChimeraPartCategory.BODY;
            case HEAD -> ChimeraPartCategory.HEAD;
            case TAIL -> ChimeraPartCategory.TAIL;
            default -> null;
        };

        if (partCat != null) {
            final List<PrimordialPartDef> list = PARTS_BY_CATEGORY.get(partCat);
            if (!list.isEmpty()) {
                // Equal per-variant odds alongside the 5 base Nomen Dubium parts
                final int total = 5 + list.size();
                if (random.nextInt(total) < list.size()) {
                    return list.get(random.nextInt(list.size())).item();
                }
            }
            return null;
        }

        // Cosmetic fossils can also appear as bonus finds in the BACK or MISC categories
        if (category == FossilCategory.BACK && !ALL_COSMETICS.isEmpty()) {
            if (random.nextInt(5 + ALL_COSMETICS.size()) < ALL_COSMETICS.size()) {
                return ALL_COSMETICS.get(random.nextInt(ALL_COSMETICS.size())).item();
            }
        }
        return null;
    }
}
