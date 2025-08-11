package com.govee.base_h71xx.sku_base.chart;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.govee.base2home.util.TimeFormatM;
import com.govee.base2newth.chart.BleUtil;
import com.govee.base2newth.chart.IntervalType;
import com.govee.base2newth.chart.LineInterval;
import com.govee.base2newth.chart.TimeLine;
import com.govee.base2newth.chart.TimeUtil;
import com.govee.base_h71xx.base.utils.KtExKt;
import com.govee.home.R2;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nTimeIntervalLines.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeIntervalLines.kt\ncom/govee/base_h71xx/sku_base/chart/TimeIntervalLines\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,524:1\n18#2,4:525\n*S KotlinDebug\n*F\n+ 1 TimeIntervalLines.kt\ncom/govee/base_h71xx/sku_base/chart/TimeIntervalLines\n*L\n253#1:525,4\n*E\n"})
/* loaded from: classes9.dex */
public final class TimeIntervalLines {

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public static final Companion f78847m = new Companion(null);

    /* renamed from: n, reason: collision with root package name */
    private static final String f78848n = TimeIntervalLines.class.getSimpleName();

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    private static final SparseArray<LineInterval> f78849o = new SparseArray<>();

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    private static final SparseIntArray f78850p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    private static final SparseIntArray f78851q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    private static final List<IntervalType> f78852r;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private IntervalType f78853a;

    /* renamed from: b, reason: collision with root package name */
    private long f78854b;

    /* renamed from: c, reason: collision with root package name */
    private long f78855c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f78856d;

    /* renamed from: e, reason: collision with root package name */
    private int f78857e;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private int f78858g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f78859h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f78860i;

    /* renamed from: j, reason: collision with root package name */
    private long f78861j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    private final TimeLineComparator f78862k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    private final CopyOnWriteArrayList<TimeLine> f78863l;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private static final class TimeLineComparator implements Comparator<TimeLine> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(@Nullable TimeLine timeLine, @Nullable TimeLine timeLine2) {
            return Intrinsics.compare(timeLine != null ? timeLine.a() : 0L, timeLine2 != null ? timeLine2.a() : 0L);
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f78850p = sparseIntArray;
        f78851q = new SparseIntArray();
        ArrayList arrayList = new ArrayList();
        f78852r = arrayList;
        IntervalType intervalType = IntervalType.hour_15_min;
        sparseIntArray.put(intervalType.ordinal(), 15);
        sparseIntArray.put(IntervalType.hour_30_min.ordinal(), 30);
        sparseIntArray.put(IntervalType.hour_1_hour.ordinal(), 60);
        sparseIntArray.put(IntervalType.hour_2_hour.ordinal(), 120);
        sparseIntArray.put(IntervalType.hour_4_hour.ordinal(), 240);
        IntervalType intervalType2 = IntervalType.day_8_hour;
        sparseIntArray.put(intervalType2.ordinal(), 480);
        IntervalType intervalType3 = IntervalType.week_1_day;
        sparseIntArray.put(intervalType3.ordinal(), 1440);
        sparseIntArray.put(IntervalType.week_2_day.ordinal(), 2880);
        IntervalType intervalType4 = IntervalType.month_7_day;
        sparseIntArray.put(intervalType4.ordinal(), R2.dimen.Ay);
        sparseIntArray.put(IntervalType.month_15_day.ordinal(), R2.id.fu1);
        IntervalType intervalType5 = IntervalType.year_1_month;
        sparseIntArray.put(intervalType5.ordinal(), 43200);
        arrayList.add(intervalType);
        arrayList.add(intervalType2);
        arrayList.add(intervalType3);
        arrayList.add(intervalType4);
        arrayList.add(intervalType5);
    }

    public TimeIntervalLines(@NotNull IntervalType mIntervalType) {
        Intrinsics.checkNotNullParameter(mIntervalType, "mIntervalType");
        this.f78853a = mIntervalType;
        this.f78862k = new TimeLineComparator();
        this.f78863l = new CopyOnWriteArrayList<>();
    }

