package com.govee.base_h71xx.sku_base.air_chart;

import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.ArrayMap;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.govee.base2home.util.TimeFormatM;
import com.govee.base2newth.chart.BleUtil;
import com.govee.base2newth.chart.IntervalType;
import com.govee.base2newth.chart.Pair4PointMode;
import com.govee.base2newth.chart.ThPoint;
import com.govee.base2newth.chart.TimeLine;
import com.govee.base2newth.chart.TimeUtil;
import com.govee.base2newth.db.TemHum;
import com.govee.base_h71xx.sku_base.chart.H71xxChartCons;
import com.govee.base_h71xx.sku_base.chart.bean.SensorBean;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nChartController4PmMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChartController4PmMode.kt\ncom/govee/base_h71xx/sku_base/air_chart/ChartController4PmMode\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,661:1\n32#2,4:662\n18#2,4:666\n70#2,4:670\n70#2,4:674\n32#2,4:678\n70#2,4:682\n*S KotlinDebug\n*F\n+ 1 ChartController4PmMode.kt\ncom/govee/base_h71xx/sku_base/air_chart/ChartController4PmMode\n*L\n135#1:662,4\n436#1:666,4\n517#1:670,4\n577#1:674,4\n612#1:678,4\n465#1:682,4\n*E\n"})
/* loaded from: classes9.dex */
public final class ChartController4PmMode implements IChart4Pm, IChartOpH7129<SensorBean>, ScaleGestureDetector.OnScaleGestureListener {

    @NotNull
    public static final Companion o1 = new Companion(null);

    @NotNull
    private static final String p1 = "ChartController4Mode";

    /* renamed from: q1, reason: collision with root package name */
    private static final int f78436q1 = 30;

    /* renamed from: r1, reason: collision with root package name */
    private static final int f78437r1 = 50;

    /* renamed from: s1, reason: collision with root package name */
    private static final int f78438s1 = 50;

    /* renamed from: t1, reason: collision with root package name */
    private static final int f78439t1 = 100;
    private static final int u1 = 100;

    /* renamed from: v1, reason: collision with root package name */
    private static final int f78440v1 = 100;

    /* renamed from: w1, reason: collision with root package name */
    private static final int f78441w1 = 60000;

    @NotNull
    private final List<Pair4PointMode> A;

    @Nullable
    private PathPoint[] B;

    @NotNull
    private ArrayMap<Long, SensorBean> G;

    @NotNull
    private final ScaleGestureDetector H;
    private int L;
    private int M;

    @NotNull
    private final Handler N;
    private boolean P;
    private boolean Q;
    private int R;
    private int S;
    private int T;
    private boolean V;
    private boolean V0;

    @Nullable
    private ChartListener W;
    private int X;
    private int Y;
    private int Z;

    /* renamed from: c, reason: collision with root package name */
    private int f78442c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final List<View> f78443d;
    private boolean f;

    /* renamed from: g, reason: collision with root package name */
    private float f78444g;
    private long j1;

    /* renamed from: k0, reason: collision with root package name */
    @Nullable
    private TouchType f78445k0;
    private long k1;
    private long l1;
    private long m1;
    private boolean n1;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    private final Handler f78446p;

    /* renamed from: v, reason: collision with root package name */
    private long f78447v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private final Runnable f78448w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private final Runnable f78449x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    private final SensorBean f78450y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    private final TimeIntervalLinesAir f78451z;

    public interface ChartListener {
        void beScale();

