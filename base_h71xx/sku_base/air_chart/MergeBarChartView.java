package com.govee.base_h71xx.sku_base.air_chart;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.Scroller;
import androidx.camera.video.AudioStats;
import com.govee.base2home.util.DisplayUtils;
import com.govee.base2home.util.TimeUtils;
import com.govee.base_h71xx.sku_base.chart.H71xxChartCons;
import com.govee.db.table.H7129ChartViewInfo;
import com.govee.ui.R;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.ResUtil;
import com.zhy.android.percent.support.PercentLayoutHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SuppressLint({"CustomViewStyleable"})
@SourceDebugExtension({"SMAP\nMergeBarChartView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MergeBarChartView.kt\ncom/govee/base_h71xx/sku_base/air_chart/MergeBarChartView\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,699:1\n18#2,4:700\n32#2,4:706\n46#2,4:712\n18#2,4:717\n1869#3,2:704\n1068#3:710\n1869#3:711\n1870#3:716\n*S KotlinDebug\n*F\n+ 1 MergeBarChartView.kt\ncom/govee/base_h71xx/sku_base/air_chart/MergeBarChartView\n*L\n308#1:700,4\n493#1:706,4\n539#1:712,4\n639#1:717,4\n383#1:704,2\n509#1:710\n509#1:711\n509#1:716\n*E\n"})
/* loaded from: classes9.dex */
public final class MergeBarChartView extends View {

    @NotNull
    public static final Companion Q1 = new Companion(null);
    public static final int R1 = 1;
    public static final int S1 = 2;
    private int A;

    @NotNull
    private final TextPaint A1;
    private int B;

    @NotNull
    private final TextPaint B1;

    @NotNull
    private final TextPaint C1;

    @NotNull
    private final TextPaint D1;

    @NotNull
    private final Paint E1;

    @NotNull
    private final Paint F1;
    private int G;

    @NotNull
    private final Paint G1;
    private int H;

    @NotNull
    private final TextPaint H1;

    @NotNull
    private final Paint I1;

    @NotNull
    private final Path J1;

    @NotNull
    private final Path K1;
    private boolean L;

    @NotNull
    private final RectF L1;
    private int M;
    private final float M1;
    private int N;
    private final float N1;
    private float O1;
    private int P;
    private float P1;
    private float Q;
    private float R;

    @NotNull
    private final Lazy S;
    private float T;
    private int V;

    @Nullable
    private VelocityTracker V0;
    private int W;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f78457c;

    /* renamed from: d, reason: collision with root package name */
    private int f78458d;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private int f78459g;

    @NotNull
    private Scroller j1;

    /* renamed from: k0, reason: collision with root package name */
    private float f78460k0;
    private long k1;
    private long l1;
    private float m1;
    private float n1;
    private int o1;

    /* renamed from: p, reason: collision with root package name */
    private int f78461p;
    private int p1;

    /* renamed from: q1, reason: collision with root package name */
    @NotNull
    private List<H7129ChartViewInfo> f78462q1;

    /* renamed from: r1, reason: collision with root package name */
    @NotNull
    private String f78463r1;

    /* renamed from: s1, reason: collision with root package name */
    private float f78464s1;

    /* renamed from: t1, reason: collision with root package name */
    private int f78465t1;
    private int u1;

    /* renamed from: v, reason: collision with root package name */
    private int f78466v;

    /* renamed from: v1, reason: collision with root package name */
    private final float f78467v1;

    /* renamed from: w, reason: collision with root package name */
    private int f78468w;

    /* renamed from: w1, reason: collision with root package name */
    private float f78469w1;

    /* renamed from: x, reason: collision with root package name */
    private int f78470x;
    private int x1;

    /* renamed from: y, reason: collision with root package name */
    private int f78471y;

    @NotNull
    private final TextPaint y1;

    /* renamed from: z, reason: collision with root package name */
    private int f78472z;

