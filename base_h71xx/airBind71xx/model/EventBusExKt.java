package com.govee.base_h71xx.airBind71xx.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public final class EventBusExKt {
    @NotNull
    public static final String airBindValueKey(@NotNull String sku, @NotNull String device) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        return "airBind-" + sku + "-" + device;
    }
}