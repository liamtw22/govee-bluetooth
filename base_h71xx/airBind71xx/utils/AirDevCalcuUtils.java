package com.govee.base_h71xx.airBind71xx.utils;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public final class AirDevCalcuUtils {

    /* renamed from: b, reason: collision with root package name */
    public static final int f76013b = 16777215;

    /* renamed from: e, reason: collision with root package name */
    private static boolean f76016e;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final AirDevCalcuUtils f76012a = new AirDevCalcuUtils();

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private static String f76014c = "";

    /* renamed from: d, reason: collision with root package name */
    private static int f76015d = 16777215;

    private AirDevCalcuUtils() {
    }

    @JvmStatic
    @NotNull
    public static final AirDevCalcuUtils parseValue(int i2) {
        if (i2 == 65535) {
            f76015d = i2;
        } else {
            f76016e = true;
        }
        return f76012a;
    }

    @NotNull
    public final String a() {
        return f76014c;
    }

    public final int b() {
        return f76015d;
    }

    public final void c(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f76014c = str;
    }

    public final void d(int i2) {
        f76015d = i2;
    }
}