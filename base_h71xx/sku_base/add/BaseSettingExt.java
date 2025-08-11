package com.govee.base_h71xx.sku_base.add;

import androidx.annotation.Keep;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public class BaseSettingExt {
    private int pactCode;
    private int pactType;
    private boolean supportBleBroadV3;

    @Nullable
    private String deviceName = "";

    @Nullable
    private String bleName = "";

    @Nullable
    private String address = "";

    @Nullable
    private String secretCode = "";

    @Nullable
    private String wifiSoftVersion = "";

    @Nullable
    private String wifiHardVersion = "";

    @Nullable
    private String mcuHardVersion = "";

    @Nullable
    private String mcuSoftVersion = "";

    @Nullable
    private String wifiMac = "";

    @Nullable
    public final String getAddress() {
        return this.address;
    }

    @Nullable
    public final String getBleName() {
        return this.bleName;
    }

    @Nullable
    public final String getDeviceName() {
        return this.deviceName;
    }

    @Nullable
    public final String getMcuHardVersion() {
        return this.mcuHardVersion;
    }

    @Nullable
    public final String getMcuSoftVersion() {
        return this.mcuSoftVersion;
    }

    public final int getPactCode() {
        return this.pactCode;
    }

    public final int getPactType() {
        return this.pactType;
    }

    @Nullable
    public final String getSecretCode() {
        return this.secretCode;
    }

    public final boolean getSupportBleBroadV3() {
        return this.supportBleBroadV3;
    }

    @Nullable
    public final String getWifiHardVersion() {
        return this.wifiHardVersion;
    }

    @Nullable
    public final String getWifiMac() {
        return this.wifiMac;
    }

    @Nullable
    public final String getWifiSoftVersion() {
        return this.wifiSoftVersion;
    }

    public final void setAddress(@Nullable String str) {
        this.address = str;
    }

    public final void setBleName(@Nullable String str) {
        this.bleName = str;
    }

    public final void setDeviceName(@Nullable String str) {
        this.deviceName = str;
    }

    public final void setMcuHardVersion(@Nullable String str) {
        this.mcuHardVersion = str;
    }

    public final void setMcuSoftVersion(@Nullable String str) {
        this.mcuSoftVersion = str;
    }

    public final void setPactCode(int i2) {
        this.pactCode = i2;
    }

    public final void setPactType(int i2) {
        this.pactType = i2;
    }

    public final void setSecretCode(@Nullable String str) {
        this.secretCode = str;
    }

    public final void setSupportBleBroadV3(boolean z2) {
        this.supportBleBroadV3 = z2;
    }

    public final void setWifiHardVersion(@Nullable String str) {
        this.wifiHardVersion = str;
    }

    public final void setWifiMac(@Nullable String str) {
        this.wifiMac = str;
    }

    public final void setWifiSoftVersion(@Nullable String str) {
        this.wifiSoftVersion = str;
    }
}