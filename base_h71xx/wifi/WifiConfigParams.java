package com.govee.base_h71xx.wifi;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class WifiConfigParams implements Serializable {

    @Nullable
    private final String adjustAcClassName;

    @Nullable
    private final String bleAddress;

    @Nullable
    private final String bleName;

    @Nullable
    private final String device;

    @Nullable
    private final String deviceName;
    private final int goodsType;

    @NotNull
    private final String sku;

    @NotNull
    private final String skuShareVmClassName;

    @Nullable
    private final String versionHard;

    @Nullable
    private final String versionSoft;

    @Nullable
    private final String wifiMac;
    private int wifiPasswordInputLimit;
    private int wifiSsidInputLimit;

    public WifiConfigParams(@NotNull String sku, int i2, @Nullable String str, @NotNull String skuShareVmClassName, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, int i3, int i5, @Nullable String str7, @Nullable String str8) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(skuShareVmClassName, "skuShareVmClassName");
        this.sku = sku;
        this.goodsType = i2;
        this.device = str;
        this.skuShareVmClassName = skuShareVmClassName;
        this.deviceName = str2;
        this.bleAddress = str3;
        this.bleName = str4;
        this.wifiMac = str5;
        this.adjustAcClassName = str6;
        this.wifiSsidInputLimit = i3;
        this.wifiPasswordInputLimit = i5;
        this.versionHard = str7;
        this.versionSoft = str8;
    }

    public static /* synthetic */ WifiConfigParams copy$default(WifiConfigParams wifiConfigParams, String str, int i2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i3, int i5, String str9, String str10, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = wifiConfigParams.sku;
        }
        return wifiConfigParams.copy(str, (i6 & 2) != 0 ? wifiConfigParams.goodsType : i2, (i6 & 4) != 0 ? wifiConfigParams.device : str2, (i6 & 8) != 0 ? wifiConfigParams.skuShareVmClassName : str3, (i6 & 16) != 0 ? wifiConfigParams.deviceName : str4, (i6 & 32) != 0 ? wifiConfigParams.bleAddress : str5, (i6 & 64) != 0 ? wifiConfigParams.bleName : str6, (i6 & 128) != 0 ? wifiConfigParams.wifiMac : str7, (i6 & 256) != 0 ? wifiConfigParams.adjustAcClassName : str8, (i6 & 512) != 0 ? wifiConfigParams.wifiSsidInputLimit : i3, (i6 & 1024) != 0 ? wifiConfigParams.wifiPasswordInputLimit : i5, (i6 & 2048) != 0 ? wifiConfigParams.versionHard : str9, (i6 & 4096) != 0 ? wifiConfigParams.versionSoft : str10);
    }

    @NotNull
    public final String component1() {
        return this.sku;
    }

    public final int component10() {
        return this.wifiSsidInputLimit;
    }

    public final int component11() {
        return this.wifiPasswordInputLimit;
    }

    @Nullable
    public final String component12() {
        return this.versionHard;
    }

    @Nullable
    public final String component13() {
        return this.versionSoft;
    }

    public final int component2() {
        return this.goodsType;
    }

    @Nullable
    public final String component3() {
        return this.device;
    }

    @NotNull
    public final String component4() {
        return this.skuShareVmClassName;
    }

    @Nullable
    public final String component5() {
        return this.deviceName;
    }

    @Nullable
    public final String component6() {
        return this.bleAddress;
    }

    @Nullable
    public final String component7() {
        return this.bleName;
    }

    @Nullable
    public final String component8() {
        return this.wifiMac;
    }

    @Nullable
    public final String component9() {
        return this.adjustAcClassName;
    }

    @NotNull
    public final WifiConfigParams copy(@NotNull String sku, int i2, @Nullable String str, @NotNull String skuShareVmClassName, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, int i3, int i5, @Nullable String str7, @Nullable String str8) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(skuShareVmClassName, "skuShareVmClassName");
        return new WifiConfigParams(sku, i2, str, skuShareVmClassName, str2, str3, str4, str5, str6, i3, i5, str7, str8);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WifiConfigParams)) {
            return false;
        }
        WifiConfigParams wifiConfigParams = (WifiConfigParams) obj;
        return Intrinsics.areEqual(this.sku, wifiConfigParams.sku) && this.goodsType == wifiConfigParams.goodsType && Intrinsics.areEqual(this.device, wifiConfigParams.device) && Intrinsics.areEqual(this.skuShareVmClassName, wifiConfigParams.skuShareVmClassName) && Intrinsics.areEqual(this.deviceName, wifiConfigParams.deviceName) && Intrinsics.areEqual(this.bleAddress, wifiConfigParams.bleAddress) && Intrinsics.areEqual(this.bleName, wifiConfigParams.bleName) && Intrinsics.areEqual(this.wifiMac, wifiConfigParams.wifiMac) && Intrinsics.areEqual(this.adjustAcClassName, wifiConfigParams.adjustAcClassName) && this.wifiSsidInputLimit == wifiConfigParams.wifiSsidInputLimit && this.wifiPasswordInputLimit == wifiConfigParams.wifiPasswordInputLimit && Intrinsics.areEqual(this.versionHard, wifiConfigParams.versionHard) && Intrinsics.areEqual(this.versionSoft, wifiConfigParams.versionSoft);
    }

    @Nullable
    public final String getAdjustAcClassName() {
        return this.adjustAcClassName;
    }

    @Nullable
    public final String getBleAddress() {
        return this.bleAddress;
    }

    @Nullable
    public final String getBleName() {
        return this.bleName;
    }

    @Nullable
    public final String getDevice() {
        return this.device;
    }

    @Nullable
    public final String getDeviceName() {
        return this.deviceName;
    }

    public final int getGoodsType() {
        return this.goodsType;
    }

    @NotNull
    public final String getSku() {
        return this.sku;
    }

    @NotNull
    public final String getSkuShareVmClassName() {
        return this.skuShareVmClassName;
    }

    @Nullable
    public final String getVersionHard() {
        return this.versionHard;
    }

    @Nullable
    public final String getVersionSoft() {
        return this.versionSoft;
    }

    @Nullable
    public final String getWifiMac() {
        return this.wifiMac;
    }

    public final int getWifiPasswordInputLimit() {
        return this.wifiPasswordInputLimit;
    }

    public final int getWifiSsidInputLimit() {
        return this.wifiSsidInputLimit;
    }

    public int hashCode() {
        int iHashCode = ((this.sku.hashCode() * 31) + Integer.hashCode(this.goodsType)) * 31;
        String str = this.device;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.skuShareVmClassName.hashCode()) * 31;
        String str2 = this.deviceName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bleAddress;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bleName;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.wifiMac;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.adjustAcClassName;
        int iHashCode7 = (((((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + Integer.hashCode(this.wifiSsidInputLimit)) * 31) + Integer.hashCode(this.wifiPasswordInputLimit)) * 31;
        String str7 = this.versionHard;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.versionSoft;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public final void setWifiPasswordInputLimit(int i2) {
        this.wifiPasswordInputLimit = i2;
    }

    public final void setWifiSsidInputLimit(int i2) {
        this.wifiSsidInputLimit = i2;
    }

    @NotNull
    public String toString() {
        return "WifiConfigParams(sku=" + this.sku + ", goodsType=" + this.goodsType + ", device=" + this.device + ", skuShareVmClassName=" + this.skuShareVmClassName + ", deviceName=" + this.deviceName + ", bleAddress=" + this.bleAddress + ", bleName=" + this.bleName + ", wifiMac=" + this.wifiMac + ", adjustAcClassName=" + this.adjustAcClassName + ", wifiSsidInputLimit=" + this.wifiSsidInputLimit + ", wifiPasswordInputLimit=" + this.wifiPasswordInputLimit + ", versionHard=" + this.versionHard + ", versionSoft=" + this.versionSoft + ")";
    }

    public /* synthetic */ WifiConfigParams(String str, int i2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i3, int i5, String str9, String str10, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, str3, str4, str5, str6, (i6 & 128) != 0 ? null : str7, str8, (i6 & 512) != 0 ? 31 : i3, (i6 & 1024) != 0 ? 31 : i5, str9, (i6 & 4096) != 0 ? null : str10);
    }
}