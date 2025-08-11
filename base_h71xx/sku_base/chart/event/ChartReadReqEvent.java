package com.govee.base_h71xx.sku_base.chart.event;

import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ChartReadReqEvent {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f78876a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f78877b;

    /* renamed from: c, reason: collision with root package name */
    private final long f78878c;

    public ChartReadReqEvent(@NotNull String sku, @NotNull String device, long j2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        this.f78876a = sku;
        this.f78877b = device;
        this.f78878c = j2;
    }

    public static /* synthetic */ ChartReadReqEvent copy$default(ChartReadReqEvent chartReadReqEvent, String str, String str2, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = chartReadReqEvent.f78876a;
        }
        if ((i2 & 2) != 0) {
            str2 = chartReadReqEvent.f78877b;
        }
        if ((i2 & 4) != 0) {
            j2 = chartReadReqEvent.f78878c;
        }
        return chartReadReqEvent.d(str, str2, j2);
    }

    @NotNull
    public final String a() {
        return this.f78876a;
    }

    @NotNull
    public final String b() {
        return this.f78877b;
    }

    public final long c() {
        return this.f78878c;
    }

    @NotNull
    public final ChartReadReqEvent d(@NotNull String sku, @NotNull String device, long j2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        return new ChartReadReqEvent(sku, device, j2);
    }

    @NotNull
    public final String e() {
        return this.f78877b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChartReadReqEvent)) {
            return false;
        }
        ChartReadReqEvent chartReadReqEvent = (ChartReadReqEvent) obj;
        return Intrinsics.areEqual(this.f78876a, chartReadReqEvent.f78876a) && Intrinsics.areEqual(this.f78877b, chartReadReqEvent.f78877b) && this.f78878c == chartReadReqEvent.f78878c;
    }

    public final long f() {
        return this.f78878c;
    }

    @NotNull
    public final String g() {
        return this.f78876a;
    }

    public final void h() {
        EventBus.getDefault().n(this);
    }

    public int hashCode() {
        return (((this.f78876a.hashCode() * 31) + this.f78877b.hashCode()) * 31) + Long.hashCode(this.f78878c);
    }

    @NotNull
    public String toString() {
        return "ChartReadReqEvent(sku=" + this.f78876a + ", device=" + this.f78877b + ", lastDataClearTime=" + this.f78878c + ")";
    }
}