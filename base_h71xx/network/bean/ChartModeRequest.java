package com.govee.base_h71xx.network.bean;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class ChartModeRequest {

    @NotNull
    private final String device;
    private final long lastTime;
    private final int shared;

    @NotNull
    private final String sku;

    public ChartModeRequest(@NotNull String sku, @NotNull String device, long j2, int i2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        this.sku = sku;
        this.device = device;
        this.lastTime = j2;
        this.shared = i2;
    }

    public static /* synthetic */ ChartModeRequest copy$default(ChartModeRequest chartModeRequest, String str, String str2, long j2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = chartModeRequest.sku;
        }
        if ((i3 & 2) != 0) {
            str2 = chartModeRequest.device;
        }
        if ((i3 & 4) != 0) {
            j2 = chartModeRequest.lastTime;
        }
        if ((i3 & 8) != 0) {
            i2 = chartModeRequest.shared;
        }
        int i5 = i2;
        return chartModeRequest.copy(str, str2, j2, i5);
    }

    @NotNull
    public final String component1() {
        return this.sku;
    }

    @NotNull
    public final String component2() {
        return this.device;
    }

    public final long component3() {
        return this.lastTime;
    }

    public final int component4() {
        return this.shared;
    }

    @NotNull
    public final ChartModeRequest copy(@NotNull String sku, @NotNull String device, long j2, int i2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        return new ChartModeRequest(sku, device, j2, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChartModeRequest)) {
            return false;
        }
        ChartModeRequest chartModeRequest = (ChartModeRequest) obj;
        return Intrinsics.areEqual(this.sku, chartModeRequest.sku) && Intrinsics.areEqual(this.device, chartModeRequest.device) && this.lastTime == chartModeRequest.lastTime && this.shared == chartModeRequest.shared;
    }

    @NotNull
    public final String getDevice() {
        return this.device;
    }

    public final long getLastTime() {
        return this.lastTime;
    }

    public final int getShared() {
        return this.shared;
    }

    @NotNull
    public final String getSku() {
        return this.sku;
    }

    public int hashCode() {
        return (((((this.sku.hashCode() * 31) + this.device.hashCode()) * 31) + Long.hashCode(this.lastTime)) * 31) + Integer.hashCode(this.shared);
    }

    @NotNull
    public String toString() {
        return "ChartModeRequest(sku=" + this.sku + ", device=" + this.device + ", lastTime=" + this.lastTime + ", shared=" + this.shared + ")";
    }
}