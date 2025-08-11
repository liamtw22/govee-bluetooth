package com.govee.base_h71xx.temp71xx.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class TemHumValueEvent {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f79165a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f79166b;

    /* renamed from: c, reason: collision with root package name */
    private final float f79167c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f79168d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f79169e;

    public TemHumValueEvent(@NotNull String temCValue, @NotNull String temFValue, float f, boolean z2, boolean z5) {
        Intrinsics.checkNotNullParameter(temCValue, "temCValue");
        Intrinsics.checkNotNullParameter(temFValue, "temFValue");
        this.f79165a = temCValue;
        this.f79166b = temFValue;
        this.f79167c = f;
        this.f79168d = z2;
        this.f79169e = z5;
    }

    public static /* synthetic */ TemHumValueEvent copy$default(TemHumValueEvent temHumValueEvent, String str, String str2, float f, boolean z2, boolean z5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = temHumValueEvent.f79165a;
        }
        if ((i2 & 2) != 0) {
            str2 = temHumValueEvent.f79166b;
        }
        if ((i2 & 4) != 0) {
            f = temHumValueEvent.f79167c;
        }
        if ((i2 & 8) != 0) {
            z2 = temHumValueEvent.f79168d;
        }
        if ((i2 & 16) != 0) {
            z5 = temHumValueEvent.f79169e;
        }
        boolean z6 = z5;
        float f3 = f;
        return temHumValueEvent.f(str, str2, f3, z2, z6);
    }

    @NotNull
    public final String a() {
        return this.f79165a;
    }

    @NotNull
    public final String b() {
        return this.f79166b;
    }

    public final float c() {
        return this.f79167c;
    }

    public final boolean d() {
        return this.f79168d;
    }

    public final boolean e() {
        return this.f79169e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TemHumValueEvent)) {
            return false;
        }
        TemHumValueEvent temHumValueEvent = (TemHumValueEvent) obj;
        return Intrinsics.areEqual(this.f79165a, temHumValueEvent.f79165a) && Intrinsics.areEqual(this.f79166b, temHumValueEvent.f79166b) && Float.compare(this.f79167c, temHumValueEvent.f79167c) == 0 && this.f79168d == temHumValueEvent.f79168d && this.f79169e == temHumValueEvent.f79169e;
    }

    @NotNull
    public final TemHumValueEvent f(@NotNull String temCValue, @NotNull String temFValue, float f, boolean z2, boolean z5) {
        Intrinsics.checkNotNullParameter(temCValue, "temCValue");
        Intrinsics.checkNotNullParameter(temFValue, "temFValue");
        return new TemHumValueEvent(temCValue, temFValue, f, z2, z5);
    }

    public final float g() {
        return this.f79167c;
    }

    public final boolean h() {
        return this.f79168d;
    }

    public int hashCode() {
        return (((((((this.f79165a.hashCode() * 31) + this.f79166b.hashCode()) * 31) + Float.hashCode(this.f79167c)) * 31) + Boolean.hashCode(this.f79168d)) * 31) + Boolean.hashCode(this.f79169e);
    }

    @NotNull
    public final String i() {
        return this.f79165a;
    }

    @NotNull
    public final String j() {
        return this.f79166b;
    }

    public final boolean k() {
        return this.f79169e;
    }

    @NotNull
    public String toString() {
        return "TemHumValueEvent(temCValue=" + this.f79165a + ", temFValue=" + this.f79166b + ", humValue=" + this.f79167c + ", sensorError=" + this.f79168d + ", isSensor=" + this.f79169e + ")";
    }

    public /* synthetic */ TemHumValueEvent(String str, String str2, float f, boolean z2, boolean z5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, f, (i2 & 8) != 0 ? false : z2, (i2 & 16) != 0 ? true : z5);
    }
}