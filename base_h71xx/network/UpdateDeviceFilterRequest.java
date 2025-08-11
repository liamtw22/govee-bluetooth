package com.govee.base_h71xx.network;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class UpdateDeviceFilterRequest {

    @NotNull
    private String device;
    private int filterExpireOnOff;

    @NotNull
    private String sku;

    public UpdateDeviceFilterRequest(@NotNull String sku, @NotNull String device, int i2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        this.sku = sku;
        this.device = device;
        this.filterExpireOnOff = i2;
    }

    public static /* synthetic */ UpdateDeviceFilterRequest copy$default(UpdateDeviceFilterRequest updateDeviceFilterRequest, String str, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = updateDeviceFilterRequest.sku;
        }
        if ((i3 & 2) != 0) {
            str2 = updateDeviceFilterRequest.device;
        }
        if ((i3 & 4) != 0) {
            i2 = updateDeviceFilterRequest.filterExpireOnOff;
        }
        return updateDeviceFilterRequest.copy(str, str2, i2);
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
        return this.filterExpireOnOff;
    }

    @NotNull
    public final UpdateDeviceFilterRequest copy(@NotNull String sku, @NotNull String device, int i2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        return new UpdateDeviceFilterRequest(sku, device, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateDeviceFilterRequest)) {
            return false;
        }
        UpdateDeviceFilterRequest updateDeviceFilterRequest = (UpdateDeviceFilterRequest) obj;
        return Intrinsics.areEqual(this.sku, updateDeviceFilterRequest.sku) && Intrinsics.areEqual(this.device, updateDeviceFilterRequest.device) && this.filterExpireOnOff == updateDeviceFilterRequest.filterExpireOnOff;
    }

    @NotNull
    public final String getDevice() {
        return this.device;
    }

    public final int getFilterExpireOnOff() {
        return this.filterExpireOnOff;
    }

    @NotNull
    public final String getSku() {
        return this.sku;
    }

    public int hashCode() {
        return (((this.sku.hashCode() * 31) + this.device.hashCode()) * 31) + Integer.hashCode(this.filterExpireOnOff);
    }

    public final void setDevice(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.device = str;
    }

    public final void setFilterExpireOnOff(int i2) {
        this.filterExpireOnOff = i2;
    }

    public final void setSku(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sku = str;
    }

    @NotNull
    public String toString() {
        return "UpdateDeviceFilterRequest(sku=" + this.sku + ", device=" + this.device + ", filterExpireOnOff=" + this.filterExpireOnOff + ")";
    }
}