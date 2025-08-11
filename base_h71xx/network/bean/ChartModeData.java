package com.govee.base_h71xx.network.bean;

import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class ChartModeData {
    private final long beginTime;
    private final int mode;

    public ChartModeData(int i2, long j2) {
        this.mode = i2;
        this.beginTime = j2;
    }

    public static /* synthetic */ ChartModeData copy$default(ChartModeData chartModeData, int i2, long j2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = chartModeData.mode;
        }
        if ((i3 & 2) != 0) {
            j2 = chartModeData.beginTime;
        }
        return chartModeData.copy(i2, j2);
    }

    public final int component1() {
        return this.mode;
    }

    public final long component2() {
        return this.beginTime;
    }

    @NotNull
    public final ChartModeData copy(int i2, long j2) {
        return new ChartModeData(i2, j2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChartModeData)) {
            return false;
        }
        ChartModeData chartModeData = (ChartModeData) obj;
        return this.mode == chartModeData.mode && this.beginTime == chartModeData.beginTime;
    }

    public final long getBeginTime() {
        return this.beginTime;
    }

    public final int getMode() {
        return this.mode;
    }

    public int hashCode() {
        return (Integer.hashCode(this.mode) * 31) + Long.hashCode(this.beginTime);
    }

    @NotNull
    public String toString() {
        return "ChartModeData(mode=" + this.mode + ", beginTime=" + this.beginTime + ")";
    }
}