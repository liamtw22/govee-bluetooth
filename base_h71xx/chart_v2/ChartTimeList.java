package com.govee.base_h71xx.chart_v2;

import com.govee.base2home.util.TimeFormatM;
import com.govee.base2kt.utils.TimeUtils;
import com.govee.base2newth.chart.TimeUtil;
import com.govee.db.table.H71xxModeChartTable;
import com.ihoment.base2app.infra.SafeLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nChartTimeList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChartTimeList.kt\ncom/govee/base_h71xx/chart_v2/ChartTimeList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,201:1\n1869#2,2:202\n1878#2,3:204\n*S KotlinDebug\n*F\n+ 1 ChartTimeList.kt\ncom/govee/base_h71xx/chart_v2/ChartTimeList\n*L\n24#1:202,2\n53#1:204,3\n*E\n"})
/* loaded from: classes9.dex */
public final class ChartTimeList {

    /* renamed from: c, reason: collision with root package name */
    private int f76890c;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f76888a = "ChartTimeSet";

    /* renamed from: b, reason: collision with root package name */
    private final long f76889b = 60000;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final List<TimeRange> f76891d = new ArrayList();

    public final void a(@Nullable List<H71xxModeChartTable> list, long j2, int i2) {
        long j3;
        long j5;
        long j6;
        int i3 = 0;
        this.f76890c = 0;
        this.f76891d.clear();
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f76889b;
        long jMax = Math.max(jCurrentTimeMillis - TimeUtil.getMills(i2), j2);
        if (list == null || list.isEmpty()) {
            long j7 = 1000;
            TimeRange timeRange = new TimeRange(jMax / j7, jCurrentTimeMillis / j7);
            this.f76891d.add(0, timeRange);
            this.f76890c += timeRange.b();
            return;
        }
        Iterator<H71xxModeChartTable> it2 = list.iterator();
        long j8 = 0;
        while (it2.hasNext()) {
            long jQ = it2.next().q();
            if (i3 == 0) {
                j5 = 0;
                j3 = jQ;
                long j9 = 1000;
                TimeRange timeRange2 = new TimeRange((this.f76889b + jQ) / j9, jCurrentTimeMillis / j9);
                this.f76891d.add(i3, timeRange2);
                this.f76890c += timeRange2.b();
                i3++;
            } else {
                j3 = jQ;
                j5 = 0;
            }
            if (j8 == j5) {
                j8 = j3;
            } else {
                long j10 = j8 - j3;
                long j11 = this.f76889b;
                if (j10 > 4 * j11) {
                    j6 = jCurrentTimeMillis;
                    long j12 = 1000;
                    TimeRange timeRange3 = new TimeRange((j3 + j11) / j12, (j8 - j11) / j12);
                    this.f76891d.add(i3, timeRange3);
                    int iB = this.f76890c + timeRange3.b();
                    this.f76890c = iB;
                    i3++;
                    SafeLog.Companion.i(this.f76888a, "time: " + timeRange3 + ", waitingDataSize: " + iB);
                } else {
                    j6 = jCurrentTimeMillis;
                }
                j8 = j3;
                jCurrentTimeMillis = j6;
            }
        }
        long j13 = j8 - jMax;
        long j14 = this.f76889b;
        if (j13 > 4 * j14) {
            long j15 = 1000;
            TimeRange timeRange4 = new TimeRange(jMax / j15, (j8 - j14) / j15);
            this.f76891d.add(i3, timeRange4);
            this.f76890c += timeRange4.b();
        }
        SafeLog.Companion companion = SafeLog.Companion;
        companion.i(this.f76888a, "DataTimeSet = " + this.f76891d);
        companion.i(this.f76888a, "waitingDataSize = " + this.f76890c);
    }

    public final void b(long j2) {
        this.f76891d.clear();
        long j3 = 1000;
        long jCurrentTimeMillis = System.currentTimeMillis() / j3;
        this.f76891d.add(new TimeRange(j2, System.currentTimeMillis() / j3));
        this.f76890c = (int) (((jCurrentTimeMillis - j2) / 60) + 1);
    }

    public final void c(long j2) {
        long j3;
        long jI = TimeUtils.f35544a.i(System.currentTimeMillis());
        long j5 = (jI - j2) / 3600;
        long j6 = 720;
        int i2 = (int) (j5 / j6);
        int i3 = 1;
        if (1 <= i2) {
            while (true) {
                j3 = 2592000 + j2;
                this.f76891d.add(new TimeRange(j2, j3));
                if (i3 == i2) {
                    break;
                }
                i3++;
                j2 = j3;
            }
            j2 = j3;
        }
        if (((int) (j5 % j6)) != 0) {
            this.f76891d.add(new TimeRange(j2, jI));
        }
        this.f76890c = (int) j5;
    }

    public final void d(@NotNull List<Long> timeList) {
        Intrinsics.checkNotNullParameter(timeList, "timeList");
        if (timeList.size() < 2) {
            return;
        }
        this.f76891d.clear();
        this.f76891d.add(new TimeRange(timeList.get(1).longValue(), timeList.get(0).longValue()));
        this.f76891d.add(new TimeRange(timeList.get(0).longValue(), System.currentTimeMillis() / 1000));
        this.f76890c = this.f76891d.size();
    }

    @Nullable
    public final TimeRange e() {
        if (this.f76891d.isEmpty()) {
            return null;
        }
        TimeRange timeRangeRemove = this.f76891d.remove(0);
        SafeLog.Companion.i(this.f76888a, "time period: " + timeRangeRemove.d());
        return timeRangeRemove;
    }

    @NotNull
    public final TimeRange f() {
        TimeRange timeRange = new TimeRange(0L, 0L);
        int i2 = 0;
        for (Object obj : this.f76891d) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TimeRange timeRange2 = (TimeRange) obj;
            if (i2 == 0) {
                timeRange.f(timeRange2.c());
                timeRange.e(timeRange2.a());
            } else {
                timeRange.f(Math.min(timeRange.c(), timeRange2.c()));
                timeRange.e(Math.max(timeRange.a(), timeRange2.a()));
            }
            i2 = i3;
        }
        return timeRange;
    }

    public final int g() {
        return this.f76890c;
    }

    public final boolean h() {
        return !this.f76891d.isEmpty();
    }

    @NotNull
    public final String i() {
        StringBuffer stringBuffer = new StringBuffer();
        for (TimeRange timeRange : this.f76891d) {
            stringBuffer.append("  [");
            stringBuffer.append("startSecondTime:" + timeRange.c() + " " + TimeFormatM.getInstance().r(timeRange.c() * 1000));
            stringBuffer.append(" - endSecondTime:" + timeRange.a() + " " + TimeFormatM.getInstance().r(timeRange.a() * 1000));
            stringBuffer.append("]  ");
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void j(int i2) {
        this.f76890c = i2;
    }

    @NotNull
    public String toString() {
        return "dataSize: " + this.f76890c + ", " + this.f76891d;
    }
}