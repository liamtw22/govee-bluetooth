package com.govee.base_h71xx.sku_base.chart.event;

import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ChartStopReqEvent {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f78879a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f78880b;

    public ChartStopReqEvent(@NotNull String sku, @NotNull String device) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        this.f78879a = sku;
        this.f78880b = device;
    }

    public static /* synthetic */ ChartStopReqEvent copy$default(ChartStopReqEvent chartStopReqEvent, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = chartStopReqEvent.f78879a;
        }
        if ((i2 & 2) != 0) {
            str2 = chartStopReqEvent.f78880b;
        }
        return chartStopReqEvent.c(str, str2);
    }

    @NotNull
    public final String a() {
        return this.f78879a;
    }

    @NotNull
    public final String b() {
        return this.f78880b;
    }

    @NotNull
    public final ChartStopReqEvent c(@NotNull String sku, @NotNull String device) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        return new ChartStopReqEvent(sku, device);
    }

    @NotNull
    public final String d() {
        return this.f78880b;
    }

    @NotNull
    public final String e() {
        return this.f78879a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChartStopReqEvent)) {
            return false;
        }
        ChartStopReqEvent chartStopReqEvent = (ChartStopReqEvent) obj;
        return Intrinsics.areEqual(this.f78879a, chartStopReqEvent.f78879a) && Intrinsics.areEqual(this.f78880b, chartStopReqEvent.f78880b);
    }

    public final void f() {
        EventBus.getDefault().n(this);
    }

    public int hashCode() {
        return (this.f78879a.hashCode() * 31) + this.f78880b.hashCode();
    }

    @NotNull
    public String toString() {
        return "ChartStopReqEvent(sku=" + this.f78879a + ", device=" + this.f78880b + ")";
    }
}