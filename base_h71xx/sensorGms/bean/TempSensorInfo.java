package com.govee.base_h71xx.sensorGms.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class TempSensorInfo extends AbsSensorInfo {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final Companion f77852i = new Companion(null);

    /* renamed from: j, reason: collision with root package name */
    public static final int f77853j = 16777215;
    private boolean f;

    /* renamed from: g, reason: collision with root package name */
    private int f77854g;

    /* renamed from: h, reason: collision with root package name */
    private int f77855h;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public TempSensorInfo() {
        this(false, 0, 0, 7, null);
    }

    public static /* synthetic */ TempSensorInfo copy$default(TempSensorInfo tempSensorInfo, boolean z2, int i2, int i3, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z2 = tempSensorInfo.f;
        }
        if ((i5 & 2) != 0) {
            i2 = tempSensorInfo.f77854g;
        }
        if ((i5 & 4) != 0) {
            i3 = tempSensorInfo.f77855h;
        }
        return tempSensorInfo.p(z2, i2, i3);
    }

    @Override // com.govee.base_h71xx.sensorGms.bean.AbsSensorInfo
    public int c() {
        return this.f77855h;
    }

    @Override // com.govee.base_h71xx.sensorGms.bean.AbsSensorInfo
    public int d() {
        return this.f77854g;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TempSensorInfo)) {
            return false;
        }
        TempSensorInfo tempSensorInfo = (TempSensorInfo) obj;
        return this.f == tempSensorInfo.f && this.f77854g == tempSensorInfo.f77854g && this.f77855h == tempSensorInfo.f77855h;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f) * 31) + Integer.hashCode(this.f77854g)) * 31) + Integer.hashCode(this.f77855h);
    }

    @Override // com.govee.base_h71xx.sensorGms.bean.AbsSensorInfo
    public void k(int i2) {
        this.f77855h = i2;
    }

    @Override // com.govee.base_h71xx.sensorGms.bean.AbsSensorInfo
    public void l(int i2) {
        this.f77854g = i2;
    }

    public final boolean m() {
        return this.f;
    }

    public final int n() {
        return this.f77854g;
    }

    public final int o() {
        return this.f77855h;
    }

    @NotNull
    public final TempSensorInfo p(boolean z2, int i2, int i3) {
        return new TempSensorInfo(z2, i2, i3);
    }

    public final boolean q() {
        return this.f;
    }

    public final void r(boolean z2) {
        this.f = z2;
    }

    @NotNull
    public String toString() {
        return "TempSensorInfo(isSensorFaq=" + this.f + ", thermometerValue=" + d() + ", sensorThermometerValue=" + c() + ")";
    }

    public /* synthetic */ TempSensorInfo(boolean z2, int i2, int i3, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? false : z2, (i5 & 2) != 0 ? 16777215 : i2, (i5 & 4) != 0 ? 16777215 : i3);
    }

    public TempSensorInfo(boolean z2, int i2, int i3) {
        this.f = z2;
        this.f77854g = i2;
        this.f77855h = i3;
    }
}