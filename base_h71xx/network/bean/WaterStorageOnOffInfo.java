package com.govee.base_h71xx.network.bean;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class WaterStorageOnOffInfo {

    @NotNull
    private final String device;

    @NotNull
    private final String sku;
    private final int waterShortageOnOff;

    public WaterStorageOnOffInfo(@NotNull String sku, @NotNull String device, int i2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        this.sku = sku;
        this.device = device;
        this.waterShortageOnOff = i2;
    }

    public static /* synthetic */ WaterStorageOnOffInfo copy$default(WaterStorageOnOffInfo waterStorageOnOffInfo, String str, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = waterStorageOnOffInfo.sku;
        }
        if ((i3 & 2) != 0) {
            str2 = waterStorageOnOffInfo.device;
        }
        if ((i3 & 4) != 0) {
            i2 = waterStorageOnOffInfo.waterShortageOnOff;
        }
        return waterStorageOnOffInfo.copy(str, str2, i2);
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
        return this.waterShortageOnOff;
    }

    @NotNull
    public final WaterStorageOnOffInfo copy(@NotNull String sku, @NotNull String device, int i2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        return new WaterStorageOnOffInfo(sku, device, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WaterStorageOnOffInfo)) {
            return false;
        }
        WaterStorageOnOffInfo waterStorageOnOffInfo = (WaterStorageOnOffInfo) obj;
        return Intrinsics.areEqual(this.sku, waterStorageOnOffInfo.sku) && Intrinsics.areEqual(this.device, waterStorageOnOffInfo.device) && this.waterShortageOnOff == waterStorageOnOffInfo.waterShortageOnOff;
    }

    @NotNull
    public final String getDevice() {
        return this.device;
    }

    @NotNull
    public final String getSku() {
        return this.sku;
    }

    public final int getWaterShortageOnOff() {
        return this.waterShortageOnOff;
    }

    public int hashCode() {
        return (((this.sku.hashCode() * 31) + this.device.hashCode()) * 31) + Integer.hashCode(this.waterShortageOnOff);
    }

    @NotNull
    public String toString() {
        return "WaterStorageOnOffInfo(sku=" + this.sku + ", device=" + this.device + ", waterShortageOnOff=" + this.waterShortageOnOff + ")";
    }
}