        void timeChange(long j2, long j3, @Nullable IntervalType intervalType);
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private static final class PathPoint {

        /* renamed from: a, reason: collision with root package name */
        @Nullable
        private SensorBean f78452a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        private Pair4PointMode f78453b = new Pair4PointMode(new Point(), 0, 0, 4, null);

        @Nullable
        public final SensorBean a() {
            return this.f78452a;
        }

        @NotNull
        public final Pair4PointMode b() {
            return this.f78453b;
        }

        public final void c(@Nullable SensorBean sensorBean) {
            this.f78452a = sensorBean;
        }

        public final void d(@NotNull Pair4PointMode pair4PointMode) {
            Intrinsics.checkNotNullParameter(pair4PointMode, "<set-?>");
            this.f78453b = pair4PointMode;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    private static final class TouchType {

        /* renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ TouchType[] f78454c;

        /* renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f78455d;
        public static final TouchType POINT_MOVE = new TouchType("POINT_MOVE", 0);
        public static final TouchType CLICK = new TouchType("CLICK", 1);
        public static final TouchType MOVE = new TouchType("MOVE", 2);

        static {
            TouchType[] touchTypeArrC = c();
            f78454c = touchTypeArrC;
            f78455d = EnumEntriesKt.enumEntries(touchTypeArrC);
        }

        private TouchType(String str, int i2) {
        }

        private static final /* synthetic */ TouchType[] c() {
            return new TouchType[]{POINT_MOVE, CLICK, MOVE};
        }

        @NotNull
        public static EnumEntries<TouchType> getEntries() {
            return f78455d;
        }

        public static TouchType valueOf(String str) {
            return (TouchType) Enum.valueOf(TouchType.class, str);
        }

        public static TouchType[] values() {
            return (TouchType[]) f78454c.clone();
        }
    }

    public ChartController4PmMode(@NotNull Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f78442c = i2;
        this.f78443d = new ArrayList();
        this.f78444g = 1.0f;
        final Looper mainLooper = Looper.getMainLooper();
        this.f78446p = new Handler(mainLooper) { // from class: com.govee.base_h71xx.sku_base.air_chart.ChartController4PmMode$handler$1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                if (!this.f78456a.f && 100 == msg.what) {
                    this.f78456a.u();
                }
            }
        };
        this.f78448w = new Runnable() { // from class: com.govee.base_h71xx.sku_base.air_chart.z
            @Override // java.lang.Runnable
            public final void run() {
                ChartController4PmMode.q(this.f78536c);
            }
        };
        this.f78449x = new Runnable() { // from class: com.govee.base_h71xx.sku_base.air_chart.a0
            @Override // java.lang.Runnable
            public final void run() {
                ChartController4PmMode.o(this.f78509c);
            }
        };
        SensorBean sensorBean = new SensorBean();
        sensorBean.setFrom(3);
        sensorBean.setPm25(-1);
        this.f78450y = sensorBean;
        this.f78451z = new TimeIntervalLinesAir(IntervalType.hour_1_hour);
        this.A = new ArrayList();
        this.G = new ArrayMap<>();
        this.H = new ScaleGestureDetector(context, this);
        this.N = new Handler(Looper.getMainLooper());
    }

    private final boolean d(int i2, long j2) {
        int iM = m(j2);
        return iM != -1 && Math.abs(iM - i2) <= 30;
    }

    private final void e() {
        this.f78446p.removeCallbacks(this.f78449x);
        this.f78446p.postDelayed(this.f78449x, 100L);
    }

    private final void f() {
        this.f78446p.removeCallbacks(this.f78448w);
        this.f78446p.postDelayed(this.f78448w, 100L);
    }

    private final void g(int i2) {
        int iMin = Math.min(this.S, Math.max(this.T, i2));
        int i3 = iMin - this.X;
        if (i3 == 0) {
            return;
        }
        this.X = iMin;
        if (i3 < 0) {
            int iG = this.f78451z.g();
            long jCurrentTimeMillis = System.currentTimeMillis() + BleUtil.getValidTimeStamp(iG * 3);
            SafeLog.Companion companion = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(p1, "endTimeStamp:" + this.j1 + " ---------canSeeEndTimeStamp:" + jCurrentTimeMillis + " dataIntervalTimeMinute:" + iG);
            }
            if (this.j1 > jCurrentTimeMillis) {
                return;
            }
        } else {
            if (this.k1 < this.f78447v - 2592000000L) {
                return;
            }
        }
        this.f78451z.c(i3);
        v();
    }

    private final int h(int i2, int i3, int i5) {
        return ((int) (((Math.abs(i2 - i5) * 1.0f) / Math.abs(i2 - i3)) * this.L)) + this.M;
    }

    private final SensorBean j(long j2) {
        if (j2 < this.m1 || j2 > this.l1 || this.G.size() <= 2) {
            return null;
        }
        SensorBean sensorBean = this.G.get(Long.valueOf(((int) (j2 / 60000)) * 60));
        return sensorBean == null ? this.f78450y : sensorBean;
    }

    private final long k(int i2) {
        SensorBean sensorBeanJ;
        long timeStampByMinute = BleUtil.getTimeStampByMinute(this.j1 - TimeUtil.getMillsF(((BleUtil.getTimeStamp(this.j1 - this.k1) * 1.0f) / this.R) * (this.S - Math.min(this.S, Math.max(this.T, i2)))));
        if (timeStampByMinute >= this.k1 && (sensorBeanJ = j(timeStampByMinute)) != null && sensorBeanJ.isValidData()) {
            return timeStampByMinute;
        }
        return -1L;
    }