    @NotNull
    private final Paint z1;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MergeBarChartView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void c() {
        String str;
        if (this.x1 == 1) {
            this.k1 = 60L;
            str = "60";
        } else {
            this.k1 = 1440L;
            str = "24";
        }
        this.p1 = (int) this.B1.measureText(str);
        post(new Runnable() { // from class: com.govee.base_h71xx.sku_base.air_chart.c0
            @Override // java.lang.Runnable
            public final void run() {
                MergeBarChartView.d(this.f78515c);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(MergeBarChartView mergeBarChartView) {
        int size = (int) (((mergeBarChartView.f78462q1.size() * (mergeBarChartView.B + mergeBarChartView.G)) - ((((mergeBarChartView.getMeasuredWidth() - mergeBarChartView.getPaddingEnd()) - mergeBarChartView.getPaddingStart()) - mergeBarChartView.p1) - mergeBarChartView.f78467v1)) + mergeBarChartView.G);
        mergeBarChartView.W = size;
        if (size < 0) {
            mergeBarChartView.W = 0;
        }
        mergeBarChartView.scrollTo(-mergeBarChartView.W, 0);
        mergeBarChartView.invalidate();
    }

    private final void e() {
        this.y1.setAlpha(255);
        this.C1.setAlpha(255);
    }

    private final void f(Canvas canvas, float f, float f3, float f4, int i2, float f5) {
        float size;
        int i3;
        float f6;
        H7129ChartViewInfo h7129ChartViewInfo;
        H7129ChartViewInfo.SubSection subSection;
        int i5;
        long j2;
        String string;
        String strValueOf;
        float f7;
        float f8;
        H7129ChartViewInfo h7129ChartViewInfo2 = this.f78462q1.get(this.o1);
        if (h7129ChartViewInfo2.i() <= 0) {
            return;
        }
        String strJ = h7129ChartViewInfo2.j(this.x1 == 1);
        Paint.FontMetrics fontMetrics = this.G1.getFontMetrics();
        Paint.FontMetrics fontMetrics2 = this.H1.getFontMetrics();
        float f9 = 2;
        float fMin = (h7129ChartViewInfo2.f().isEmpty() || h7129ChartViewInfo2.f().size() <= 1) ? Math.min(this.G1.measureText(strJ + "  ") + (this.M1 * f9), getMaxBubbleWith()) : getMaxBubbleWith();
        float f10 = fontMetrics.bottom - fontMetrics.top;
        float f11 = fontMetrics2.bottom - fontMetrics2.top;
        float size2 = (this.M1 * f9) + 0.0f + (((h7129ChartViewInfo2.f().size() + 1) / 2) * (f11 + DisplayUtils.dp2px(2))) + f10;
        float fDp2px = f5 - DisplayUtils.dp2px(5);
        if (size2 < fDp2px) {
            size = ((fDp2px - (this.M1 * f9)) - (((h7129ChartViewInfo2.f().size() + 1) / 2) * (f11 + DisplayUtils.dp2px(2)))) - f10;
            size2 = fDp2px;
        } else {
            size = 0.0f;
        }
        float fDp2px2 = size2 + DisplayUtils.dp2px(27);
        float f12 = fMin / f9;
        float f13 = f - f12;
        float fMax = Math.max(f13, f4);
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.f78457c;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            i3 = 1;
            int size3 = h7129ChartViewInfo2.f().size();
            int size4 = (h7129ChartViewInfo2.f().size() + 1) / 2;
            f6 = f12;
            StringBuilder sb = new StringBuilder();
            h7129ChartViewInfo = h7129ChartViewInfo2;
            sb.append("yTop:");
            sb.append(f5);
            sb.append(" centerX:");
            sb.append(f);
            sb.append(" ");
            sb.append(size3);
            sb.append(" rectFStartX:");
            sb.append(fMax);
            sb.append("  lines:");
            sb.append(size4);
            LogInfra.Log.w(str, sb.toString());
        } else {
            f6 = f12;
            h7129ChartViewInfo = h7129ChartViewInfo2;
            i3 = 1;
        }
        float f14 = f + f6;
        float f15 = i2;
        float fMin2 = Math.min(f14, f15);
        if (f13 < f4) {
            f15 = f4 + fMin;
            fMax = f4;
        } else if (f14 > f15) {
            fMax = f15 - fMin;
        } else {
            f15 = fMin2;
        }
        float f16 = fMax + this.M1;
        this.K1.reset();
        this.L1.set(fMax, size, f15, fDp2px2);
        g(this.L1, this.f78469w1, f, fDp2px2, canvas);
        float fDp2px3 = size + this.N1 + f11 + DisplayUtils.dp2px(2);
        int i6 = 0;
        for (H7129ChartViewInfo.SubSection subSection2 : CollectionsKt.sortedWith(h7129ChartViewInfo.f(), new Comparator() { // from class: com.govee.base_h71xx.sku_base.air_chart.MergeBarChartView$drawBubble$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt.compareValues(Long.valueOf(((H7129ChartViewInfo.SubSection) t3).c()), Long.valueOf(((H7129ChartViewInfo.SubSection) t2).c()));
            }
        })) {
            long jC = subSection2.c();
            if (this.x1 == i3 || jC < 60) {
                subSection = subSection2;
                i5 = 8;
                String string2 = ResUtil.getString(R.string.min);
                StringBuilder sb2 = new StringBuilder();
                j2 = jC;
                sb2.append(j2);
                sb2.append(" ");
                sb2.append(string2);
                string = sb2.toString();
            } else {
                long j3 = 60;
                i5 = 8;
                long j5 = jC % j3;
                if (j5 == 0) {
                    string = (jC / j3) + ResUtil.getString(R.string.hour);
                    j2 = jC;
                    subSection = subSection2;
                } else {
                    subSection = subSection2;
                    string = (jC / j3) + ResUtil.getString(R.string.hour) + " " + j5 + ResUtil.getString(R.string.min);
                    j2 = jC;
                }
            }
            float fI = (j2 * 100.0f) / h7129ChartViewInfo.i();
            if (fI % 1.0d == AudioStats.AUDIO_AMPLITUDE_NONE) {
                strValueOf = String.valueOf((int) fI);
            } else {
                StringCompanionObject stringCompanionObject = StringCompanionObject.f142101a;
                strValueOf = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(fI)}, 1));
                Intrinsics.checkNotNullExpressionValue(strValueOf, "format(...)");
            }
            String str2 = H71xxChartCons.f78777a.f(this.u1, subSection.d()) + ":" + string + " " + strValueOf + PercentLayoutHelper.PercentLayoutInfo.BASEMODE.PERCENT;
            SafeLog.Companion companion2 = SafeLog.Companion;
            String str3 = this.f78457c;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                StringBuilder sb3 = new StringBuilder();
                f7 = f16;
                sb3.append("format:");
                sb3.append(strValueOf);
                sb3.append(" timeCz:");
                sb3.append(j2);
                sb3.append(" size:");
                sb3.append(i6 / 2);
                sb3.append("  content:");
                sb3.append(str2);
                LogInfra.Log.v(str3, sb3.toString());
            } else {
                f7 = f16;
            }
            int iDp2px = DisplayUtils.dp2px(i5);
            if (i6 % 2 == 0) {
                float f17 = (i6 / 2) + 1;
                canvas.drawText(str2, f7 + (iDp2px * 2), ((f11 + DisplayUtils.dp2px(2)) * f17) + fDp2px3 + DisplayUtils.dp2px(7), this.H1);
                float fDp2px4 = (f17 * (f11 + DisplayUtils.dp2px(2))) + fDp2px3 + DisplayUtils.dp2px(7);
                this.I1.setColor(subSection.b());
                float f18 = iDp2px;
                float f19 = f7;
                canvas.drawRect(f19, fDp2px4 - f18, f7 + f18, fDp2px4, this.I1);
                f8 = f19;
                i3 = 1;
            } else {
                f8 = f7;
                i3 = 1;
                float f20 = (i6 / 2) + 1;
                canvas.drawText(str2, f8 + (getMaxBubbleWith() / f9) + (iDp2px * 2), ((f11 + DisplayUtils.dp2px(2)) * f20) + fDp2px3 + DisplayUtils.dp2px(7), this.H1);
                float maxBubbleWith = f8 + (getMaxBubbleWith() / f9);
                float fDp2px5 = (f20 * (f11 + DisplayUtils.dp2px(2))) + fDp2px3 + DisplayUtils.dp2px(7);
                this.I1.setColor(subSection.b());
                float f21 = iDp2px;
                canvas.drawRect(maxBubbleWith, fDp2px5 - f21, maxBubbleWith + f21, fDp2px5, this.I1);
            }
            i6++;
            f16 = f8;
        }
        canvas.drawText(strJ, f16, fDp2px3, this.G1);
        canvas.drawText(TimeUtils.convertTimestamp(h7129ChartViewInfo.g()), this.L1.left + DisplayUtils.dp2px(8), this.L1.bottom - DisplayUtils.dp2px(10), this.H1);
    }

    private final void g(RectF rectF, float f, float f3, float f4, Canvas canvas) {
        this.K1.addRoundRect(rectF, f, f, Path.Direction.CCW);
        this.K1.moveTo(f3 - (this.B / 3), f4);
        this.K1.lineTo(f3, DisplayUtils.dp2px(3) + f4);
        this.K1.lineTo(f3 + (this.B / 3), f4);
        this.K1.close();
        canvas.drawPath(this.K1, this.F1);
    }

    private final float getMaxBubbleWith() {
        return ((Number) this.S.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float h(MergeBarChartView mergeBarChartView) {
        return (mergeBarChartView.getResources().getDisplayMetrics().widthPixels * 315.0f) / 365.0f;
    }

    private final void j() {
        VelocityTracker velocityTracker = this.V0;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000);
            this.j1.forceFinished(true);
            this.j1.fling(getScrollX(), 0, (int) velocityTracker.getXVelocity(), 0, -this.W, 0, 0, 0);
            velocityTracker.recycle();
        }
        this.V0 = null;
    }

    public static /* synthetic */ void setChartData$default(MergeBarChartView mergeBarChartView, int i2, List list, int i3, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            i3 = 1;
        }
        mergeBarChartView.i(i2, list, i3);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.j1.computeScrollOffset()) {
            scrollTo(this.j1.getCurrX(), 0);
            postInvalidate();
        }
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(@Nullable MotionEvent motionEvent) {
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.O1 = getX();
            this.P1 = getY();
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            if (Math.abs(getX() - this.O1) < Math.abs(getY() - this.P1)) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final int getMaxOffset() {
        return this.W;
    }

    public final int getOneItemWidth() {
        return this.B + this.G;
    }

    public final void i(int i2, @NotNull List<H7129ChartViewInfo> charInfoList, int i3) {
        Intrinsics.checkNotNullParameter(charInfoList, "charInfoList");
        this.u1 = i2;
        this.f78462q1.clear();
        this.f78462q1.addAll(charInfoList);
        this.o1 = -1;
        this.x1 = i3;
        c();
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas canvas) {
        float f;
        float f3;
        int i2;
        float f4;
        float f5;
        float f6;
        Iterator it2;
        float f7;
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float paddingStart = this.f78467v1 + getPaddingStart() + this.f78458d + this.p1;
        int paddingEnd = measuredWidth - getPaddingEnd();
        int paddingBottom = (measuredHeight - getPaddingBottom()) - this.f78458d;
        int paddingTop = ((measuredHeight - getPaddingTop()) - getPaddingBottom()) - this.f78470x;
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.f78457c;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, "onDraw y:" + getY() + " x:" + getX());
        }
        canvas2.save();
        float f8 = 0.0f;
        canvas2.translate(getScrollX(), 0.0f);
        e();
        int i3 = this.f78465t1;
        this.f78464s1 = paddingTop / i3;
        int i5 = 1;
        if (i3 >= 0) {
            float f9 = 0.0f;
            int i6 = 0;
            while (true) {
                Paint.FontMetricsInt fontMetricsInt = this.B1.getFontMetricsInt();
                int i7 = fontMetricsInt.bottom;
                int i8 = ((i7 - fontMetricsInt.top) / 2) - i7;
                float f10 = i8 + paddingTop;
                f3 = f8;
                float f11 = i6;
                float paddingTop2 = (f10 - (this.f78464s1 * f11)) + getPaddingTop() + this.f78458d;
                if (i6 == 0) {
                    canvas2.drawText("0", (getPaddingStart() + this.p1) - this.B1.measureText("0"), (paddingBottom - this.f78470x) + i8, this.B1);
                    f7 = f9;
                    f = paddingStart;
                    i2 = i5;
                } else {
                    String strValueOf = this.x1 == i5 ? String.valueOf(i6 * 10) : String.valueOf(i6 * 4);
                    String str2 = this.x1 == i5 ? "(min)" : "(h)";
                    float fMeasureText = this.B1.measureText(strValueOf);
                    i2 = i5;
                    float f12 = paddingStart;
                    float paddingBottom2 = (((measuredHeight - getPaddingBottom()) - this.f78470x) - (this.f78464s1 * f11)) + this.f78458d;
                    canvas2.drawText(strValueOf, (getPaddingStart() + this.p1) - fMeasureText, paddingTop2, this.B1);
                    if (this.f78465t1 == i6) {
                        canvas2.drawText(str2, (getPaddingStart() + this.p1) - fMeasureText, (f10 - (this.f78464s1 * (i6 + 1))) + getPaddingTop() + this.f78458d, this.B1);
                    }
                    f7 = paddingBottom2;
                    f = f12;
                    canvas2.drawLine(f, f7, paddingEnd, paddingBottom2, this.y1);
                    if (i6 == this.f78465t1) {
                        canvas.drawLine(f, paddingBottom - this.f78470x, f, f7, this.y1);
                        f7 = f7;
                    }
                }
                if (i6 == i3) {
                    break;
                }
                i6++;
                canvas2 = canvas;
                paddingStart = f;
                f9 = f7;
                f8 = f3;
                i5 = i2;
            }
            f4 = f7;
        } else {
            f = paddingStart;
            f3 = 0.0f;
            i2 = 1;
            f4 = 0.0f;
        }
        int i9 = this.f78470x;
        float f13 = paddingEnd;
        canvas.drawLine(f, paddingBottom - i9, f13, paddingBottom - i9, this.y1);
        float paddingBottom3 = (((measuredHeight - getPaddingBottom()) - this.f78470x) - (this.f78464s1 * this.f78465t1)) + this.f78458d;
        canvas.clipRect((int) f, 0, paddingEnd, paddingBottom);
        this.C1.setAlpha(255);
        this.E1.setColor(this.H);
        Iterator it3 = this.f78462q1.iterator();
        float f14 = f;
        int i10 = 0;
        float f15 = f3;
        float f16 = f15;
        while (it3.hasNext()) {
            int i11 = i10 + 1;
            H7129ChartViewInfo h7129ChartViewInfo = (H7129ChartViewInfo) it3.next();
            float scrollX = f14 + ((this.B + r15) * i10) + this.G + getScrollX();
            float f17 = scrollX + this.B;
            if (f17 <= f14 || scrollX >= f13) {
                f5 = f15;
                f6 = f13;
                it2 = it3;
            } else {
                int i12 = paddingBottom - this.f78470x;
                f6 = f13;
                it2 = it3;
                float f18 = ((i12 - paddingBottom3) * 1.0f) / this.k1;
                Iterator it4 = h7129ChartViewInfo.f().iterator();
                while (it4.hasNext()) {
                    H7129ChartViewInfo.SubSection subSection = (H7129ChartViewInfo.SubSection) it4.next();
                    float f19 = f15;
                    int iB = subSection.b();
                    Iterator it5 = it4;
                    long jC = subSection.c();
                    int iMax = i12 - Math.max(jC == 0 ? 0 : ((int) (jC * f18)) + 1, i2);
                    if (paddingBottom3 > iMax) {
                        iMax = (int) paddingBottom3;
                    }
                    this.J1.reset();
                    this.E1.setColor(iB);
                    this.J1.addRect(scrollX, iMax, f17, i12, Path.Direction.CCW);
                    canvas.drawPath(this.J1, this.E1);
                    i12 = iMax;
                    f15 = f19;
                    it4 = it5;
                    i2 = 1;
                }
                f5 = f15;
                String strH = h7129ChartViewInfo.h();
                float fMeasureText2 = this.C1.measureText(strH);
                int i13 = this.C1.getFontMetricsInt().bottom;
                canvas.drawText(strH, scrollX + ((this.B - fMeasureText2) / 2.0f), (measuredHeight - getPaddingBottom()) - (((i13 - r5.top) / 2) - i13), this.C1);
                if (this.o1 == i10) {
                    f15 = scrollX + (this.B / 2);
                    f16 = i12;
                    i10 = i11;
                    f13 = f6;
                    it3 = it2;
                }
                i2 = 1;
            }
            i10 = i11;
            f13 = f6;
            it3 = it2;
            f15 = f5;
            i2 = 1;
        }
        float f20 = f15;
        if (this.o1 != -1 && f20 != f3 && f16 != f3) {
            f(canvas, f20, f16, f14, paddingEnd, f4);
        }
        canvas.restore();
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action == 0) {
            SafeLog.Companion.i(this.f78457c, "---------------action down: " + event.getY() + ", " + getPaddingTop());
            if (event.getY() < getPaddingTop()) {
                return super.onTouchEvent(event);
            }
            VelocityTracker velocityTracker = this.V0;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
            this.f78460k0 = event.getX();
            this.l1 = System.currentTimeMillis();
            this.m1 = event.getX();
            this.n1 = event.getY();
            return true;
        }
        int i2 = 0;
        if (action == 1) {
            j();
            float fAbs = Math.abs(event.getX() - this.m1);
            float fAbs2 = Math.abs(event.getY() - this.n1);
            if (System.currentTimeMillis() - this.l1 < 200 && fAbs < 20.0f && fAbs2 < 20.0f) {
                float x2 = (event.getX() - getScrollX()) - (((getPaddingStart() + (this.f78458d / 2)) + this.p1) + this.f78467v1);
                Iterator<T> it2 = this.f78462q1.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    int i3 = i2 + 1;
                    it2.next();
                    int iDp2px = ((this.G * i3) + (this.B * i2)) - DisplayUtils.dp2px(10);
                    int iDp2px2 = this.B + iDp2px + DisplayUtils.dp2px(20);
                    if (x2 <= iDp2px || x2 >= iDp2px2) {
                        this.o1 = -1;
                        i2 = i3;
                    } else {
                        this.o1 = i2;
                        SafeLog.Companion companion = SafeLog.Companion;
                        String str = this.f78457c;
                        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                            LogInfra.Log.d(str, "selectBarIndex:" + this.o1);
                        }
                    }
                }
            }
        } else if (action == 2) {
            SafeLog.Companion.i(this.f78457c, "---------------action move");
            if (this.V0 == null) {
                this.V0 = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker2 = this.V0;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(event);
            }
            scrollTo(Math.max(Math.min(0, getScrollX() + ((int) (event.getX() - this.f78460k0))), -this.W), 0);
            this.f78460k0 = event.getX();
        } else if (action == 3) {
            j();
        }
        invalidate();
        return true;
    }

    public final void setMaxOffset(int i2) {
        this.W = i2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MergeBarChartView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MergeBarChartView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MergeBarChartView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f78457c = "BarChartView";
        this.f78458d = DisplayUtils.dp2px(1);
        this.f = -3355444;
        this.f78459g = DisplayUtils.dp2px(12);
        this.f78461p = -16777216;
        this.f78466v = DisplayUtils.dp2px(10);
        this.f78468w = -16777216;
        this.f78470x = DisplayUtils.dp2px(20);
        this.f78471y = DisplayUtils.dp2px(10);
        this.f78472z = -16777216;
        this.A = DisplayUtils.dp2px(15);
        this.B = DisplayUtils.dp2px(30);
        this.G = DisplayUtils.dp2px(5);
        this.H = -16711936;
        this.M = -16777216;
        this.N = DisplayUtils.dp2px(10);
        this.P = -256;
        this.Q = DisplayUtils.sp2px(12.0f);
        this.R = DisplayUtils.sp2px(10.0f);
        this.S = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sku_base.air_chart.d0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(MergeBarChartView.h(this.f78517c));
            }
        });
        this.T = DisplayUtils.dp2px(155.0f);
        this.V = -1;
        this.V0 = VelocityTracker.obtain();
        this.j1 = new Scroller(context);
        this.k1 = 60L;
        this.o1 = -1;
        this.f78462q1 = new ArrayList();
        this.f78463r1 = "";
        this.f78465t1 = 6;
        this.f78467v1 = DisplayUtils.dp2px(8.5f);
        this.f78469w1 = DisplayUtils.dp2px(4.0f);
        this.x1 = 1;
        TextPaint textPaint = new TextPaint();
        this.y1 = textPaint;
        Paint paint = new Paint();
        this.z1 = paint;
        TextPaint textPaint2 = new TextPaint();
        this.A1 = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.B1 = textPaint3;
        TextPaint textPaint4 = new TextPaint();
        this.C1 = textPaint4;
        TextPaint textPaint5 = new TextPaint();
        this.D1 = textPaint5;
        Paint paint2 = new Paint();
        this.E1 = paint2;
        Paint paint3 = new Paint();
        this.F1 = paint3;
        Paint paint4 = new Paint();
        this.G1 = paint4;
        TextPaint textPaint6 = new TextPaint();
        this.H1 = textPaint6;
        this.I1 = new Paint();
        this.J1 = new Path();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.govee.base2newth.R.styleable.BarChartView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f78458d = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.govee.base2newth.R.styleable.BarChartView_axisLineWidth, this.f78458d);
        this.f = typedArrayObtainStyledAttributes.getColor(com.govee.base2newth.R.styleable.BarChartView_axisLineColor, this.f);
        this.f78459g = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.govee.base2newth.R.styleable.BarChartView_axisYTextSize, this.f78459g);
        this.f78461p = typedArrayObtainStyledAttributes.getColor(com.govee.base2newth.R.styleable.BarChartView_axisYTextColor, this.f78461p);
        this.f78466v = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.govee.base2newth.R.styleable.BarChartView_axisXTextSize, this.f78466v);
        this.f78468w = typedArrayObtainStyledAttributes.getColor(com.govee.base2newth.R.styleable.BarChartView_axisXTextColor, this.f78468w);
        this.f78470x = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.govee.base2newth.R.styleable.BarChartView_axisXTextHeight, this.f78470x);
        this.f78471y = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.govee.base2newth.R.styleable.BarChartView_barTextSize, this.f78471y);
        this.f78472z = typedArrayObtainStyledAttributes.getColor(com.govee.base2newth.R.styleable.BarChartView_barTextColor, this.f78472z);
        this.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.govee.base2newth.R.styleable.BarChartView_barTextHeight, this.A);
        this.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.govee.base2newth.R.styleable.BarChartView_barWidth, this.B);
        this.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.govee.base2newth.R.styleable.BarChartView_barSpace, this.G);
        this.H = typedArrayObtainStyledAttributes.getColor(com.govee.base2newth.R.styleable.BarChartView_barColor, this.H);
        this.P = typedArrayObtainStyledAttributes.getColor(com.govee.base2newth.R.styleable.BarChartView_bubbleColor, this.P);
        this.V = typedArrayObtainStyledAttributes.getColor(com.govee.base2newth.R.styleable.BarChartView_bubbleTextColor, this.V);
        this.Q = typedArrayObtainStyledAttributes.getDimension(com.govee.base2newth.R.styleable.BarChartView_bubbleTextLargeSize, this.Q);
        this.R = typedArrayObtainStyledAttributes.getDimension(com.govee.base2newth.R.styleable.BarChartView_bubbleTextSmallSize, this.R);
        this.L = typedArrayObtainStyledAttributes.getBoolean(com.govee.base2newth.R.styleable.BarChartView_showBarText, this.L);
        this.M = typedArrayObtainStyledAttributes.getColor(com.govee.base2newth.R.styleable.BarChartView_legendTextColor, this.M);
        this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.govee.base2newth.R.styleable.BarChartView_legendTextSize, this.N);
        String string = typedArrayObtainStyledAttributes.getString(com.govee.base2newth.R.styleable.BarChartView_legendText);
        this.f78463r1 = string != null ? string : "";
        typedArrayObtainStyledAttributes.recycle();
        textPaint.setStrokeWidth(this.f78458d);
        textPaint.setColor(this.f);
        textPaint.setFlags(1);
        textPaint.setAntiAlias(true);
        paint.setColor(this.H);
        paint.setFlags(1);
        paint.setAntiAlias(true);
        textPaint2.setAntiAlias(true);
        textPaint2.setFlags(1);
        textPaint2.setTextSize(this.N);
        textPaint2.setColor(this.M);
        textPaint3.setAntiAlias(true);
        textPaint3.setFlags(1);
        textPaint3.setTextSize(this.f78459g);
        textPaint3.setColor(this.f78461p);
        textPaint4.setAntiAlias(true);
        textPaint4.setFlags(1);
        textPaint4.setTextSize(this.f78466v);
        textPaint4.setColor(this.f78468w);
        textPaint5.setAntiAlias(true);
        textPaint5.setFlags(1);
        textPaint5.setTextSize(this.f78471y);
        textPaint5.setColor(this.f78472z);
        paint2.setColor(this.H);
        paint2.setFlags(1);
        paint2.setAntiAlias(true);
        paint3.setColor(this.P);
        paint3.setFlags(1);
        paint3.setAntiAlias(true);
        paint4.setColor(this.V);
        paint4.setFlags(1);
        paint4.setAntiAlias(true);
        paint4.setTextSize(this.Q);
        textPaint6.setColor(this.V);
        textPaint6.setFlags(1);
        textPaint6.setAntiAlias(true);
        textPaint6.setTextSize(this.R);
        this.K1 = new Path();
        this.L1 = new RectF();
        this.M1 = DisplayUtils.dp2px(6.5f);
        this.N1 = DisplayUtils.dp2px(3.5f);
    }
}