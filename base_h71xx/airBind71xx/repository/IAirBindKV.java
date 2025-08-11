package com.govee.base_h71xx.airBind71xx.repository;

import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes8.dex */
public interface IAirBindKV {
    void clearBindDeviceInfo(@NotNull String str, @NotNull String str2);

    @Nullable
    ResponseSupportDevice.Device getBindDevice(@NotNull String str, @NotNull String str2);

    void removeBindDevice(@NotNull String str, @NotNull String str2);

    void saveBindDevice(@NotNull String str, @NotNull String str2, @NotNull ResponseSupportDevice.Device device);
}