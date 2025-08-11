package com.govee.base_h71xx.network;

import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class TaskTimeRange {
    private final long end;
    private final long start;

    public TaskTimeRange(long j2, long j3) {
        this.start = j2;
        this.end = j3;
    }

    public static /* synthetic */ TaskTimeRange copy$default(TaskTimeRange taskTimeRange, long j2, long j3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = taskTimeRange.start;
        }
        if ((i2 & 2) != 0) {
            j3 = taskTimeRange.end;
        }
        return taskTimeRange.copy(j2, j3);
    }

    public final long component1() {
        return this.start;
    }

    public final long component2() {
        return this.end;
    }

    @NotNull
    public final TaskTimeRange copy(long j2, long j3) {
        return new TaskTimeRange(j2, j3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TaskTimeRange)) {
            return false;
        }
        TaskTimeRange taskTimeRange = (TaskTimeRange) obj;
        return this.start == taskTimeRange.start && this.end == taskTimeRange.end;
    }

    public final long getEnd() {
        return this.end;
    }

    public final long getStart() {
        return this.start;
    }

    public int hashCode() {
        return (Long.hashCode(this.start) * 31) + Long.hashCode(this.end);
    }

    @NotNull
    public String toString() {
        return "TaskTimeRange(start=" + this.start + ", end=" + this.end + ")";
    }
}