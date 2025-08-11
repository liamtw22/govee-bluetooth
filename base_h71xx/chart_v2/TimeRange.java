package com.govee.base_h71xx.chart_v2;

import com.govee.base2home.util.TimeFormatM;
import com.govee.base2newth.chart.TimeUtil;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class TimeRange {

    /* renamed from: a, reason: collision with root package name */
    private long f76892a;

    /* renamed from: b, reason: collision with root package name */
    private long f76893b;

    public TimeRange(long j2, long j3) {
        this.f76892a = Math.min(j2, j3);
        this.f76893b = Math.max(j2, j3);
    }

    public final long a() {
        return this.f76893b;
    }

    public final int b() {
        return (TimeUtil.getMinutes(this.f76893b * 1000) - TimeUtil.getMinutes(this.f76892a * 1000)) + 1;
    }

    public final long c() {
        return this.f76892a;
    }

    @NotNull
    public final String d() {
        return TimeFormatM.getInstance().r(this.f76892a * 1000) + "-" + TimeFormatM.getInstance().r(this.f76893b * 1000);
    }

    public final void e(long j2) {
        this.f76893b = j2;
    }

    public final void f(long j2) {
        this.f76892a = j2;
    }

    @NotNull
    public String toString() {
        return "[start: " + this.f76892a + ", end: " + this.f76893b + "]";
    }
}