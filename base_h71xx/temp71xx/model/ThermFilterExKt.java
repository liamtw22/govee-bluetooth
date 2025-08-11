package com.govee.base_h71xx.temp71xx.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class ThermFilterExKt {
    @NotNull
    public static final String filterTemHumCaliKey(@NotNull String sku, @NotNull String device, boolean z2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        if (z2) {
            return "TemCali-" + sku + "-" + device;
        }
        return "HumCali-" + sku + "-" + device;
    }

    public static /* synthetic */ String filterTemHumCaliKey$default(String str, String str2, boolean z2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        return filterTemHumCaliKey(str, str2, z2);
    }

    @NotNull
    public static final String filterTemHumValueKey(@NotNull String sku, @NotNull String device) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        return "TemHumValue-" + sku + "-" + device;
    }
}