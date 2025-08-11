package com.govee.base_h71xx.network;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class ChartDataDayInfo {
    private final int chartStorageDay;

    @NotNull
    private final String device;

    @NotNull
    private final String sku;

    public ChartDataDayInfo(@NotNull String sku, @NotNull String device, int i2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        this.sku = sku;
        this.device = device;
        this.chartStorageDay = i2;
    }

    public static /* synthetic */ ChartDataDayInfo copy$default(ChartDataDayInfo chartDataDayInfo, String str, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = chartDataDayInfo.sku;
        }
        if ((i3 & 2) != 0) {
            str2 = chartDataDayInfo.device;
        }
        if ((i3 & 4) != 0) {
            i2 = chartDataDayInfo.chartStorageDay;
        }
        return chartDataDayInfo.copy(str, str2, i2);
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
        return this.chartStorageDay;
    }

    @NotNull
    public final ChartDataDayInfo copy(@NotNull String sku, @NotNull String device, int i2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        return new ChartDataDayInfo(sku, device, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChartDataDayInfo)) {
            return false;
        }
        ChartDataDayInfo chartDataDayInfo = (ChartDataDayInfo) obj;
        return Intrinsics.areEqual(this.sku, chartDataDayInfo.sku) && Intrinsics.areEqual(this.device, chartDataDayInfo.device) && this.chartStorageDay == chartDataDayInfo.chartStorageDay;
    }

    public final int getChartStorageDay() {
        return this.chartStorageDay;
    }

    @NotNull
    public final String getDevice() {
        return this.device;
    }

    @NotNull
    public final String getSku() {
        return this.sku;
    }

    public int hashCode() {
        return (((this.sku.hashCode() * 31) + this.device.hashCode()) * 31) + Integer.hashCode(this.chartStorageDay);
    }

    @NotNull
    public String toString() {
        return "ChartDataDayInfo(sku=" + this.sku + ", device=" + this.device + ", chartStorageDay=" + this.chartStorageDay + ")";
    }
}