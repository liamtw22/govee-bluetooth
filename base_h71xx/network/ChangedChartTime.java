package com.govee.base_h71xx.network;

import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class ChangedChartTime {
    private final long dataClearTime;
    private final int result;

    public ChangedChartTime(int i2, long j2) {
        this.result = i2;
        this.dataClearTime = j2;
    }

    public static /* synthetic */ ChangedChartTime copy$default(ChangedChartTime changedChartTime, int i2, long j2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = changedChartTime.result;
        }
        if ((i3 & 2) != 0) {
            j2 = changedChartTime.dataClearTime;
        }
        return changedChartTime.copy(i2, j2);
    }

    public final int component1() {
        return this.result;
    }

    public final long component2() {
        return this.dataClearTime;
    }

    @NotNull
    public final ChangedChartTime copy(int i2, long j2) {
        return new ChangedChartTime(i2, j2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChangedChartTime)) {
            return false;
        }
        ChangedChartTime changedChartTime = (ChangedChartTime) obj;
        return this.result == changedChartTime.result && this.dataClearTime == changedChartTime.dataClearTime;
    }

    public final long getDataClearTime() {
        return this.dataClearTime;
    }

    public final int getResult() {
        return this.result;
    }

    public int hashCode() {
        return (Integer.hashCode(this.result) * 31) + Long.hashCode(this.dataClearTime);
    }

    @NotNull
    public String toString() {
        return "ChangedChartTime(result=" + this.result + ", dataClearTime=" + this.dataClearTime + ")";
    }
}