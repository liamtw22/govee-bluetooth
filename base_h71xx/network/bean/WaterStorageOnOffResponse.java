package com.govee.base_h71xx.network.bean;

import androidx.annotation.Keep;
import com.govee.mvvm.network.BaseResponse;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class WaterStorageOnOffResponse extends BaseResponse<String> {

    @NotNull
    private final String device;

    @NotNull
    private final String deviceName;

    @Nullable
    private final String message;

    @NotNull
    private final String settings;

    @NotNull
    private final String sku;
    private final int status;

    @NotNull
    private final String versionHard;

    @NotNull
    private final String versionSoft;

    public WaterStorageOnOffResponse(int i2, @Nullable String str, @NotNull String settings, @NotNull String device, @NotNull String sku, @NotNull String deviceName, @NotNull String versionSoft, @NotNull String versionHard) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(versionSoft, "versionSoft");
        Intrinsics.checkNotNullParameter(versionHard, "versionHard");
        this.status = i2;
        this.message = str;
        this.settings = settings;
        this.device = device;
        this.sku = sku;
        this.deviceName = deviceName;
        this.versionSoft = versionSoft;
        this.versionHard = versionHard;
    }

    public static /* synthetic */ WaterStorageOnOffResponse copy$default(WaterStorageOnOffResponse waterStorageOnOffResponse, int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = waterStorageOnOffResponse.status;
        }
        if ((i3 & 2) != 0) {
            str = waterStorageOnOffResponse.message;
        }
        if ((i3 & 4) != 0) {
            str2 = waterStorageOnOffResponse.settings;
        }
        if ((i3 & 8) != 0) {
            str3 = waterStorageOnOffResponse.device;
        }
        if ((i3 & 16) != 0) {
            str4 = waterStorageOnOffResponse.sku;
        }
        if ((i3 & 32) != 0) {
            str5 = waterStorageOnOffResponse.deviceName;
        }
        if ((i3 & 64) != 0) {
            str6 = waterStorageOnOffResponse.versionSoft;
        }
        if ((i3 & 128) != 0) {
            str7 = waterStorageOnOffResponse.versionHard;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        return waterStorageOnOffResponse.copy(i2, str, str2, str3, str10, str11, str8, str9);
    }

    public final int component1() {
        return this.status;
    }

    @Nullable
    public final String component2() {
        return this.message;
    }

    @NotNull
    public final String component3() {
        return this.settings;
    }

    @NotNull
    public final String component4() {
        return this.device;
    }

    @NotNull
    public final String component5() {
        return this.sku;
    }

    @NotNull
    public final String component6() {
        return this.deviceName;
    }

    @NotNull
    public final String component7() {
        return this.versionSoft;
    }

    @NotNull
    public final String component8() {
        return this.versionHard;
    }

    @NotNull
    public final WaterStorageOnOffResponse copy(int i2, @Nullable String str, @NotNull String settings, @NotNull String device, @NotNull String sku, @NotNull String deviceName, @NotNull String versionSoft, @NotNull String versionHard) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(versionSoft, "versionSoft");
        Intrinsics.checkNotNullParameter(versionHard, "versionHard");
        return new WaterStorageOnOffResponse(i2, str, settings, device, sku, deviceName, versionSoft, versionHard);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WaterStorageOnOffResponse)) {
            return false;
        }
        WaterStorageOnOffResponse waterStorageOnOffResponse = (WaterStorageOnOffResponse) obj;
        return this.status == waterStorageOnOffResponse.status && Intrinsics.areEqual(this.message, waterStorageOnOffResponse.message) && Intrinsics.areEqual(this.settings, waterStorageOnOffResponse.settings) && Intrinsics.areEqual(this.device, waterStorageOnOffResponse.device) && Intrinsics.areEqual(this.sku, waterStorageOnOffResponse.sku) && Intrinsics.areEqual(this.deviceName, waterStorageOnOffResponse.deviceName) && Intrinsics.areEqual(this.versionSoft, waterStorageOnOffResponse.versionSoft) && Intrinsics.areEqual(this.versionHard, waterStorageOnOffResponse.versionHard);
    }

    @NotNull
    public final String getDevice() {
        return this.device;
    }

    @NotNull
    public final String getDeviceName() {
        return this.deviceName;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @Override // com.govee.mvvm.network.BaseResponse
    public int getRespCode() {
        return this.status;
    }

    @Override // com.govee.mvvm.network.BaseResponse
    @NotNull
    public String getRespMsg() {
        String str = this.message;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getSettings() {
        return this.settings;
    }

    @NotNull
    public final String getSku() {
        return this.sku;
    }

    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final String getVersionHard() {
        return this.versionHard;
    }

    @NotNull
    public final String getVersionSoft() {
        return this.versionSoft;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.status) * 31;
        String str = this.message;
        return ((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.settings.hashCode()) * 31) + this.device.hashCode()) * 31) + this.sku.hashCode()) * 31) + this.deviceName.hashCode()) * 31) + this.versionSoft.hashCode()) * 31) + this.versionHard.hashCode();
    }

    @Override // com.govee.mvvm.network.BaseResponse
    public boolean isSuccess() {
        return this.status == 200;
    }

    @NotNull
    public String toString() {
        return "WaterStorageOnOffResponse(status=" + this.status + ", message=" + this.message + ", settings=" + this.settings + ", device=" + this.device + ", sku=" + this.sku + ", deviceName=" + this.deviceName + ", versionSoft=" + this.versionSoft + ", versionHard=" + this.versionHard + ")";
    }

    @Override // com.govee.mvvm.network.BaseResponse
    @NotNull
    public String getRespData() {
        return this.settings;
    }
}