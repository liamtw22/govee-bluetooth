package com.govee.base_h71xx.utils;

import com.govee.base2kt.utils.NumberUtils;
import java.math.RoundingMode;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class UnityUtils {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final UnityUtils f79280a = new UnityUtils();

    /* renamed from: b, reason: collision with root package name */
    private static final double f79281b = 10.7639104167d;

    private UnityUtils() {
    }

    public final float a(int i2) {
        return NumberUtils.f35529a.f(Integer.valueOf(i2), Double.valueOf(f79281b), 0, RoundingMode.HALF_UP);
    }

    public final double b(int i2) {
        return i2 * f79281b;
    }
}