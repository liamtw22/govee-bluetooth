package com.govee.base_h71xx.sku_base.adjust.component.bean;

import com.govee.base2kt.utils.BleUtils;
import com.govee.base2light.ble.BleUtil;
import com.govee.base_h71xx.sku_base.adjust.SkuCommonSp;
import com.govee.base_h71xx.temp71xx.viewModel.ThermBindHelper;
import com.govee.base_h71xx.utils.ByteUtilsKt;
import com.govee.base_h71xx.utils.UtlisKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ThermometerSensorInfo {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public static final Companion f78239g = new Companion(null);

    /* renamed from: h, reason: collision with root package name */
    public static final int f78240h = 16777215;

    /* renamed from: a, reason: collision with root package name */
    private boolean f78241a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f78242b;

    /* renamed from: c, reason: collision with root package name */
    private int f78243c;

    /* renamed from: d, reason: collision with root package name */
    private int f78244d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f78245e;
    private int f;

    @SourceDebugExtension({"SMAP\nThermometerSensorInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThermometerSensorInfo.kt\ncom/govee/base_h71xx/sku_base/adjust/component/bean/ThermometerSensorInfo$Companion\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,247:1\n63#2,4:248\n63#2,4:252\n46#2,4:256\n46#2,4:260\n*S KotlinDebug\n*F\n+ 1 ThermometerSensorInfo.kt\ncom/govee/base_h71xx/sku_base/adjust/component/bean/ThermometerSensorInfo$Companion\n*L\n41#1:248,4\n63#1:252,4\n81#1:256,4\n118#1:260,4\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ float getCelValue$default(Companion companion, int i2, boolean z2, String str, boolean z5, int i3, Object obj) {
            if ((i3 & 8) != 0) {
                z5 = true;
            }
            return companion.a(i2, z2, str, z5);
        }

        public static /* synthetic */ float getFahValue$default(Companion companion, int i2, boolean z2, String str, boolean z5, int i3, Object obj) {
            if ((i3 & 8) != 0) {
                z5 = true;
            }
            return companion.b(i2, z2, str, z5);
        }

        public final float a(int i2, boolean z2, @NotNull String sku, boolean z5) {
            int iRoundToInt;
            Intrinsics.checkNotNullParameter(sku, "sku");
            boolean z6 = (i2 >> 23) == 0;
            int i3 = ((i2 & 8388607) / 1000) * 10;
            int sensorTemCaliMap = z5 ? SkuCommonSp.Companion.a().getSensorTemCaliMap(sku) : 0;
            if (z2) {
                if (!z6) {
                    i3 = -i3;
                }
                iRoundToInt = MathKt.roundToInt(((((i3 + sensorTemCaliMap) / 100.0f) - 32) / 1.8d) * 10);
            } else {
                if (!z6) {
                    i3 = -i3;
                }
                iRoundToInt = MathKt.roundToInt(((i3 + (sensorTemCaliMap / 1.8f)) / 100.0f) * 10);
            }
            return iRoundToInt / 10.0f;
        }

        public final float b(int i2, boolean z2, @NotNull String sku, boolean z5) {
            int iRoundToInt;
            Intrinsics.checkNotNullParameter(sku, "sku");
            boolean z6 = (i2 >> 23) == 0;
            int i3 = ((i2 & 8388607) / 1000) * 10;
            UtlisKt.logi("ThermometerSensorInfo", "getFahValue isPositiveNum = " + z6 + " >> realValue = " + i3);
            int sensorTemCaliMap = z5 ? SkuCommonSp.Companion.a().getSensorTemCaliMap(sku) : 0;
            if (z2) {
                if (!z6) {
                    i3 = -i3;
                }
                iRoundToInt = MathKt.roundToInt(((i3 + sensorTemCaliMap) / 100.0f) * 10);
            } else {
                if (!z6) {
                    i3 = -i3;
                }
                iRoundToInt = MathKt.roundToInt(((((i3 + (sensorTemCaliMap / 1.8f)) / 100.0f) * 1.8d) + 32) * 10);
            }
            return iRoundToInt / 10.0f;
        }

        @JvmStatic
        public final float c(@NotNull ThermometerSensorInfo info, boolean z2, @NotNull String sku) {
            Intrinsics.checkNotNullParameter(info, "info");
            Intrinsics.checkNotNullParameter(sku, "sku");
            return z2 ? getFahValue$default(this, info.j(), info.o(), sku, false, 8, null) : getCelValue$default(this, info.j(), info.o(), sku, false, 8, null);
        }

        @JvmStatic
        @NotNull
        public final ThermometerSensorInfo d(@NotNull byte[] bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            ThermometerSensorInfo thermometerSensorInfo = new ThermometerSensorInfo(false, false, 0, 0, false, 0, 63, null);
            if (bytes.length >= 5) {
                thermometerSensorInfo.q(ByteUtilsKt.getByteValueByIndex(bytes[0], 0) == 1);
                thermometerSensorInfo.r(ByteUtilsKt.getByteValueByIndex(bytes[0], 7) == 1);
                SafeLog.Companion companion = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.v(ThermBindHelper.f79242g, "Therm parseBytes isOnline：" + thermometerSensorInfo.l() + " isSensor:" + thermometerSensorInfo.m() + " bytes: " + BleUtil.bytesToHexString(bytes));
                }
                if (thermometerSensorInfo.m()) {
                    Byte orNull = ArraysKt.getOrNull(bytes, 5);
                    thermometerSensorInfo.s(orNull != null && orNull.byteValue() == 1);
                    thermometerSensorInfo.t(ByteUtilsKt.getUnSignedBytesToInt(new byte[]{bytes[1], bytes[2], bytes[3]}, true));
                } else {
                    thermometerSensorInfo.u(!thermometerSensorInfo.l() ? 16777215 : ByteUtilsKt.getUnSignedBytesToInt(new byte[]{bytes[1], bytes[2], bytes[3]}, true));
                    if (thermometerSensorInfo.k() == 16777215) {
                        thermometerSensorInfo.q(false);
                    }
                }
                thermometerSensorInfo.p(BleUtil.getUnsignedByte(bytes[4]));
            }
            return thermometerSensorInfo;
        }

        @JvmStatic
        @NotNull
        public final ThermometerSensorInfo e(@NotNull byte[] bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            ThermometerSensorInfo thermometerSensorInfo = new ThermometerSensorInfo(false, false, 0, 0, false, 0, 63, null);
            thermometerSensorInfo.q(ByteUtilsKt.getByteValueByIndex(bytes[0], 0) == 1);
            thermometerSensorInfo.r(ByteUtilsKt.getByteValueByIndex(bytes[0], 7) == 1);
            SafeLog.Companion companion = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.v(ThermBindHelper.f79242g, "Therm parseBytes ：" + thermometerSensorInfo.l() + " isSensor:" + thermometerSensorInfo.m() + " bytes: " + BleUtil.bytesToHexString(bytes));
            }
            if (thermometerSensorInfo.m()) {
                thermometerSensorInfo.s(bytes[7] == 1);
                thermometerSensorInfo.t(ByteUtilsKt.getUnSignedBytesToInt(new byte[]{bytes[1], bytes[2], bytes[3]}, true));
            } else {
                thermometerSensorInfo.u(!thermometerSensorInfo.l() ? 16777215 : ByteUtilsKt.getUnSignedBytesToInt(new byte[]{bytes[1], bytes[2], bytes[3]}, true));
                if (thermometerSensorInfo.k() == 16777215) {
                    thermometerSensorInfo.q(false);
                }
            }
            thermometerSensorInfo.p(BleUtil.getUnsignedByte(bytes[6]));
            return thermometerSensorInfo;
        }

        @JvmStatic
        @NotNull
        public final ThermometerSensorInfo f(@NotNull byte[] bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            ThermometerSensorInfo thermometerSensorInfo = new ThermometerSensorInfo(false, false, 0, 0, false, 0, 63, null);
            if (bytes.length >= 5) {
                SafeLog.Companion companion = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.i(ThermBindHelper.f79242g, "parseInfo() bytes = " + BleUtils.f35496a.k(bytes));
                }
                thermometerSensorInfo.q(ByteUtilsKt.getByteValueByIndex(bytes[0], 0) == 1);
                thermometerSensorInfo.r(ByteUtilsKt.getByteValueByIndex(bytes[0], 7) == 1);
                if (thermometerSensorInfo.m()) {
                    thermometerSensorInfo.s(true);
                    thermometerSensorInfo.t(ByteUtilsKt.getUnSignedBytesToInt(new byte[]{bytes[1], bytes[2], bytes[3]}, true));
                } else {
                    thermometerSensorInfo.u(!thermometerSensorInfo.l() ? 16777215 : ByteUtilsKt.getUnSignedBytesToInt(new byte[]{bytes[1], bytes[2], bytes[3]}, true));
                }
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.i(ThermBindHelper.f79242g, "parseInfo() isOnline = " + thermometerSensorInfo.l() + " ;  isSensor = " + thermometerSensorInfo.m() + " ; isSensorFaq = " + thermometerSensorInfo.o() + " ; sensorThermometerValue = " + thermometerSensorInfo.j() + " ; thermometerValue = " + thermometerSensorInfo.k());
                }
                thermometerSensorInfo.p(BleUtil.getUnsignedByte(bytes[4]));
            }
            return thermometerSensorInfo;
        }

        @NotNull
        public final ThermometerInfo g(@NotNull ThermometerSensorInfo thermometerSensorInfo, @NotNull String sku) {
            Intrinsics.checkNotNullParameter(thermometerSensorInfo, "thermometerSensorInfo");
            Intrinsics.checkNotNullParameter(sku, "sku");
            ThermometerInfo thermometerInfo = new ThermometerInfo(false, false, null, null, null, 0, 63, null);
            thermometerInfo.q(thermometerSensorInfo.l());
            thermometerInfo.x(thermometerSensorInfo.k());
            return thermometerInfo.o() ? ThermometerInfo.f78228j.e(thermometerInfo, thermometerSensorInfo.k(), sku) : ThermometerInfo.f78228j.e(thermometerInfo, 16777215, sku);
        }

        private Companion() {
        }
    }

    public ThermometerSensorInfo() {
        this(false, false, 0, 0, false, 0, 63, null);
    }

    public static /* synthetic */ ThermometerSensorInfo copy$default(ThermometerSensorInfo thermometerSensorInfo, boolean z2, boolean z5, int i2, int i3, boolean z6, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z2 = thermometerSensorInfo.f78241a;
        }
        if ((i6 & 2) != 0) {
            z5 = thermometerSensorInfo.f78242b;
        }
        if ((i6 & 4) != 0) {
            i2 = thermometerSensorInfo.f78243c;
        }
        if ((i6 & 8) != 0) {
            i3 = thermometerSensorInfo.f78244d;
        }
        if ((i6 & 16) != 0) {
            z6 = thermometerSensorInfo.f78245e;
        }
        if ((i6 & 32) != 0) {
            i5 = thermometerSensorInfo.f;
        }
        boolean z7 = z6;
        int i7 = i5;
        return thermometerSensorInfo.h(z2, z5, i2, i3, z7, i7);
    }

    @JvmStatic
    public static final float getTempCaliValue(@NotNull ThermometerSensorInfo thermometerSensorInfo, boolean z2, @NotNull String str) {
        return f78239g.c(thermometerSensorInfo, z2, str);
    }

    @JvmStatic
    @NotNull
    public static final ThermometerSensorInfo parseBytes(@NotNull byte[] bArr) {
        return f78239g.d(bArr);
    }

    @JvmStatic
    @NotNull
    public static final ThermometerSensorInfo parseBytesH7142(@NotNull byte[] bArr) {
        return f78239g.e(bArr);
    }

    @JvmStatic
    @NotNull
    public static final ThermometerSensorInfo parseInfo(@NotNull byte[] bArr) {
        return f78239g.f(bArr);
    }

    public final boolean a() {
        return !this.f78241a && this.f78242b;
    }

    public final boolean b() {
        return this.f78241a;
    }

    public final boolean c() {
        return this.f78242b;
    }

    public final int d() {
        return this.f78243c;
    }

    public final int e() {
        return this.f78244d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThermometerSensorInfo)) {
            return false;
        }
        ThermometerSensorInfo thermometerSensorInfo = (ThermometerSensorInfo) obj;
        return this.f78241a == thermometerSensorInfo.f78241a && this.f78242b == thermometerSensorInfo.f78242b && this.f78243c == thermometerSensorInfo.f78243c && this.f78244d == thermometerSensorInfo.f78244d && this.f78245e == thermometerSensorInfo.f78245e && this.f == thermometerSensorInfo.f;
    }

    public final boolean f() {
        return this.f78245e;
    }

    public final int g() {
        return this.f;
    }

    @NotNull
    public final ThermometerSensorInfo h(boolean z2, boolean z5, int i2, int i3, boolean z6, int i5) {
        return new ThermometerSensorInfo(z2, z5, i2, i3, z6, i5);
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.f78241a) * 31) + Boolean.hashCode(this.f78242b)) * 31) + Integer.hashCode(this.f78243c)) * 31) + Integer.hashCode(this.f78244d)) * 31) + Boolean.hashCode(this.f78245e)) * 31) + Integer.hashCode(this.f);
    }

    public final int i() {
        return this.f;
    }

    public final int j() {
        return this.f78244d;
    }

    public final int k() {
        return this.f78243c;
    }

    public final boolean l() {
        return this.f78242b;
    }

    public final boolean m() {
        return this.f78241a;
    }

    public final boolean n() {
        return !this.f78242b && this.f78241a;
    }

    public final boolean o() {
        return this.f78245e;
    }

    public final void p(int i2) {
        this.f = i2;
    }

    public final void q(boolean z2) {
        this.f78242b = z2;
    }

    public final void r(boolean z2) {
        this.f78241a = z2;
    }

    public final void s(boolean z2) {
        this.f78245e = z2;
    }

    public final void t(int i2) {
        this.f78244d = i2;
    }

    @NotNull
    public String toString() {
        return "ThermometerSensorInfo(isSensor=" + this.f78241a + ", isOnline=" + this.f78242b + ", thermometerValue=" + this.f78243c + ", sensorThermometerValue=" + this.f78244d + ", isSensorFaq=" + this.f78245e + ", minOffset=" + this.f + ")";
    }

    public final void u(int i2) {
        this.f78243c = i2;
    }

    public ThermometerSensorInfo(boolean z2, boolean z5, int i2, int i3, boolean z6, int i5) {
        this.f78241a = z2;
        this.f78242b = z5;
        this.f78243c = i2;
        this.f78244d = i3;
        this.f78245e = z6;
        this.f = i5;
    }

    public /* synthetic */ ThermometerSensorInfo(boolean z2, boolean z5, int i2, int i3, boolean z6, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? true : z2, (i6 & 2) != 0 ? true : z5, (i6 & 4) != 0 ? 16777215 : i2, (i6 & 8) != 0 ? 16777215 : i3, (i6 & 16) != 0 ? false : z6, (i6 & 32) != 0 ? 0 : i5);
    }
}