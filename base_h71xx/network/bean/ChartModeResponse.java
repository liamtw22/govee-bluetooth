package com.govee.base_h71xx.network.bean;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class ChartModeResponse {

    @NotNull
    private final String device;

    @NotNull
    private final List<ChartModeData> relDTOList;

    @NotNull
    private final String sku;

    public ChartModeResponse(@NotNull String sku, @NotNull String device, @NotNull List<ChartModeData> relDTOList) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(relDTOList, "relDTOList");
        this.sku = sku;
        this.device = device;
        this.relDTOList = relDTOList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChartModeResponse copy$default(ChartModeResponse chartModeResponse, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = chartModeResponse.sku;
        }
        if ((i2 & 2) != 0) {
            str2 = chartModeResponse.device;
        }
        if ((i2 & 4) != 0) {
            list = chartModeResponse.relDTOList;
        }
        return chartModeResponse.copy(str, str2, list);
    }

    @NotNull
    public final String component1() {
        return this.sku;
    }

    @NotNull
    public final String component2() {
        return this.device;
    }

    @NotNull
    public final List<ChartModeData> component3() {
        return this.relDTOList;
    }

    @NotNull
    public final ChartModeResponse copy(@NotNull String sku, @NotNull String device, @NotNull List<ChartModeData> relDTOList) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(relDTOList, "relDTOList");
        return new ChartModeResponse(sku, device, relDTOList);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChartModeResponse)) {
            return false;
        }
        ChartModeResponse chartModeResponse = (ChartModeResponse) obj;
        return Intrinsics.areEqual(this.sku, chartModeResponse.sku) && Intrinsics.areEqual(this.device, chartModeResponse.device) && Intrinsics.areEqual(this.relDTOList, chartModeResponse.relDTOList);
    }

    @NotNull
    public final String getDevice() {
        return this.device;
    }

    @NotNull
    public final List<ChartModeData> getRelDTOList() {
        return this.relDTOList;
    }

    @NotNull
    public final String getSku() {
        return this.sku;
    }

    public int hashCode() {
        return (((this.sku.hashCode() * 31) + this.device.hashCode()) * 31) + this.relDTOList.hashCode();
    }

    @NotNull
    public String toString() {
        return "ChartModeResponse(sku=" + this.sku + ", device=" + this.device + ", relDTOList=" + this.relDTOList + ")";
    }
}