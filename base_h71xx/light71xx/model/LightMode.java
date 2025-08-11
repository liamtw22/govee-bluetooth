package com.govee.base_h71xx.light71xx.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class LightMode {

    /* renamed from: a, reason: collision with root package name */
    private final int f77574a;

    /* renamed from: b, reason: collision with root package name */
    private final int f77575b;

    /* renamed from: c, reason: collision with root package name */
    private final int f77576c;

    /* renamed from: d, reason: collision with root package name */
    private final int f77577d;

    /* renamed from: e, reason: collision with root package name */
    private final int f77578e;

    @NotNull
    private final LightSubMode f;

    public LightMode(int i2, int i3, int i5, int i6, int i7, @NotNull LightSubMode lightSubMode) {
        Intrinsics.checkNotNullParameter(lightSubMode, "lightSubMode");
        this.f77574a = i2;
        this.f77575b = i3;
        this.f77576c = i5;
        this.f77577d = i6;
        this.f77578e = i7;
        this.f = lightSubMode;
    }

    public static /* synthetic */ LightMode copy$default(LightMode lightMode, int i2, int i3, int i5, int i6, int i7, LightSubMode lightSubMode, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i2 = lightMode.f77574a;
        }
        if ((i8 & 2) != 0) {
            i3 = lightMode.f77575b;
        }
        if ((i8 & 4) != 0) {
            i5 = lightMode.f77576c;
        }
        if ((i8 & 8) != 0) {
            i6 = lightMode.f77577d;
        }
        if ((i8 & 16) != 0) {
            i7 = lightMode.f77578e;
        }
        if ((i8 & 32) != 0) {
            lightSubMode = lightMode.f;
        }
        int i9 = i7;
        LightSubMode lightSubMode2 = lightSubMode;
        return lightMode.g(i2, i3, i5, i6, i9, lightSubMode2);
    }

    public final int a() {
        return this.f77574a;
    }

    public final int b() {
        return this.f77575b;
    }

    public final int c() {
        return this.f77576c;
    }

    public final int d() {
        return this.f77577d;
    }

    public final int e() {
        return this.f77578e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LightMode)) {
            return false;
        }
        LightMode lightMode = (LightMode) obj;
        return this.f77574a == lightMode.f77574a && this.f77575b == lightMode.f77575b && this.f77576c == lightMode.f77576c && this.f77577d == lightMode.f77577d && this.f77578e == lightMode.f77578e && this.f == lightMode.f;
    }

    @NotNull
    public final LightSubMode f() {
        return this.f;
    }

    @NotNull
    public final LightMode g(int i2, int i3, int i5, int i6, int i7, @NotNull LightSubMode lightSubMode) {
        Intrinsics.checkNotNullParameter(lightSubMode, "lightSubMode");
        return new LightMode(i2, i3, i5, i6, i7, lightSubMode);
    }

    public final int h() {
        return this.f77578e;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f77574a) * 31) + Integer.hashCode(this.f77575b)) * 31) + Integer.hashCode(this.f77576c)) * 31) + Integer.hashCode(this.f77577d)) * 31) + Integer.hashCode(this.f77578e)) * 31) + this.f.hashCode();
    }

    @NotNull
    public final LightSubMode i() {
        return this.f;
    }

    public final int j() {
        return this.f77574a;
    }

    public final int k() {
        return this.f77576c;
    }

    public final int l() {
        return this.f77575b;
    }

    public final int m() {
        return this.f77577d;
    }

    @NotNull
    public String toString() {
        return "LightMode(selectIconId=" + this.f77574a + ", unSelectIconId=" + this.f77575b + ", selectIconIdMin=" + this.f77576c + ", unSelectIconIdMin=" + this.f77577d + ", labelResId=" + this.f77578e + ", lightSubMode=" + this.f + ")";
    }
}