    private final void a(List<TimeLine> list, IntervalType intervalType, int i2, float f, long j2, int i3) {
        if (IntervalType.month_15_day == intervalType) {
            while (i3 >= 0) {
                long preMonthTimeStampBy15Days = TimeUtil.getPreMonthTimeStampBy15Days(j2);
                int timeStamp = (int) (BleUtil.getTimeStamp(j2 - preMonthTimeStampBy15Days) * f);
                if (timeStamp <= 0) {
                    LogInfra.Log.e(f78848n, "intervalType" + intervalType + " ; difX = " + timeStamp);
                    return;
                }
                i3 -= timeStamp;
                if (i3 < 0) {
                    return;
                }
                list.add(new TimeLine(preMonthTimeStampBy15Days, i3));
                j2 = preMonthTimeStampBy15Days;
            }
            return;
        }
        if (IntervalType.year_1_month != intervalType) {
            while (i3 >= 0) {
                j2 -= BleUtil.getValidTimeStamp(i2);
                int i5 = (int) (i2 * f);
                if (i5 <= 0) {
                    LogInfra.Log.e(f78848n, "intervalType" + intervalType + " ; difX = " + i5);
                    return;
                }
                i3 -= i5;
                if (i3 < 0) {
                    return;
                } else {
                    list.add(new TimeLine(j2, i3));
                }
            }
            return;
        }
        while (i3 >= 0) {
            long preMonthTimeStamp = TimeUtil.getPreMonthTimeStamp(j2);
            int timeStamp2 = (int) (BleUtil.getTimeStamp(j2 - preMonthTimeStamp) * f);
            if (timeStamp2 <= 0) {
                LogInfra.Log.e(f78848n, "intervalType" + intervalType + " ; difX = " + timeStamp2);
                return;
            }
            i3 -= timeStamp2;
            if (i3 < 0) {
                return;
            }
            list.add(new TimeLine(preMonthTimeStamp, i3));
            j2 = preMonthTimeStamp;
        }
    }

    private final void b(List<TimeLine> list, IntervalType intervalType, int i2, float f, long j2, int i3) {
        if (IntervalType.month_15_day == intervalType) {
            while (i3 >= 0 && i3 <= this.f78858g) {
                long nextMonthTimeStampBy15Days = TimeUtil.getNextMonthTimeStampBy15Days(j2);
                int timeStamp = (int) (BleUtil.getTimeStamp(nextMonthTimeStampBy15Days - j2) * f);
                if (timeStamp <= 0) {
                    LogInfra.Log.e(f78848n, "intervalType" + intervalType + " ; difX = " + timeStamp);
                    return;
                }
                i3 += timeStamp;
                if (i3 > this.f78858g) {
                    return;
                }
                list.add(new TimeLine(nextMonthTimeStampBy15Days, i3));
                j2 = nextMonthTimeStampBy15Days;
            }
            return;
        }
        if (IntervalType.year_1_month != intervalType) {
            while (i3 >= 0 && i3 <= this.f78858g) {
                j2 += BleUtil.getValidTimeStamp(i2);
                int i5 = (int) (i2 * f);
                if (i5 <= 0) {
                    LogInfra.Log.e(f78848n, "intervalType" + intervalType + " ; difX = " + i5);
                    return;
                }
                i3 += i5;
                if (i3 > this.f78858g) {
                    return;
                } else {
                    list.add(new TimeLine(j2, i3));
                }
            }
            return;
        }
        while (i3 >= 0 && i3 <= this.f78858g) {
            long nextMonthTimeStamp = TimeUtil.getNextMonthTimeStamp(j2);
            int timeStamp2 = (int) (BleUtil.getTimeStamp(nextMonthTimeStamp - j2) * f);
            if (timeStamp2 <= 0) {
                LogInfra.Log.e(f78848n, "intervalType" + intervalType + " ; difX = " + timeStamp2);
                return;
            }
            i3 += timeStamp2;
            if (i3 > this.f78858g) {
                return;
            }
            list.add(new TimeLine(nextMonthTimeStamp, i3));
            j2 = nextMonthTimeStamp;
        }
    }

    private final void l() {
        ArrayList arrayList = new ArrayList();
        long j2 = this.f78861j;
        long nearEndTimeStampLeft = TimeUtil.getNearEndTimeStampLeft(j2, this.f78853a);
        int minutes = TimeUtil.getMinutes(j2 - nearEndTimeStampLeft);
        int iG = g();
        float f = (this.f78857e * 1.0f) / iG;
        int i2 = (int) ((this.f78858g / 2) - (minutes * f));
        arrayList.add(new TimeLine(nearEndTimeStampLeft, i2));
        a(arrayList, this.f78853a, iG, f, nearEndTimeStampLeft, i2);
        b(arrayList, this.f78853a, iG, f, nearEndTimeStampLeft, i2);
        Collections.sort(arrayList, this.f78862k);
        this.f78863l.clear();
        this.f78863l.addAll(arrayList);
    }

