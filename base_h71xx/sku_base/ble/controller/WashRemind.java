package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2kt.utils.BleUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class WashRemind {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final Companion f78624d = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    private boolean f78625a;

    /* renamed from: b, reason: collision with root package name */
    private int f78626b;

    /* renamed from: c, reason: collision with root package name */
    private int f78627c;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final WashRemind a(@NotNull byte[] validBytes) {
            Intrinsics.checkNotNullParameter(validBytes, "validBytes");
            boolean z2 = validBytes[0] == 1;
            BleUtils.Companion companion = BleUtils.f35496a;
            return new WashRemind(z2, companion.E(new byte[]{validBytes[1], validBytes[2]}, true), companion.E(new byte[]{validBytes[3], validBytes[4]}, true));
        }

        private Companion() {
        }
    }

    public WashRemind() {
        this(false, 0, 0, 7, null);
    }

    public static /* synthetic */ WashRemind copy$default(WashRemind washRemind, boolean z2, int i2, int i3, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z2 = washRemind.f78625a;
        }
        if ((i5 & 2) != 0) {
            i2 = washRemind.f78626b;
        }
        if ((i5 & 4) != 0) {
            i3 = washRemind.f78627c;
        }
        return washRemind.d(z2, i2, i3);
    }

    public final boolean a() {
        return this.f78625a;
    }

    public final int b() {
        return this.f78626b;
    }

    public final int c() {
        return this.f78627c;
    }

    @NotNull
    public final WashRemind d(boolean z2, int i2, int i3) {
        return new WashRemind(z2, i2, i3);
    }

    public final boolean e() {
        return this.f78625a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WashRemind)) {
            return false;
        }
        WashRemind washRemind = (WashRemind) obj;
        return this.f78625a == washRemind.f78625a && this.f78626b == washRemind.f78626b && this.f78627c == washRemind.f78627c;
    }

    public final int f() {
        return this.f78627c;
    }

    public final int g() {
        return this.f78626b;
    }

    public final void h(boolean z2) {
        this.f78625a = z2;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f78625a) * 31) + Integer.hashCode(this.f78626b)) * 31) + Integer.hashCode(this.f78627c);
    }

    public final void i(int i2) {
        this.f78627c = i2;
    }

    public final void j(int i2) {
        this.f78626b = i2;
    }

    @NotNull
    public String toString() {
        return "WashRemind(open=" + this.f78625a + ", washHour=" + this.f78626b + ", remainHour=" + this.f78627c + ")";
    }

    public WashRemind(boolean z2, int i2, int i3) {
        this.f78625a = z2;
        this.f78626b = i2;
        this.f78627c = i3;
    }

    public /* synthetic */ WashRemind(boolean z2, int i2, int i3, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? true : z2, (i5 & 2) != 0 ? 336 : i2, (i5 & 4) != 0 ? 336 : i3);
    }
}