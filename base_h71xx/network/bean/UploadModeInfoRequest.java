package com.govee.base_h71xx.network.bean;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class UploadModeInfoRequest {

    @NotNull
    private final List<ChartModeData> datas;

    @NotNull
    private final String device;

    @NotNull
    private final String sku;

    public UploadModeInfoRequest(@NotNull String sku, @NotNull String device, @NotNull List<ChartModeData> datas) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(datas, "datas");
        this.sku = sku;
        this.device = device;
        this.datas = datas;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UploadModeInfoRequest copy$default(UploadModeInfoRequest uploadModeInfoRequest, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = uploadModeInfoRequest.sku;
        }
        if ((i2 & 2) != 0) {
            str2 = uploadModeInfoRequest.device;
        }
        if ((i2 & 4) != 0) {
            list = uploadModeInfoRequest.datas;
        }
        return uploadModeInfoRequest.copy(str, str2, list);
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
        return this.datas;
    }

    @NotNull
    public final UploadModeInfoRequest copy(@NotNull String sku, @NotNull String device, @NotNull List<ChartModeData> datas) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(datas, "datas");
        return new UploadModeInfoRequest(sku, device, datas);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UploadModeInfoRequest)) {
            return false;
        }
        UploadModeInfoRequest uploadModeInfoRequest = (UploadModeInfoRequest) obj;
        return Intrinsics.areEqual(this.sku, uploadModeInfoRequest.sku) && Intrinsics.areEqual(this.device, uploadModeInfoRequest.device) && Intrinsics.areEqual(this.datas, uploadModeInfoRequest.datas);
    }

    @NotNull
    public final List<ChartModeData> getDatas() {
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
        return "UploadModeInfoRequest(sku=" + this.sku + ", device=" + this.device + ", datas=" + this.datas + ")";
    }
}