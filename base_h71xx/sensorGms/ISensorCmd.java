package com.govee.base_h71xx.sensorGms;

import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.temp71xx.model.BindStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public interface ISensorCmd<T> {
    void readBindMacAddress(@Nullable String str);

    void tempUnitChange(boolean z2);

    void updateBindStatus(@NotNull BindStatus bindStatus);

    void updateCaliInfo(boolean z2, boolean z5, int i2);

    void updateThermometerSensorInfo(T t2);

    void writeBindDeviceSuccess(@NotNull ResponseSupportDevice.Device device);
}