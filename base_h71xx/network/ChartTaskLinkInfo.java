package com.govee.base_h71xx.network;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class ChartTaskLinkInfo {

    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final int STATE_COMPLETE = 1;
    public static final int STATE_NO_DATA = 2;
    public static final int STATE_OVERTIME = 3;
    public static final int STATE_PROCESS = 0;

    @Nullable
    private final List<String> links;
    private final int state;
    private final int taskId;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ChartTaskLinkInfo(int i2, int i3, @Nullable List<String> list) {
        this.taskId = i2;
        this.state = i3;
        this.links = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChartTaskLinkInfo copy$default(ChartTaskLinkInfo chartTaskLinkInfo, int i2, int i3, List list, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = chartTaskLinkInfo.taskId;
        }
        if ((i5 & 2) != 0) {
            i3 = chartTaskLinkInfo.state;
        }
        if ((i5 & 4) != 0) {
            list = chartTaskLinkInfo.links;
        }
        return chartTaskLinkInfo.copy(i2, i3, list);
    }

    public final int component1() {
        return this.taskId;
    }

    public final int component2() {
        return this.state;
    }

    @Nullable
    public final List<String> component3() {
        return this.links;
    }

    @NotNull
    public final ChartTaskLinkInfo copy(int i2, int i3, @Nullable List<String> list) {
        return new ChartTaskLinkInfo(i2, i3, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChartTaskLinkInfo)) {
            return false;
        }
        ChartTaskLinkInfo chartTaskLinkInfo = (ChartTaskLinkInfo) obj;
        return this.taskId == chartTaskLinkInfo.taskId && this.state == chartTaskLinkInfo.state && Intrinsics.areEqual(this.links, chartTaskLinkInfo.links);
    }

    @Nullable
    public final List<String> getLinks() {
        return this.links;
    }

    public final int getState() {
        return this.state;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.taskId) * 31) + Integer.hashCode(this.state)) * 31;
        List<String> list = this.links;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "ChartTaskLinkInfo(taskId=" + this.taskId + ", state=" + this.state + ", links=" + this.links + ")";
    }
}