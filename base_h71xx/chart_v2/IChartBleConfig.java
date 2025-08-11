package com.govee.base_h71xx.chart_v2;

import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public interface IChartBleConfig {

    public static final class DefaultImpls {
        public static long readIntervalOvertimeMillis(@NotNull IChartBleConfig iChartBleConfig) {
            return 10000L;
        }
    }

    @NotNull
    UUID getCharacteristicUUID();

    @NotNull
    UUID getServiceUUID();

    boolean isChartData(@Nullable String str, @Nullable String str2, @Nullable byte[] bArr);

    boolean isSelfComm(@Nullable String str, @Nullable String str2, @Nullable byte[] bArr);

    long readIntervalOvertimeMillis();
}