    private final void m() {
        ArrayList arrayList = new ArrayList();
        long j2 = this.f78855c;
        long nearEndTimeStampLeft = TimeUtil.getNearEndTimeStampLeft(j2, this.f78853a);
        int minutes = TimeUtil.getMinutes(j2 - nearEndTimeStampLeft);
        int iG = g();
        float f = iG;
        float f3 = (this.f78857e * 1.0f) / f;
        int i2 = (int) (this.f78858g - (minutes * f3));
        arrayList.add(new TimeLine(nearEndTimeStampLeft, i2));
        a(arrayList, this.f78853a, iG, f3, nearEndTimeStampLeft, i2);
        Collections.sort(arrayList, this.f78862k);
        this.f78863l.clear();
        this.f78863l.addAll(arrayList);
        this.f78861j = j2 - TimeUtil.getMillsF((this.f78858g / 2.0f) * ((f * 1.0f) / this.f78857e));
    }

    private final void q() {
        this.f = this.f78857e;
    }

    private final void r(boolean z2) {
        int iB;
        if (z2 && f78852r.contains(this.f78853a)) {
            iB = f78851q.get(this.f78853a.ordinal());
        } else {
            SparseArray<LineInterval> sparseArray = f78849o;
            if (sparseArray.indexOfKey(this.f78853a.ordinal()) < 0) {
                return;
            } else {
                iB = sparseArray.get(this.f78853a.ordinal()).b();
            }
        }
        this.f78857e = iB;
        q();
    }

    private final void s() {
        this.f78857e = f78849o.get(this.f78853a.ordinal()).d();
        q();
    }

    public final void c(int i2) {
        LogInfra.Log.i(f78848n, "movedDistance = " + i2);
        if (this.f78863l.isEmpty()) {
            return;
        }
        this.f78859h = true;
        float fG = (g() * 1.0f) / this.f78857e;
        long millsF = this.f78855c - TimeUtil.getMillsF(i2 * fG);
        this.f78855c = millsF;
        this.f78861j = millsF - TimeUtil.getMillsF((this.f78858g / 2.0f) * fG);
        m();
    }