    private final long l(int i2) {
        int i3;
        int iMin = Math.min(this.S, Math.max(this.T, i2));
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(iMin));
        int i5 = 1;
        while (true) {
            i3 = 0;
            if (i5 >= 31) {
                break;
            }
            int iMax = Math.max(0, iMin - i5);
            if (!arrayList.contains(Integer.valueOf(iMax))) {
                arrayList.add(Integer.valueOf(iMax));
            }
            int iMin2 = Math.min(this.S, iMin + i5);
            if (!arrayList.contains(Integer.valueOf(iMin2))) {
                arrayList.add(Integer.valueOf(iMin2));
            }
            i5++;
        }
        int size = arrayList.size();
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            long jK = k(((Number) obj).intValue());
            if (jK > 0) {
                return jK;
            }
        }
        return -1L;
    }

    private final int m(long j2) {
        long timeStampByMinute = BleUtil.getTimeStampByMinute(j2);
        if (timeStampByMinute < this.k1) {
            return -1;
        }
        if (timeStampByMinute > this.j1) {
            return -1;
        }
        this.f78444g = (this.R * 1.0f) / TimeUtil.getMinutes(r2 - r0);
        return ((int) (this.R - (TimeUtil.getMinutes(this.j1 - timeStampByMinute) * this.f78444g))) + this.T;
    }

    private final void n() {
        Iterator<View> it2 = this.f78443d.iterator();
        while (it2.hasNext()) {
            it2.next().invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(ChartController4PmMode chartController4PmMode) {
        chartController4PmMode.n1 = false;
        if (chartController4PmMode.f) {
            return;
        }
        chartController4PmMode.n();
    }

    private final void p() {
        long[] jArrJ = this.f78451z.j();
        if (jArrJ.length == 0) {
            this.Q = true;
            return;
        }
        this.k1 = jArrJ[0];
        this.j1 = jArrJ[1];
        ChartListener chartListener = this.W;
        if (chartListener != null) {
            Intrinsics.checkNotNull(chartListener);
            chartListener.timeChange(jArrJ[0], jArrJ[1], this.f78451z.h());
        }
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.e(p1, "[notifyTimeChange] mIntervalType:" + this.f78451z.h().name() + " startTimeStamp = " + TimeFormatM.getInstance().r(this.k1) + " ; endTimeStamp = " + TimeFormatM.getInstance().r(this.j1));
        }
        x(jArrJ[0], jArrJ[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(ChartController4PmMode chartController4PmMode) {
        chartController4PmMode.n1 = false;
        if (chartController4PmMode.f) {
            return;
        }
        chartController4PmMode.g(chartController4PmMode.X + 1);
        chartController4PmMode.f78451z.e();
    }

    private final void s(int i2, SensorBean sensorBean) {
        int iH = (sensorBean == null || !sensorBean.isValidData()) ? -1 : h(165, 0, Math.min(155, sensorBean != null ? sensorBean.getPm25() : 0));
        PathPoint pathPoint = new PathPoint();
        pathPoint.c(sensorBean);
        pathPoint.b().f().set(i2, iH);
        pathPoint.b().h(sensorBean != null ? sensorBean.getModeGear() : 0);
        PathPoint[] pathPointArr = this.B;
        Intrinsics.checkNotNull(pathPointArr);
        pathPointArr[i2] = pathPoint;
    }

    private final void t() {
        this.A.clear();
        PathPoint[] pathPointArr = this.B;
        Intrinsics.checkNotNull(pathPointArr);
        for (PathPoint pathPoint : pathPointArr) {
            if (pathPoint != null) {
                this.A.add(pathPoint.b());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u() {
        n();
    }

    private final void v() {
        if (this.f) {
            return;
        }
        p();
    }

    private final void w() {
        PathPoint[] pathPointArr = this.B;
        if (pathPointArr == null) {
            return;
        }
        Intrinsics.checkNotNull(pathPointArr);
        Arrays.fill(pathPointArr, (Object) null);
    }

    private final void x(long j2, long j3) {
        if (this.P) {
            if (this.G.size() <= 2) {
                this.Q = true;
                this.f78446p.removeMessages(100);
                this.f78446p.sendEmptyMessage(100);
                return;
            }
            if (j2 > this.l1 || j3 < this.m1) {
                SafeLog.Companion companion = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.e(p1, StringsKt.trimIndent("\n                    不在时间范围内:\n                        startTimeStamp:" + TimeFormatM.getInstance().r(j2) + "\n                        dataEndTimeStamp:" + TimeFormatM.getInstance().r(this.l1) + "\n                        endTimeStamp:" + TimeFormatM.getInstance().r(j3) + "\n                        dataStartTimeStamp:" + TimeFormatM.getInstance().r(this.m1) + "\n                "));
                }
                this.Q = true;
                this.f78446p.removeMessages(100);
                this.f78446p.sendEmptyMessage(100);
                return;
            }
            int i2 = 0;
            this.Q = false;
            int timeStamp = BleUtil.getTimeStamp(j3 - j2);
            boolean z2 = timeStamp <= this.R;
            LogInfra.Log.i(p1, "canShowAllPoints = " + z2 + "  charViewStartX：" + this.T + "  difTimeStampMinutes：" + timeStamp);
            w();
            long jCalibrationTimeByMinutes = TimeUtil.calibrationTimeByMinutes(j2);
            int i3 = this.T;
            if (z2) {
                this.f78444g = this.R / (timeStamp + 0.0f);
                SafeLog.Companion companion2 = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w("Felix", "updateChar oneMinutePixes:" + this.f78444g);
                }
                while (i3 <= this.S) {
                    s(i3, j(jCalibrationTimeByMinutes));
                    i2++;
                    i3 = ((int) (i2 * this.f78444g)) + this.T;
                    jCalibrationTimeByMinutes += 60000;
                }
            } else {
                while (i3 <= this.S) {
                    s(i3, j(k(i3)));
                    i3++;
                }
            }
            t();
            this.f78446p.removeMessages(100);
            this.f78446p.sendEmptyMessage(100);
        }
    }

    private final boolean y(float f) {
        boolean zD = this.f78451z.d(f);
        v();
        return zD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(ChartController4PmMode chartController4PmMode, ArrayMap arrayMap, long j2, long j3) {
        chartController4PmMode.G = arrayMap;
        chartController4PmMode.V = true;
        chartController4PmMode.m1 = j2;
        chartController4PmMode.l1 = j3;
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            int size = arrayMap.size();
            String strR = !chartController4PmMode.G.isEmpty() ? TimeFormatM.getInstance().r(j2) : null;
            String strR2 = chartController4PmMode.G.isEmpty() ? null : TimeFormatM.getInstance().r(j3);
            LogInfra.Log.e(p1, StringsKt.trimIndent(" updateRealData\n                    dataArrayMap:" + size + "\n                    first = " + strR + "\n                    end = " + strR2 + "\n                    dataStartTimeStamp = " + TimeFormatM.getInstance().r(chartController4PmMode.m1) + "\n                    dataEndTimeStamp = " + TimeFormatM.getInstance().r(chartController4PmMode.l1) + "\n               "));
        }
        chartController4PmMode.f78451z.n(chartController4PmMode.l1);
        chartController4PmMode.f78447v = System.currentTimeMillis();
        chartController4PmMode.v();
    }

    @Override // com.govee.base_h71xx.sku_base.air_chart.IChart4Pm
    public void associatedView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f78443d.add(view);
    }

    @Override // com.govee.base_h71xx.sku_base.air_chart.IChart4Pm
    public boolean dataPrepared() {
        return this.V;
    }

    @Override // com.govee.base_h71xx.sku_base.air_chart.IChartOpH7129
    public void destroy() {
        this.f78446p.removeCallbacksAndMessages(null);
        this.f = true;
        this.f78443d.clear();
        this.A.clear();
    }

    @Override // com.govee.base_h71xx.sku_base.air_chart.IChart4Pm
    @NotNull
    public List<Pair4PointMode> getCurvePathModePoints(@NotNull TemHum.Type chartTemperature) {
        Intrinsics.checkNotNullParameter(chartTemperature, "chartTemperature");
        return this.A;
    }

    @Override // com.govee.base_h71xx.sku_base.air_chart.IChart4Pm
    @NotNull
    public IntervalType getIntervalType() {
        return this.f78451z.h();
    }

    @Override // com.govee.base_h71xx.sku_base.air_chart.IChart4Pm
    public /* bridge */ /* synthetic */ int getModeColor(Integer num) {
        return i(num.intValue());
    }

    @Override // com.govee.base_h71xx.sku_base.air_chart.IChart4Pm
    @NotNull
    public String getModeShow(int i2) {
        return H71xxChartCons.f78777a.f(this.f78442c, i2);
    }

    @Override // com.govee.base_h71xx.sku_base.air_chart.IChart4Pm
    public int getPointInTimeX(long j2) {
        if (j2 < this.m1 || j2 > this.l1 || j2 < this.k1 || j2 > this.j1) {
            return -1;
        }
        return m(j2);
    }

    @Override // com.govee.base_h71xx.sku_base.air_chart.IChart4Pm
    @Nullable
    public ThPoint getPointValue(long j2, @NotNull TemHum.Type chartTemperature) {
        Intrinsics.checkNotNullParameter(chartTemperature, "chartTemperature");
        SensorBean sensorBeanJ = j(BleUtil.getTimeStampByMinute(j2));
        if (sensorBeanJ == null) {
            return null;
        }
        ThPoint thPoint = new ThPoint();
        thPoint.f73989a = sensorBeanJ.getTime();
        thPoint.f73991c = AirChartUtils.f78418a.a(sensorBeanJ.getModeGear());
        if (TemHum.Type.pm25 == chartTemperature) {
            thPoint.f73990b = sensorBeanJ.getPm25();
        }
        return thPoint;
    }

    @Override // com.govee.base_h71xx.sku_base.air_chart.IChart4Pm
    @NotNull
    public List<TimeLine> getTimeLineSet() {
        return this.f78451z.i();
    }

    public int i(int i2) {
        return H71xxChartCons.f78777a.a(this.f78442c, i2);
    }

    @Override // com.govee.base_h71xx.sku_base.air_chart.IChartOpH7129
    public boolean initChartWidth() {
        return this.P;
    }

    @Override // com.govee.base_h71xx.sku_base.air_chart.IChartOpH7129
    public boolean isChartMoving() {
        return this.n1;
    }

    @Override // com.govee.base_h71xx.sku_base.air_chart.IChart4Pm
    public boolean noData() {
        return this.Q;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(@NotNull ScaleGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        return y(detector.getScaleFactor());
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(@NotNull ScaleGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        LogInfra.Log.i(p1, "onScaleBegin()");
        this.f78446p.removeCallbacks(this.f78448w);
        ChartListener chartListener = this.W;
        if (chartListener == null) {
            return true;
        }
        Intrinsics.checkNotNull(chartListener);
        chartListener.beScale();
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(@NotNull ScaleGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        LogInfra.Log.i(p1, "onScaleEnd()");
        this.f78451z.f();
        f();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00b0  */
    @Override // com.govee.base_h71xx.sku_base.air_chart.IChart4Pm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(@org.jetbrains.annotations.NotNull com.govee.base2newth.chart.IChartView r11, @org.jetbrains.annotations.NotNull android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.air_chart.ChartController4PmMode.onTouchEvent(com.govee.base2newth.chart.IChartView, android.view.MotionEvent):boolean");
    }

    public final void r(@Nullable ChartListener chartListener) {
        this.W = chartListener;
    }

    @Override // com.govee.base_h71xx.sku_base.air_chart.IChartOpH7129
    public void setIntervalType(@NotNull IntervalType intervalType) {
        Intrinsics.checkNotNullParameter(intervalType, "intervalType");
        this.f78451z.o(intervalType);
        long j2 = this.j1;
        long j3 = this.l1;
        if (j2 > j3 || j2 < this.m1) {
            this.f78451z.n(j3);
        }
        v();
    }

    @Override // com.govee.base_h71xx.sku_base.air_chart.IChartOpH7129
    public void updateRealData(@NotNull final ArrayMap<Long, SensorBean> dataArrayMap, final long j2, final long j3) {
        Intrinsics.checkNotNullParameter(dataArrayMap, "dataArrayMap");
        this.N.post(new Runnable() { // from class: com.govee.base_h71xx.sku_base.air_chart.b0
            @Override // java.lang.Runnable
            public final void run() {
                ChartController4PmMode.z(this.f78511c, dataArrayMap, j2, j3);
            }
        });
    }

    @Override // com.govee.base_h71xx.sku_base.air_chart.IChart4Pm
    public void initChartWidth(int i2, int i3, int i5, int i6) {
        if (this.P) {
            return;
        }
        this.P = true;
        this.L = i5;
        this.M = i6;
        this.T = i3;
        this.R = i2 - i3;
        this.S = i2;
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(p1, "图表宽度变化，重新填入宽度数值：" + this.R + " effectiveStartX:" + i3);
        }
        this.f78451z.k(this.R, this.T, this.S);
        this.B = new PathPoint[i2 + 1];
    }
}