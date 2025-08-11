package com.govee.base_h71xx.sku_base.chart.viewmodel;

import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public interface IChartComm {
    boolean inDataComm();

    boolean isChartData(@Nullable String str, @Nullable String str2, @Nullable byte[] bArr);

    boolean isSelfComm(@Nullable String str, @Nullable String str2, @Nullable byte[] bArr);

    int parsePriority();

    void release();
}