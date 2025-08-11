package com.govee.base_h71xx.network;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class ChartUploadData {

    @NotNull
    private final String datas;

    @NotNull
    private final String device;

    @NotNull
    private final String sku;

    public ChartUploadData(@NotNull String sku, @NotNull String device, @NotNull String datas) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(datas, "datas");
        this.sku = sku;
        this.device = device;
        this.datas = datas;
    }

    public static /* synthetic */ ChartUploadData copy$default(ChartUploadData chartUploadData, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = chartUploadData.sku;
        }
        if ((i2 & 2) != 0) {
            str2 = chartUploadData.device;
        }
        if ((i2 & 4) != 0) {
            str3 = chartUploadData.datas;
        }
        return chartUploadData.copy(str, str2, str3);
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
    public final String component3() {
        return this.datas;
    }

    @NotNull
    public final ChartUploadData copy(@NotNull String sku, @NotNull String device, @NotNull String datas) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(datas, "datas");
        return new ChartUploadData(sku, device, datas);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChartUploadData)) {
            return false;
        }
        ChartUploadData chartUploadData = (ChartUploadData) obj;
        return Intrinsics.areEqual(this.sku, chartUploadData.sku) && Intrinsics.areEqual(this.device, chartUploadData.device) && Intrinsics.areEqual(this.datas, chartUploadData.datas);
    }

    @NotNull
    public final String getDatas() {
        return this.datas;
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
        return (((this.sku.hashCode() * 31) + this.device.hashCode()) * 31) + this.datas.hashCode();
    }

    @NotNull
    public String toString() {
        return "ChartUploadData(sku=" + this.sku + ", device=" + this.device + ", datas=" + this.datas + ")";
    }
}