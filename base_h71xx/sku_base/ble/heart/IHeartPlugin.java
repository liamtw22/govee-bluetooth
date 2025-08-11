package com.govee.base_h71xx.sku_base.ble.heart;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public interface IHeartPlugin {
    void parseModels(@NotNull byte[] bArr);

    <T> void registerParser(@Nullable HeartParser<T> heartParser);
}