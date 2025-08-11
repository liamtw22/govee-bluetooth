package com.govee.base_h71xx.temp71xx.repository;

import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public interface ITempKV {
    void clearTempInfo(@NotNull String str, @NotNull String str2);

    @Nullable
    ResponseSupportDevice.Device getBindTemp(@NotNull String str, @NotNull String str2);

    boolean getIsFaq(@NotNull String str, @NotNull String str2);

    int getTempHumCali(@NotNull String str, @NotNull String str2);

    int getTempTemCali(@NotNull String str, @NotNull String str2);

    void removeBindTemp(@NotNull String str, @NotNull String str2);

    void saveBindTemp(@NotNull String str, @NotNull String str2, @NotNull ResponseSupportDevice.Device device);

    void saveIsFaq(@NotNull String str, @NotNull String str2, boolean z2);

    void saveTempHumCali(@NotNull String str, @NotNull String str2, int i2);

    void saveTempTemCali(@NotNull String str, @NotNull String str2, int i2);
}