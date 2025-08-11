package com.govee.base_h71xx.pact;

import com.govee.base2home.util.TimeFormatM;
import com.govee.ui.R;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nSensorData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SensorData.kt\ncom/govee/base_h71xx/pact/SensorData\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,141:1\n70#2,4:142\n*S KotlinDebug\n*F\n+ 1 SensorData.kt\ncom/govee/base_h71xx/pact/SensorData\n*L\n61#1:142,4\n*E\n"})
/* loaded from: classes9.dex */
public final class SensorData {

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public static final Companion f77739n = new Companion(null);

    /* renamed from: o, reason: collision with root package name */
    public static final int f77740o = 0;

    /* renamed from: p, reason: collision with root package name */
    public static final int f77741p = 1;

    /* renamed from: q, reason: collision with root package name */
    public static final int f77742q = 2;

    /* renamed from: r, reason: collision with root package name */
    public static final int f77743r = -1;

    /* renamed from: a, reason: collision with root package name */
    private int f77744a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f77745b;

    /* renamed from: c, reason: collision with root package name */
    private int f77746c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private String f77747d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f77748e;
    private boolean f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f77749g;

    /* renamed from: h, reason: collision with root package name */
    private int f77750h;

    /* renamed from: i, reason: collision with root package name */
    private int f77751i;

    /* renamed from: j, reason: collision with root package name */
    private long f77752j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    private String f77753k;

    /* renamed from: l, reason: collision with root package name */
    private long f77754l;

    /* renamed from: m, reason: collision with root package name */
    @Nullable
    private byte[] f77755m;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public SensorData(int i2, boolean z2, int i3, @NotNull String sensorStr, boolean z5, boolean z6, boolean z7, int i5, int i6, long j2) {
        Intrinsics.checkNotNullParameter(sensorStr, "sensorStr");
        this.f77744a = i2;
        this.f77745b = z2;
        this.f77746c = i3;
        this.f77747d = sensorStr;
        this.f77748e = z5;
        this.f = z6;
        this.f77749g = z7;
        this.f77750h = i5;
        this.f77751i = i6;
        this.f77752j = j2;
        this.f77753k = a();
    }

    private final String a() {
        if (this.f77752j != 0) {
            String strO = TimeFormatM.getInstance().o(this.f77752j * 1000);
            Intrinsics.checkNotNullExpressionValue(strO, "formatTimeToHMMD(...)");
            return strO;
        }
        if (this.f77746c < 0) {
            this.f77746c = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - (this.f77746c * 60000);
        if (this.f77754l < jCurrentTimeMillis) {
            this.f77754l = jCurrentTimeMillis;
        } else {
            SafeLog.Companion companion = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.e("sensorData", " curMinOffsetStamp: " + TimeFormatM.getInstance().o(jCurrentTimeMillis));
            }
        }
        String strO2 = TimeFormatM.getInstance().o(this.f77754l);
        Intrinsics.checkNotNullExpressionValue(strO2, "formatTimeToHMMD(...)");
        return strO2;
    }

    public final void A(boolean z2) {
        this.f = z2;
    }

    public final void B(long j2) {
        this.f77752j = j2;
    }

    public final int b() {
        return this.f77751i;
    }

    public final int c() {
        return this.f77750h;
    }

    @NotNull
    public final String d() {
        return this.f77753k;
    }

    public final long e() {
        return this.f77754l;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(SensorData.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.govee.base_h71xx.pact.SensorData");
        SensorData sensorData = (SensorData) obj;
        if (this.f77744a == sensorData.f77744a && this.f77745b == sensorData.f77745b && this.f77746c == sensorData.f77746c && Intrinsics.areEqual(this.f77747d, sensorData.f77747d) && this.f77748e == sensorData.f77748e && this.f == sensorData.f && this.f77749g == sensorData.f77749g && this.f77750h == sensorData.f77750h && this.f77751i == sensorData.f77751i) {
            return Intrinsics.areEqual(this.f77753k, sensorData.f77753k);
        }
        return false;
    }

    public final int f() {
        return this.f77746c;
    }

    @Nullable
    public final byte[] g() {
        return this.f77755m;
    }

    @NotNull
    public final String h() {
        return this.f77747d;
    }

    public int hashCode() {
        return (((((((((((((((((this.f77744a * 31) + Boolean.hashCode(this.f77745b)) * 31) + this.f77746c) * 31) + this.f77747d.hashCode()) * 31) + Boolean.hashCode(this.f77748e)) * 31) + Boolean.hashCode(this.f)) * 31) + Boolean.hashCode(this.f77749g)) * 31) + this.f77750h) * 31) + this.f77751i) * 31) + this.f77753k.hashCode();
    }

    public final int i() {
        return this.f77744a;
    }

    public final int j() {
        int i2 = this.f77744a;
        return i2 != 0 ? i2 != 1 ? i2 != 2 ? R.mipmap.new_widget_ios_icon_temp : R.mipmap.new_widget_ios_icon_pm25 : R.mipmap.new_widget_ios_icon_humi : R.mipmap.new_widget_ios_icon_temp;
    }

    public final long k() {
        return this.f77752j;
    }

    public final boolean l() {
        return this.f77745b;
    }

    public final boolean m() {
        return this.f77748e;
    }

    public final boolean n() {
        return this.f77749g;
    }

    public final boolean o() {
        return this.f;
    }

    public final void p(int i2) {
        this.f77751i = i2;
    }

    public final void q(int i2) {
        this.f77750h = i2;
    }

    public final void r(boolean z2) {
        this.f77745b = z2;
    }

    public final void s(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f77753k = str;
    }

    public final void t(boolean z2) {
        this.f77748e = z2;
    }

    public final void u(long j2) {
        this.f77754l = j2;
    }

    public final void v(int i2) {
        this.f77746c = i2;
    }

    public final void w(@Nullable byte[] bArr) {
        this.f77755m = bArr;
    }

    public final void x(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f77747d = str;
    }

    public final void y(int i2) {
        this.f77744a = i2;
    }

    public final void z(boolean z2) {
        this.f77749g = z2;
    }

    public /* synthetic */ SensorData(int i2, boolean z2, int i3, String str, boolean z5, boolean z6, boolean z7, int i5, int i6, long j2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i7 & 2) != 0 ? false : z2, i3, str, z5, (i7 & 32) != 0 ? true : z6, (i7 & 64) != 0 ? false : z7, (i7 & 128) != 0 ? -1 : i5, (i7 & 256) != 0 ? -1 : i6, (i7 & 512) != 0 ? 0L : j2);
    }
}