package com.govee.base_h71xx.sensorGms.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class AirSensorInfo extends AbsSensorInfo {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final Companion f77845i = new Companion(null);

    /* renamed from: j, reason: collision with root package name */
    public static final int f77846j = 65535;
    private int f = 1;

    /* renamed from: g, reason: collision with root package name */
    private int f77847g = 65535;

    /* renamed from: h, reason: collision with root package name */
    private int f77848h = 65535;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.govee.base_h71xx.sensorGms.bean.AbsSensorInfo
    public int c() {
        return this.f77848h;
    }

    @Override // com.govee.base_h71xx.sensorGms.bean.AbsSensorInfo
    public int d() {
        return this.f77847g;
    }

    @Override // com.govee.base_h71xx.sensorGms.bean.AbsSensorInfo
    public void k(int i2) {
        this.f77848h = i2;
    }

    @Override // com.govee.base_h71xx.sensorGms.bean.AbsSensorInfo
    public void l(int i2) {
        this.f77847g = i2;
    }

    public final int m() {
        return this.f;
    }

    public final void n(int i2) {
        this.f = i2;
    }
}