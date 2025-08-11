package com.govee.base_h71xx.utils;

import com.govee.base2home.analytics.AnalyticsRecorder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class RecordUtilsKt {
    public static final void record(@NotNull String eventKey, @NotNull String paramKey, @NotNull String paramValue) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        Intrinsics.checkNotNullParameter(paramKey, "paramKey");
        Intrinsics.checkNotNullParameter(paramValue, "paramValue");
        AnalyticsRecorder.getInstance().f(eventKey, paramKey, paramValue);
    }

    public static /* synthetic */ void record$default(String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "use_count";
        }
        record(str, str2, str3);
    }

    public static final void recordUseCount(@NotNull String paramKey, @NotNull String paramValue) {
        Intrinsics.checkNotNullParameter(paramKey, "paramKey");
        Intrinsics.checkNotNullParameter(paramValue, "paramValue");
        record("use_count", paramKey, paramValue);
    }
}