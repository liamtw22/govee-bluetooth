package com.govee.base_h71xx.chart_v2;

import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public interface IDbBehavior {
    void parseSegmentedData(long j2, long j3, int i2, @NotNull byte[] bArr);

    @Nullable
    Object rangeChart(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super ChartTimeList> continuation);
}