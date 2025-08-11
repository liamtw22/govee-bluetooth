package com.govee.base_h71xx.network;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class ChartTaskResp {
    private final long dataClearTime;

    @Nullable
    private final List<Integer> taskIds;

    public ChartTaskResp(@Nullable List<Integer> list, long j2) {
        this.taskIds = list;
        this.dataClearTime = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChartTaskResp copy$default(ChartTaskResp chartTaskResp, List list, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = chartTaskResp.taskIds;
        }
        if ((i2 & 2) != 0) {
            j2 = chartTaskResp.dataClearTime;
        }
        return chartTaskResp.copy(list, j2);
    }

    @Nullable
    public final List<Integer> component1() {
        return this.taskIds;
    }

    public final long component2() {
        return this.dataClearTime;
    }

    @NotNull
    public final ChartTaskResp copy(@Nullable List<Integer> list, long j2) {
        return new ChartTaskResp(list, j2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChartTaskResp)) {
            return false;
        }
        ChartTaskResp chartTaskResp = (ChartTaskResp) obj;
        return Intrinsics.areEqual(this.taskIds, chartTaskResp.taskIds) && this.dataClearTime == chartTaskResp.dataClearTime;
    }

    public final long getDataClearTime() {
        return this.dataClearTime;
    }

    @Nullable
    public final List<Integer> getTaskIds() {
        return this.taskIds;
    }

    public int hashCode() {
        List<Integer> list = this.taskIds;
        return ((list == null ? 0 : list.hashCode()) * 31) + Long.hashCode(this.dataClearTime);
    }

    @NotNull
    public String toString() {
        return "ChartTaskResp(taskIds=" + this.taskIds + ", dataClearTime=" + this.dataClearTime + ")";
    }
}