package com.govee.base_h71xx.airBind71xx.model;

import com.govee.base2light.ble.BleUtil;
import com.govee.base_h71xx.utils.ByteUtilsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes8.dex */
public final class AirSensorInfo {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public static final Companion f75980g = new Companion(null);

    /* renamed from: h, reason: collision with root package name */
    public static final int f75981h = 65535;

    /* renamed from: a, reason: collision with root package name */
    private boolean f75982a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f75983b;

    /* renamed from: c, reason: collision with root package name */
    private int f75984c;

    /* renamed from: d, reason: collision with root package name */
    private int f75985d;

    /* renamed from: e, reason: collision with root package name */
    private int f75986e;
    private int f;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final AirSensorInfo a(@NotNull byte[] bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            AirSensorInfo airSensorInfo = new AirSensorInfo(false, false, 0, 0, 0, 0, 63, null);
            airSensorInfo.t(ByteUtilsKt.getByteValueByIndex(bytes[0], 0) == 1);
            airSensorInfo.u(ByteUtilsKt.getByteValueByIndex(bytes[0], 7) == 1);
            if (airSensorInfo.p()) {
                airSensorInfo.v(ByteUtilsKt.getUnSignedBytesToInt(new byte[]{bytes[1], bytes[2]}, true));
            } else {
                airSensorInfo.r(!airSensorInfo.o() ? 65535 : ByteUtilsKt.getUnSignedBytesToInt(new byte[]{bytes[1], bytes[2]}, true));
            }
            airSensorInfo.q(BleUtil.getUnsignedByte(bytes[3]));
            airSensorInfo.s(BleUtil.getUnsignedByte(bytes[4]));
            return airSensorInfo;
        }

        @JvmStatic
        @NotNull
        public final AirSensorInfo b(@NotNull byte[] bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            AirSensorInfo airSensorInfo = new AirSensorInfo(false, false, 0, 0, 0, 0, 63, null);
            airSensorInfo.t(ByteUtilsKt.getByteValueByIndex(bytes[0], 0) == 1);
            airSensorInfo.u(ByteUtilsKt.getByteValueByIndex(bytes[0], 7) == 1);
            if (airSensorInfo.p()) {
                airSensorInfo.v(ByteUtilsKt.getUnSignedBytesToInt(new byte[]{bytes[1], bytes[2]}, true));
            } else {
                airSensorInfo.r(!airSensorInfo.o() ? 65535 : ByteUtilsKt.getUnSignedBytesToInt(new byte[]{bytes[1], bytes[2]}, true));
            }
            airSensorInfo.q(BleUtil.getUnsignedByte(bytes[3]));
            airSensorInfo.s(BleUtil.getUnsignedByte(bytes[4]));
            return airSensorInfo;
        }

        @JvmStatic
        @NotNull
        public final AirSensorInfo c(@NotNull byte[] bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            AirSensorInfo airSensorInfo = new AirSensorInfo(false, false, 0, 0, 0, 0, 63, null);
            airSensorInfo.t(ByteUtilsKt.getByteValueByIndex(bytes[3], 0) == 1);
            airSensorInfo.u(ByteUtilsKt.getByteValueByIndex(bytes[3], 7) == 1);
            if (airSensorInfo.p()) {
                airSensorInfo.v(ByteUtilsKt.getUnSignedBytesToInt(new byte[]{bytes[1], bytes[2]}, true));
            } else {
                airSensorInfo.r(!airSensorInfo.o() ? 65535 : ByteUtilsKt.getUnSignedBytesToInt(new byte[]{bytes[1], bytes[2]}, true));
            }
            airSensorInfo.q(BleUtil.getUnsignedByte(bytes[0]));
            airSensorInfo.s(BleUtil.getUnsignedByte(bytes[4]));
            return airSensorInfo;
        }

