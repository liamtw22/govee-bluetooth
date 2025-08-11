package com.govee.base_h71xx.sku_base.air_chart;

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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nTimeIntervalLinesAir.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeIntervalLinesAir.kt\ncom/govee/base_h71xx/sku_base/air_chart/TimeIntervalLinesAir\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,545:1\n18#2,4:546\n18#2,4:550\n18#2,4:554\n32#2,4:558\n*S KotlinDebug\n*F\n+ 1 TimeIntervalLinesAir.kt\ncom/govee/base_h71xx/sku_base/air_chart/TimeIntervalLinesAir\n*L\n77#1:546,4\n259#1:550,4\n422#1:554,4\n509#1:558,4\n*E\n"})
/* loaded from: classes9.dex */
public final class TimeIntervalLinesAir {

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public static final Companion f78490n = new Companion(null);

    /* renamed from: o, reason: collision with root package name */
    private static final String f78491o = TimeIntervalLinesAir.class.getSimpleName();

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    private static final SparseArray<LineInterval> f78492p = new SparseArray<>();

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    private static final SparseIntArray f78493q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    private static final SparseIntArray f78494r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    private static final List<IntervalType> f78495s;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private IntervalType f78496a;

    /* renamed from: b, reason: collision with root package name */
    private long f78497b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f78498c;

    /* renamed from: d, reason: collision with root package name */
    private int f78499d;

    /* renamed from: e, reason: collision with root package name */
    private int f78500e;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private int f78501g;

    /* renamed from: h, reason: collision with root package name */
    private int f78502h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f78503i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f78504j;

