package com.primordial.nomendubium.common;

import java.util.Locale;

public enum CosmeticSlot {
    HEAD,
    BODY,
    TAIL;

    public String serializedName() {
        return name().toLowerCase(Locale.ROOT);
    }
}
