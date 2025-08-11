package com.govee.base_h71xx.sensorGms;

import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public interface ISensorData {
    @Nullable
    ResponseSupportDevice.Device getLocalBindDeviceInfo(@Nullable String str);

    int getLocalCali(@NotNull String str, @NotNull String str2, boolean z2);

    boolean getMLocalTempUnit();

    void querySupportDeviceInfo();

    void removeLocalBindDeviceInfo();

    void saveBindTemp(@NotNull ResponseSupportDevice.Device device);

    void saveLocalCali(@NotNull String str, @NotNull String str2, boolean z2, boolean z5, int i2);

    void setMLocalTempUnit(boolean z2);
}