    public final boolean d(float f) {
        boolean z2 = true;
        this.f78860i = true;
        if (this.f78863l.size() < 1) {
            return true;
        }
        boolean z5 = f < 1.0f;
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = f78848n;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "shrink = " + z5 + " ; scaleTimes = " + f + " mIntervalType:" + this.f78853a.name() + " lines:" + KtExKt.toJson(f78849o));
        }
        LineInterval lineInterval = f78849o.get(this.f78853a.ordinal());
        int iB = lineInterval.b();
        int iD = lineInterval.d();
        int i2 = (int) (this.f * f);
        LogInfra.Log.i(TAG, "maxInterval = " + iB + " ; minInterval = " + iD);
        StringBuilder sb = new StringBuilder();
        sb.append("newInterval = ");
        sb.append(i2);
        LogInfra.Log.i(TAG, sb.toString());
        if (z5) {
            if (i2 <= iD) {
                IntervalType nextType = IntervalType.getNextType(this.f78853a);
                if (nextType != null && nextType.ordinal() >= IntervalType.week_2_day.ordinal()) {
                    nextType = null;
                }
                if (nextType == null) {
                    this.f78857e = iD;
                } else {
                    this.f78853a = nextType;
                    r(false);
                    LogInfra.Log.e(TAG, "need change intervalType = " + this.f78853a);
                }
            } else {
                this.f78857e = i2;
            }
            z2 = false;
        } else {
            if (i2 >= iB) {
                IntervalType preType = IntervalType.getPreType(this.f78853a);
                if (preType == null) {
                    this.f78857e = iB;
                } else {
                    this.f78853a = preType;
                    s();
                    LogInfra.Log.e(TAG, "need change intervalType = " + this.f78853a);
                }
            } else {
                this.f78857e = i2;
            }
            z2 = false;
        }
        l();
        return z2;
    }

    public final void e() {
        LogInfra.Log.i(f78848n, "endMove()");
        this.f78861j = this.f78855c - TimeUtil.getMillsF((this.f78858g / 2.0f) * ((g() * 1.0f) / this.f78857e));
        this.f78859h = false;
        this.f78860i = false;
    }

    public final void f() {
        this.f78855c = this.f78861j + TimeUtil.getMillsF((this.f78858g / 2.0f) * ((g() * 1.0f) / this.f78857e));
        this.f78860i = false;
        this.f78859h = false;
        q();
    }

    public final int g() {
        return f78850p.get(this.f78853a.ordinal());
    }

    @NotNull
    public final IntervalType h() {
        return this.f78853a;
    }

    @NotNull
    public final synchronized List<TimeLine> i() {
        try {
            ArrayList arrayList = new ArrayList();
            if (this.f78855c == 0) {
                return arrayList;
            }
            if (this.f78857e == 0) {
                return arrayList;
            }
            if (!this.f78859h && !this.f78860i) {
                if (this.f78863l.isEmpty()) {
                    m();
                }
                return this.f78863l;
            }
            return this.f78863l;
        } catch (Throwable th) {
            throw th;
        }
    }

    @NotNull
    public final long[] j() {
        long timeStampByMinute;
        long millsF;
        float fG = (g() * 1.0f) / this.f78857e;
        if (this.f78860i) {
            float f = (this.f78858g / 2.0f) * fG;
            timeStampByMinute = BleUtil.getTimeStampByMinute(this.f78861j + TimeUtil.getMillsF(f));
            millsF = this.f78861j - TimeUtil.getMillsF(f);
        } else {
            timeStampByMinute = this.f78855c;
            millsF = timeStampByMinute - TimeUtil.getMillsF(this.f78858g * fG);
        }
        return new long[]{TimeUtil.calibrationTimeByMinutes(millsF), TimeUtil.calibrationTimeByMinutes(timeStampByMinute)};
    }

    public final void k(int i2) {
        if (this.f78856d) {
            return;
        }
        this.f78856d = true;
        this.f78858g = i2;
        SparseArray<LineInterval> sparseArray = f78849o;
        sparseArray.clear();
        IntervalType intervalType = IntervalType.hour_15_min;
        sparseArray.put(intervalType.ordinal(), new LineInterval(i2, 2, 6));
        sparseArray.put(IntervalType.hour_30_min.ordinal(), new LineInterval(i2, 4, 6));
        sparseArray.put(IntervalType.hour_1_hour.ordinal(), new LineInterval(i2, 3, 5));
        sparseArray.put(IntervalType.hour_2_hour.ordinal(), new LineInterval(i2, 3, 5));
        sparseArray.put(IntervalType.hour_4_hour.ordinal(), new LineInterval(i2, 4, 6));
        IntervalType intervalType2 = IntervalType.day_8_hour;
        sparseArray.put(intervalType2.ordinal(), new LineInterval(i2, 3, 6));
        IntervalType intervalType3 = IntervalType.week_1_day;
        sparseArray.put(intervalType3.ordinal(), new LineInterval(i2, 2, 7));
        sparseArray.put(IntervalType.week_2_day.ordinal(), new LineInterval(i2, 4, 7));
        IntervalType intervalType4 = IntervalType.month_7_day;
        sparseArray.put(intervalType4.ordinal(), new LineInterval(i2, 2, 6));
        sparseArray.put(IntervalType.month_15_day.ordinal(), new LineInterval(i2, 3, 6));
        IntervalType intervalType5 = IntervalType.year_1_month;
        sparseArray.put(intervalType5.ordinal(), new LineInterval(i2, 4, 6));
        SparseIntArray sparseIntArray = f78851q;
        sparseIntArray.clear();
        int i3 = i2 / 4;
        sparseIntArray.put(intervalType.ordinal(), i3);
        sparseIntArray.put(intervalType2.ordinal(), i2 / 3);
        sparseIntArray.put(intervalType3.ordinal(), i2 / 7);
        sparseIntArray.put(intervalType4.ordinal(), i3);
        sparseIntArray.put(intervalType5.ordinal(), i2 / 12);
        r(true);
    }

    public final void n(long j2) {
        this.f78855c = BleUtil.getTimeStampByMinute(j2);
        LogInfra.Log.e(f78848n, "endTimeStamp = " + TimeFormatM.getInstance().r(j2));
        if (this.f78855c == 0) {
            return;
        }
        m();
    }

    public final void o(@NotNull IntervalType intervalType) {
        Intrinsics.checkNotNullParameter(intervalType, "intervalType");
        this.f78853a = intervalType;
        if (this.f78856d) {
            r(true);
            this.f78863l.clear();
        }
    }

    public final void p(@NotNull IntervalType intervalType) {
        Intrinsics.checkNotNullParameter(intervalType, "<set-?>");
        this.f78853a = intervalType;
    }
}