    /* renamed from: k, reason: collision with root package name */
    private long f78505k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    private final TimeLineComparator f78506l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    private final List<TimeLine> f78507m;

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
        public int compare(@NotNull TimeLine o1, @NotNull TimeLine o2) {
            Intrinsics.checkNotNullParameter(o1, "o1");
            Intrinsics.checkNotNullParameter(o2, "o2");
            return Intrinsics.compare(o1.a(), o2.a());
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f78493q = sparseIntArray;
        f78494r = new SparseIntArray();
        ArrayList arrayList = new ArrayList();
        f78495s = arrayList;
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

    public TimeIntervalLinesAir(@NotNull IntervalType mIntervalType) {
        Intrinsics.checkNotNullParameter(mIntervalType, "mIntervalType");
        this.f78496a = mIntervalType;
        this.f78506l = new TimeLineComparator();
        this.f78507m = new ArrayList();
    }

    private final void a(List<TimeLine> list, IntervalType intervalType, int i2, float f, long j2, int i3) {
        if (IntervalType.month_15_day == intervalType) {
            while (i3 >= 0) {
                long preMonthTimeStampBy15Days = TimeUtil.getPreMonthTimeStampBy15Days(j2);
                int timeStamp = (int) (BleUtil.getTimeStamp(j2 - preMonthTimeStampBy15Days) * f);
                if (timeStamp <= 0) {
                    LogInfra.Log.e(f78491o, "intervalType" + intervalType + " ; difX = " + timeStamp);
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
                    LogInfra.Log.e(f78491o, "intervalType" + intervalType + " ; difX = " + i5);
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
                LogInfra.Log.e(f78491o, "intervalType" + intervalType + " ; difX = " + timeStamp2);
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
            while (i3 >= 0 && i3 <= this.f) {
                long nextMonthTimeStampBy15Days = TimeUtil.getNextMonthTimeStampBy15Days(j2);
                int timeStamp = (int) (BleUtil.getTimeStamp(nextMonthTimeStampBy15Days - j2) * f);
                if (timeStamp <= 0) {
                    LogInfra.Log.e(f78491o, "intervalType" + intervalType + " ; difX = " + timeStamp);
                    return;
                }
                i3 += timeStamp;
                if (i3 > this.f) {
                    return;
                }
                list.add(new TimeLine(nextMonthTimeStampBy15Days, i3));
                j2 = nextMonthTimeStampBy15Days;
            }
            return;
        }
        if (IntervalType.year_1_month != intervalType) {
            while (i3 >= 0 && i3 <= this.f) {
                j2 += BleUtil.getValidTimeStamp(i2);
                int i5 = (int) (i2 * f);
                if (i5 <= 0) {
                    LogInfra.Log.e(f78491o, "intervalType" + intervalType + " ; difX = " + i5);
                    return;
                }
                i3 += i5;
                if (i3 > this.f) {
                    return;
                } else {
                    list.add(new TimeLine(j2, i3));
                }
            }
            return;
        }
        while (i3 >= 0 && i3 <= this.f) {
            long nextMonthTimeStamp = TimeUtil.getNextMonthTimeStamp(j2);
            int timeStamp2 = (int) (BleUtil.getTimeStamp(nextMonthTimeStamp - j2) * f);
            if (timeStamp2 <= 0) {
                LogInfra.Log.e(f78491o, "intervalType" + intervalType + " ; difX = " + timeStamp2);
                return;
            }
            i3 += timeStamp2;
            if (i3 > this.f) {
                return;
            }
            list.add(new TimeLine(nextMonthTimeStamp, i3));
            j2 = nextMonthTimeStamp;
        }
    }

    private final void l() {
        ArrayList arrayList = new ArrayList();
        long j2 = this.f78505k;
        long nearEndTimeStampLeft = TimeUtil.getNearEndTimeStampLeft(j2, this.f78496a);
        int minutes = TimeUtil.getMinutes(j2 - nearEndTimeStampLeft);
        int iG = g();
        float f = (this.f78499d * 1.0f) / iG;
        int i2 = (int) ((this.f / 2) - (minutes * f));
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = f78491o;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, StringsKt.trimIndent("\n                makeTimeLinesByCenterTimeStamp:" + this.f78496a.name() + "  \n                centerTimeStamp:" + TimeFormatM.getInstance().r(j2) + "\n                referenceTimeStamp:" + TimeFormatM.getInstance().r(nearEndTimeStampLeft) + "\n                difMinutes:" + minutes + "\n                dataIntervalTimeMinute: " + iG + "\n                oneMinutePix: " + f + "\n                referenceX: " + i2 + "\n                interval: " + this.f78499d + "\n            "));
        }
        arrayList.add(new TimeLine(nearEndTimeStampLeft, i2));
        a(arrayList, this.f78496a, iG, f, nearEndTimeStampLeft, i2);
        b(arrayList, this.f78496a, iG, f, nearEndTimeStampLeft, i2);
        this.f78507m.clear();
        this.f78507m.addAll(arrayList);
        Collections.sort(this.f78507m, this.f78506l);
    }

    private final void m() {
        ArrayList arrayList = new ArrayList();
        long j2 = this.f78497b;
        long nearEndTimeStampLeft = TimeUtil.getNearEndTimeStampLeft(j2, this.f78496a);
        int minutes = TimeUtil.getMinutes(j2 - nearEndTimeStampLeft);
        int iG = g();
        float f = iG;
        float f3 = (this.f78499d * 1.0f) / f;
        int i2 = (int) (this.f - (minutes * f3));
        arrayList.add(new TimeLine(nearEndTimeStampLeft, i2));
        a(arrayList, this.f78496a, iG, f3, nearEndTimeStampLeft, i2);
        this.f78507m.clear();
        this.f78507m.addAll(arrayList);
        Collections.sort(this.f78507m, this.f78506l);
        this.f78505k = j2 - TimeUtil.getMillsF((this.f / 2.0f) * ((f * 1.0f) / this.f78499d));
    }

    private final void q() {
        this.f78500e = this.f78499d;
    }

    private final void r(boolean z2) {
        int iB;
        if (z2 && f78495s.contains(this.f78496a)) {
            iB = f78494r.get(this.f78496a.ordinal());
        } else {
            SparseArray<LineInterval> sparseArray = f78492p;
            if (sparseArray.indexOfKey(this.f78496a.ordinal()) < 0) {
                return;
            } else {
                iB = sparseArray.get(this.f78496a.ordinal()).b();
            }
        }
        this.f78499d = iB;
        q();
    }

    private final void s() {
        this.f78499d = f78492p.get(this.f78496a.ordinal()).d();
        q();
    }

    public final void c(int i2) {
        LogInfra.Log.i(f78491o, "movedDistance = " + i2);
        if (this.f78507m.isEmpty()) {
            return;
        }
        this.f78503i = true;
        float fG = (g() * 1.0f) / this.f78499d;
        long millsF = this.f78497b - TimeUtil.getMillsF(i2 * fG);
        this.f78497b = millsF;
        this.f78505k = millsF - TimeUtil.getMillsF((this.f / 2.0f) * fG);
        m();
    }

    public final boolean d(float f) {
        boolean z2 = true;
        this.f78504j = true;
        if (this.f78507m.size() < 1) {
            return true;
        }
        boolean z5 = f < 1.0f;
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = f78491o;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "shrink = " + z5 + " ; scaleTimes = " + f + " mIntervalType:" + this.f78496a.name() + " lines:" + KtExKt.toJson(f78492p));
        }
        LineInterval lineInterval = f78492p.get(this.f78496a.ordinal());
        int iB = lineInterval.b();
        int iD = lineInterval.d();
        int i2 = (int) (this.f78500e * f);
        LogInfra.Log.i(TAG, "maxInterval = " + iB + " ; minInterval = " + iD);
        StringBuilder sb = new StringBuilder();
        sb.append("newInterval = ");
        sb.append(i2);
        LogInfra.Log.i(TAG, sb.toString());
        if (z5) {
            if (i2 <= iD) {
                IntervalType nextType = IntervalType.getNextType(this.f78496a);
                if (nextType != null && nextType.ordinal() >= IntervalType.week_2_day.ordinal()) {
                    nextType = null;
                }
                if (nextType == null) {
                    this.f78499d = iD;
                } else {
                    this.f78496a = nextType;
                    r(false);
                    LogInfra.Log.e(TAG, "need change intervalType = " + this.f78496a);
                }
            } else {
                this.f78499d = i2;
            }
            z2 = false;
        } else {
            if (i2 >= iB) {
                IntervalType preType = IntervalType.getPreType(this.f78496a);
                if (preType == null) {
                    this.f78499d = iB;
                } else {
                    this.f78496a = preType;
                    s();
                    LogInfra.Log.e(TAG, "need change intervalType = " + this.f78496a);
                }
            } else {
                this.f78499d = i2;
            }
            z2 = false;
        }
        l();
        return z2;
    }

    public final void e() {
        LogInfra.Log.i(f78491o, "endMove()");
        this.f78505k = this.f78497b - TimeUtil.getMillsF((this.f / 2.0f) * ((g() * 1.0f) / this.f78499d));
        this.f78503i = false;
        this.f78504j = false;
    }

    public final void f() {
        this.f78497b = this.f78505k + TimeUtil.getMillsF((this.f / 2.0f) * ((g() * 1.0f) / this.f78499d));
        this.f78504j = false;
        this.f78503i = false;
        q();
    }

    public final int g() {
        return f78493q.get(this.f78496a.ordinal());
    }

    @NotNull
    public final IntervalType h() {
        return this.f78496a;
    }

    @NotNull
    public final synchronized List<TimeLine> i() {
        try {
            ArrayList arrayList = new ArrayList();
            if (this.f78497b == 0) {
                return arrayList;
            }
            if (this.f78499d == 0) {
                return arrayList;
            }
            if (!this.f78503i && !this.f78504j) {
                if (this.f78507m.isEmpty()) {
                    m();
                }
                return this.f78507m;
            }
            return this.f78507m;
        } catch (Throwable th) {
            throw th;
        }
    }

    @NotNull
    public final long[] j() {
        long timeStampByMinute;
        long millsF;
        int iG = g();
        float f = (iG * 1.0f) / this.f78499d;
        if (this.f78504j) {
            float f3 = (this.f / 2.0f) * f;
            timeStampByMinute = BleUtil.getTimeStampByMinute(this.f78505k + TimeUtil.getMillsF(f3));
            millsF = this.f78505k - TimeUtil.getMillsF(f3);
        } else {
            float f4 = this.f * f;
            long j2 = this.f78497b;
            long millsF2 = j2 - TimeUtil.getMillsF(f4);
            SafeLog.Companion companion = SafeLog.Companion;
            String TAG = f78491o;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(TAG, StringsKt.trimIndent("\n                   dataIntervalTimeMinute:" + iG + " \n                   difMinutes:" + f4 + " \n                   onePixMinute:" + f + " \n                   charViewWidth:" + this.f + " \n                   startTimeStamp:" + millsF2 + " \n                   endTimeStamp:" + j2 + " \n                "));
            }
            timeStampByMinute = j2;
            millsF = millsF2;
        }
        return new long[]{TimeUtil.calibrationTimeByMinutes(millsF), TimeUtil.calibrationTimeByMinutes(timeStampByMinute)};
    }

    public final void k(int i2, int i3, int i5) {
        if (this.f78498c) {
            return;
        }
        this.f78498c = true;
        this.f = i2;
        this.f78502h = i3;
        this.f78501g = i5;
        SparseArray<LineInterval> sparseArray = f78492p;
        sparseArray.clear();
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = f78491o;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "initIntervalLine charViewWidth:" + i2);
        }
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
        sparseArray.put(intervalType5.ordinal(), new LineInterval(i2, 4, 12));
        SparseIntArray sparseIntArray = f78494r;
        sparseIntArray.clear();
        sparseIntArray.put(intervalType.ordinal(), i2 / 4);
        sparseIntArray.put(intervalType2.ordinal(), i2 / 3);
        sparseIntArray.put(intervalType3.ordinal(), i2 / 7);
        sparseIntArray.put(intervalType4.ordinal(), (i2 * 7) / 30);
        sparseIntArray.put(intervalType5.ordinal(), i2 / 12);
        r(true);
    }

    public final void n(long j2) {
        long timeStampByMinute = BleUtil.getTimeStampByMinute(j2);
        this.f78497b = timeStampByMinute;
        if (timeStampByMinute == 0) {
            return;
        }
        m();
    }

    public final void o(@NotNull IntervalType intervalType) {
        Intrinsics.checkNotNullParameter(intervalType, "intervalType");
        this.f78496a = intervalType;
        if (this.f78498c) {
            r(true);
            this.f78507m.clear();
        }
    }

    public final void p(@NotNull IntervalType intervalType) {
        Intrinsics.checkNotNullParameter(intervalType, "<set-?>");
        this.f78496a = intervalType;
    }
}