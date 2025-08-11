package com.govee.base_h71xx.network;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class ChartTaskReq {

    @NotNull
    private final String device;
    private final int shared;

    @NotNull
    private final String sku;

    @NotNull
    private final TaskTimeRange timeRange;

    public ChartTaskReq(@NotNull String sku, @NotNull String device, int i2, @NotNull TaskTimeRange timeRange) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(timeRange, "timeRange");
        this.sku = sku;
        this.device = device;
        this.shared = i2;
        this.timeRange = timeRange;
    }

    public static /* synthetic */ ChartTaskReq copy$default(ChartTaskReq chartTaskReq, String str, String str2, int i2, TaskTimeRange taskTimeRange, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = chartTaskReq.sku;
        }
        if ((i3 & 2) != 0) {
            str2 = chartTaskReq.device;
        }
        if ((i3 & 4) != 0) {
            i2 = chartTaskReq.shared;
        }
        if ((i3 & 8) != 0) {
            taskTimeRange = chartTaskReq.timeRange;
        }
        return chartTaskReq.copy(str, str2, i2, taskTimeRange);
    }

    @NotNull
    public final String component1() {
        return this.sku;
    }

    @NotNull
    public final String component2() {
        return this.device;
    }

    public final int component3() {
        return this.shared;
    }

    @NotNull
    public final TaskTimeRange component4() {
        return this.timeRange;
    }

    @NotNull
    public final ChartTaskReq copy(@NotNull String sku, @NotNull String device, int i2, @NotNull TaskTimeRange timeRange) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(timeRange, "timeRange");
        return new ChartTaskReq(sku, device, i2, timeRange);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChartTaskReq)) {
            return false;
        }
        ChartTaskReq chartTaskReq = (ChartTaskReq) obj;
        return Intrinsics.areEqual(this.sku, chartTaskReq.sku) && Intrinsics.areEqual(this.device, chartTaskReq.device) && this.shared == chartTaskReq.shared && Intrinsics.areEqual(this.timeRange, chartTaskReq.timeRange);
    }

    @NotNull
    public final String getDevice() {
        return this.device;
    }

    public final int getShared() {
        return this.shared;
    }

    @NotNull
    public final String getSku() {
        return this.sku;
    }

    @NotNull
    public final TaskTimeRange getTimeRange() {
        return this.timeRange;
    }

    public int hashCode() {
        return (((((this.sku.hashCode() * 31) + this.device.hashCode()) * 31) + Integer.hashCode(this.shared)) * 31) + this.timeRange.hashCode();
    }

    @NotNull
    public String toString() {
        return "ChartTaskReq(sku=" + this.sku + ", device=" + this.device + ", shared=" + this.shared + ", timeRange=" + this.timeRange + ")";
    }
}