        private Companion() {
        }
    }

    public AirSensorInfo() {
        this(false, false, 0, 0, 0, 0, 63, null);
    }

    public static /* synthetic */ AirSensorInfo copy$default(AirSensorInfo airSensorInfo, boolean z2, boolean z5, int i2, int i3, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z2 = airSensorInfo.f75982a;
        }
        if ((i7 & 2) != 0) {
            z5 = airSensorInfo.f75983b;
        }
        if ((i7 & 4) != 0) {
            i2 = airSensorInfo.f75984c;
        }
        if ((i7 & 8) != 0) {
            i3 = airSensorInfo.f75985d;
        }
        if ((i7 & 16) != 0) {
            i5 = airSensorInfo.f75986e;
        }
        if ((i7 & 32) != 0) {
            i6 = airSensorInfo.f;
        }
        int i8 = i5;
        int i9 = i6;
        return airSensorInfo.i(z2, z5, i2, i3, i8, i9);
    }

    @JvmStatic
    @NotNull
    public static final AirSensorInfo parseBytes(@NotNull byte[] bArr) {
        return f75980g.a(bArr);
    }

    @JvmStatic
    @NotNull
    public static final AirSensorInfo parseBytesH7129(@NotNull byte[] bArr) {
        return f75980g.b(bArr);
    }

    @JvmStatic
    @NotNull
    public static final AirSensorInfo parseBytesV2(@NotNull byte[] bArr) {
        return f75980g.c(bArr);
    }

    public final boolean a() {
        return this.f75983b && !this.f75982a;
    }

    public final boolean b() {
        return this.f75982a;
    }

    public final boolean c() {
        return this.f75983b;
    }

    public final int d() {
        return this.f75984c;
    }

    public final int e() {
        return this.f75985d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AirSensorInfo)) {
            return false;
        }
        AirSensorInfo airSensorInfo = (AirSensorInfo) obj;
        return this.f75982a == airSensorInfo.f75982a && this.f75983b == airSensorInfo.f75983b && this.f75984c == airSensorInfo.f75984c && this.f75985d == airSensorInfo.f75985d && this.f75986e == airSensorInfo.f75986e && this.f == airSensorInfo.f;
    }

    public final int f() {
        return this.f75986e;
    }

    public final int g() {
        return this.f;
    }

    public final boolean h() {
        return (this.f75983b || this.f75982a) ? false : true;
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.f75982a) * 31) + Boolean.hashCode(this.f75983b)) * 31) + Integer.hashCode(this.f75984c)) * 31) + Integer.hashCode(this.f75985d)) * 31) + Integer.hashCode(this.f75986e)) * 31) + Integer.hashCode(this.f);
    }

    @NotNull
    public final AirSensorInfo i(boolean z2, boolean z5, int i2, int i3, int i5, int i6) {
        return new AirSensorInfo(z2, z5, i2, i3, i5, i6);
    }

    public final int j() {
        return this.f75986e;
    }

    public final int k() {
        return this.f75984c;
    }

    public final int l() {
        return this.f;
    }

    public final int m() {
        return this.f75985d;
    }

    public final boolean n() {
        return this.f75983b;
    }

    public final boolean o() {
        return this.f75983b;
    }

    public final boolean p() {
        return this.f75982a;
    }

    public final void q(int i2) {
        this.f75986e = i2;
    }

    public final void r(int i2) {
        this.f75984c = i2;
    }

    public final void s(int i2) {
        this.f = i2;
    }

    public final void t(boolean z2) {
        this.f75983b = z2;
    }

    @NotNull
    public String toString() {
        return "AirSensorInfo(isSensor=" + this.f75982a + ", isOnline=" + this.f75983b + ", bindDevicePmValue=" + this.f75984c + ", sensorPmValue=" + this.f75985d + ", airQualityLevel=" + this.f75986e + ", minOffset=" + this.f + ")";
    }

    public final void u(boolean z2) {
        this.f75982a = z2;
    }

    public final void v(int i2) {
        this.f75985d = i2;
    }

    public AirSensorInfo(boolean z2, boolean z5, int i2, int i3, int i5, int i6) {
        this.f75982a = z2;
        this.f75983b = z5;
        this.f75984c = i2;
        this.f75985d = i3;
        this.f75986e = i5;
        this.f = i6;
    }

    public /* synthetic */ AirSensorInfo(boolean z2, boolean z5, int i2, int i3, int i5, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? false : z2, (i7 & 2) != 0 ? false : z5, (i7 & 4) != 0 ? 65535 : i2, (i7 & 8) != 0 ? 65535 : i3, (i7 & 16) != 0 ? 1 : i5, (i7 & 32) != 0 ? 0 : i6);
    }
}