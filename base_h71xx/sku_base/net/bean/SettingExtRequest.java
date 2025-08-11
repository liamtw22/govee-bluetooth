package com.govee.base_h71xx.sku_base.net.bean;

import com.ihoment.base2app.network.BaseRequest;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class SettingExtRequest extends BaseRequest {

    @NotNull
    private String device;
    private int dumpOnOff;

    @NotNull
    private String sku;
    private int thermometerUnit;
    private int waterFull;

    public /* synthetic */ SettingExtRequest(String str, String str2, String str3, int i2, int i3, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i6 & 8) != 0 ? 1 : i2, (i6 & 16) != 0 ? 1 : i3, (i6 & 32) != 0 ? 0 : i5);
    }

    @NotNull
    public final String getDevice() {
        return this.device;
    }

    public final int getDumpOnOff() {
        return this.dumpOnOff;
    }

    @NotNull
    public final String getSku() {
        return this.sku;
    }

    public final int getThermometerUnit() {
        return this.thermometerUnit;
    }

    public final int getWaterFull() {
        return this.waterFull;
    }

    public final void setDevice(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.device = str;
    }

    public final void setDumpOnOff(int i2) {
        this.dumpOnOff = i2;
    }

    public final void setSku(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sku = str;
    }

    public final void setThermometerUnit(int i2) {
        this.thermometerUnit = i2;
    }

    public final void setWaterFull(int i2) {
        this.waterFull = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingExtRequest(@Nullable String str, @NotNull String sku, @NotNull String device, int i2, int i3, int i5) {
        super(str);
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        this.sku = sku;
        this.device = device;
        this.dumpOnOff = i2;
        this.waterFull = i3;
        this.thermometerUnit = i5;
    }
}