package com.govee.base_h71xx.sku_base.adjust.component.bean;

import com.govee.base2home.pact.BleUtil;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class AirQualityInfo {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final Companion f78216d = new Companion(null);

    /* renamed from: e, reason: collision with root package name */
    public static final int f78217e = 65535;
    public static final int f = 0;

    /* renamed from: g, reason: collision with root package name */
    public static final int f78218g = 5;

    /* renamed from: h, reason: collision with root package name */
    public static final int f78219h = 1;

    /* renamed from: i, reason: collision with root package name */
    public static final int f78220i = 2;

    /* renamed from: j, reason: collision with root package name */
    public static final int f78221j = 3;

    /* renamed from: k, reason: collision with root package name */
    public static final int f78222k = 4;

    /* renamed from: l, reason: collision with root package name */
    public static final int f78223l = 6;

    /* renamed from: a, reason: collision with root package name */
    private int f78224a;

    /* renamed from: b, reason: collision with root package name */
    private int f78225b;

    /* renamed from: c, reason: collision with root package name */
    private int f78226c;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final AirQualityInfo a(@NotNull byte[] bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            AirQualityInfo airQualityInfo = new AirQualityInfo(0, 0, 0, 7, null);
            airQualityInfo.i(BleUtil.getSignedInt(new byte[]{bytes[0], bytes[1]}, true));
            airQualityInfo.h(BleUtil.getUnsignedByte(bytes[2]));
            airQualityInfo.j(BleUtil.getUnsignedByte(bytes[3]));
            return airQualityInfo;
        }

        @JvmStatic
        @NotNull
        public final byte[] b(@Nullable AirQualityInfo airQualityInfo) {
            if (airQualityInfo == null) {
                return new byte[0];
            }
            byte[] signedBytesFor2 = BleUtil.getSignedBytesFor2(airQualityInfo.f(), true);
            return new byte[]{signedBytesFor2[0], signedBytesFor2[1], (byte) airQualityInfo.e(), (byte) airQualityInfo.g()};
        }

        private Companion() {
        }
    }

    public AirQualityInfo() {
        this(0, 0, 0, 7, null);
    }

    public static /* synthetic */ AirQualityInfo copy$default(AirQualityInfo airQualityInfo, int i2, int i3, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = airQualityInfo.f78224a;
        }
        if ((i6 & 2) != 0) {
            i3 = airQualityInfo.f78225b;
        }
        if ((i6 & 4) != 0) {
            i5 = airQualityInfo.f78226c;
        }
        return airQualityInfo.d(i2, i3, i5);
    }

    @JvmStatic
    @NotNull
    public static final AirQualityInfo parseInfo(@NotNull byte[] bArr) {
        return f78216d.a(bArr);
    }

    @JvmStatic
    @NotNull
    public static final byte[] parseToByte(@Nullable AirQualityInfo airQualityInfo) {
        return f78216d.b(airQualityInfo);
    }

    public final int a() {
        return this.f78224a;
    }

    public final int b() {
        return this.f78225b;
    }

    public final int c() {
        return this.f78226c;
    }

    @NotNull
    public final AirQualityInfo d(int i2, int i3, int i5) {
        return new AirQualityInfo(i2, i3, i5);
    }

    public final int e() {
        return this.f78225b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AirQualityInfo)) {
            return false;
        }
        AirQualityInfo airQualityInfo = (AirQualityInfo) obj;
        return this.f78224a == airQualityInfo.f78224a && this.f78225b == airQualityInfo.f78225b && this.f78226c == airQualityInfo.f78226c;
    }

    public final int f() {
        return this.f78224a;
    }

    public final int g() {
        return this.f78226c;
    }

    public final void h(int i2) {
        this.f78225b = i2;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f78224a) * 31) + Integer.hashCode(this.f78225b)) * 31) + Integer.hashCode(this.f78226c);
    }

    public final void i(int i2) {
        this.f78224a = i2;
    }

    public final void j(int i2) {
        this.f78226c = i2;
    }

    @NotNull
    public String toString() {
        return "AirQualityInfo(airValue=" + this.f78224a + ", airStatus=" + this.f78225b + ", percentValue=" + this.f78226c + ")";
    }

    public AirQualityInfo(int i2, int i3, int i5) {
        this.f78224a = i2;
        this.f78225b = i3;
        this.f78226c = i5;
    }

    public /* synthetic */ AirQualityInfo(int i2, int i3, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0 : i2, (i6 & 2) != 0 ? 5 : i3, (i6 & 4) != 0 ? 100 : i5);
    }
}