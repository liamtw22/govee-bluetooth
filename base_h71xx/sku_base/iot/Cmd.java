package com.govee.base_h71xx.sku_base.iot;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class Cmd {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Cmd f79074a = new Cmd();

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final String f79075b = "state";

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final String f79076c = "op";

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final String f79077d = "online";

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final String f79078e = "turn";

    @NotNull
    public static final String f = "status";

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public static final String f79079g = "ptReal";

    /* renamed from: h, reason: collision with root package name */
    @NotNull
    public static final String f79080h = "multiSync";

    private Cmd() {
    }

    @NotNull
    public final String a(@NotNull String cmd) {
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        return Intrinsics.areEqual("ptReal", cmd) ? "op" : "state";
    }
}