package com.govee.base_h71xx.sku_base.air_chart;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Xfermode;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.govee.base2home.R;
import com.govee.base2home.util.NumberUtil;
import com.govee.base2home.util.TimeFormatM;
import com.govee.base2newth.chart.IChartView;
import com.govee.base2newth.chart.IndicatorDrawable4Lines;
import com.govee.base2newth.chart.IntervalType;
import com.govee.base2newth.chart.Pair4PointMode;
import com.govee.base2newth.chart.ThPoint;
import com.govee.base2newth.chart.TimeLine;
import com.govee.base2newth.chart.TimeUtil;
import com.govee.base2newth.db.TemHum;
import com.govee.home.ota.config.OtaConfig;
import com.ihoment.base2app.skinv2.ISkinView;
import com.ihoment.base2app.util.ResUtil;
import com.tk.mediapicker.utils.DensityUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class PmChart4Mode extends View implements IChartView, ISkinView {
    private static final int A1 = 3;
    private static final int B1 = -1;

    /* renamed from: w1, reason: collision with root package name */
    private static final String f78473w1 = "ChartPmChart4Mode";
    private static final int x1 = 3;
    private static final int y1 = 0;
    private static final int z1 = 10;
    private int A;
    private int B;
    private int G;
    private int H;
    private int L;
    private int M;
    private int N;
    private int P;
    private int Q;
    private IndicatorDrawable4Lines R;
    private Paint S;
    private Paint T;
    private final float V;
    private Paint V0;
    private final float W;

    /* renamed from: c, reason: collision with root package name */
    private final Point f78474c;

    /* renamed from: d, reason: collision with root package name */
    private final Point f78475d;
    int f;

    /* renamed from: g, reason: collision with root package name */
    private int f78476g;
    private Paint j1;

    /* renamed from: k0, reason: collision with root package name */
    private Paint f78477k0;
    private int k1;
    private int l1;
    private final Path m1;
    private int n1;
    private int o1;

    /* renamed from: p, reason: collision with root package name */
    private int f78478p;
    private IChart4Pm p1;

    /* renamed from: q1, reason: collision with root package name */
    private long f78479q1;

    /* renamed from: r1, reason: collision with root package name */
    private int f78480r1;

    /* renamed from: s1, reason: collision with root package name */
    private TemHum.Type f78481s1;

    /* renamed from: t1, reason: collision with root package name */
    int f78482t1;
    private final Xfermode u1;

    /* renamed from: v, reason: collision with root package name */
    private int f78483v;

    /* renamed from: v1, reason: collision with root package name */
    private final Rect f78484v1;

    /* renamed from: w, reason: collision with root package name */
    private int f78485w;

    /* renamed from: x, reason: collision with root package name */
    private int f78486x;

    /* renamed from: y, reason: collision with root package name */
    private String f78487y;

    /* renamed from: z, reason: collision with root package name */
    private int f78488z;

    /* renamed from: com.govee.base_h71xx.sku_base.air_chart.PmChart4Mode$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f78489a;

        static {
            int[] iArr = new int[IntervalType.values().length];
            f78489a = iArr;
            try {
                iArr[IntervalType.hour_30_min.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f78489a[IntervalType.hour_15_min.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f78489a[IntervalType.hour_1_hour.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f78489a[IntervalType.hour_2_hour.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f78489a[IntervalType.hour_4_hour.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f78489a[IntervalType.day_8_hour.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f78489a[IntervalType.week_1_day.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f78489a[IntervalType.week_2_day.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f78489a[IntervalType.month_7_day.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f78489a[IntervalType.month_15_day.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f78489a[IntervalType.year_1_month.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public PmChart4Mode(Context context) {
        this(context, null);
    }

    private int a(Canvas canvas) {
        return canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), this.f78477k0);
    }

    private void b(Canvas canvas) {
        int leftStart = (int) (getLeftStart() + 0.0f);
        int width = getWidth();
        int bottomBaselineY = getBottomBaselineY();
        this.S.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.S.setStrokeWidth(this.A + 2);
        float f = leftStart;
        float f3 = bottomBaselineY;
        float f4 = width;
        canvas.drawLine(f, f3, f4, f3, this.S);
        this.S.setXfermode(null);
        this.S.setStrokeWidth(this.f78478p);
        canvas.drawLine(f, f3, f4, f3, this.S);
    }

    private void c(Canvas canvas, int i2) {
        List<Pair4PointMode> curvePathModePoints;
        if (!this.p1.dataPrepared() || this.p1.noData() || (curvePathModePoints = this.p1.getCurvePathModePoints(this.f78481s1)) == null || curvePathModePoints.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(curvePathModePoints);
        this.f78477k0.setStyle(Paint.Style.STROKE);
        this.f78484v1.set((int) getLeftStart(), getTopBaselineY(), getWidth(), getBottomBaselineY());
        d(canvas, arrayList, i2);
        int iA = a(canvas);
        d(canvas, arrayList, i2);
        this.f78477k0.setXfermode(this.u1);
        this.f78477k0.setStyle(Paint.Style.FILL);
        this.f78477k0.setColor(-1);
        canvas.drawRect(this.f78484v1, this.f78477k0);
        this.f78477k0.setXfermode(null);
        canvas.restoreToCount(iA);
    }

    private void d(Canvas canvas, List<Pair4PointMode> list, int i2) {
        int i3;
        int i5;
        int i6;
        List<Pair4PointMode> list2 = list;
        this.f = OtaConfig.f118431e;
        this.m1.reset();
        int size = list2.size();
        int leftStart = (int) getLeftStart();
        int i7 = 0;
        int i8 = 0;
        boolean z2 = false;
        boolean z5 = true;
        while (i8 < size) {
            if (i8 == 0) {
                this.f78477k0.setColor(this.p1.getModeColor(Integer.valueOf(AirChartUtils.f78418a.a(list2.get(i7).e()))));
            }
            Pair4PointMode pair4PointMode = list2.get(i8);
            Point pointF = pair4PointMode.f();
            if (pointF.y == -1) {
                i3 = size;
                i5 = leftStart;
            } else {
                Pair4PointMode pair4PointMode2 = (size <= 3 || (i6 = i8 + 2) > size + (-1)) ? null : list2.get(i6);
                int i9 = size - 1;
                if (i8 != i9) {
                    Point pointF2 = list2.get(i8 + 1).f();
                    if (pointF2.y == -1) {
                        i3 = size;
                        i5 = leftStart;
                    } else {
                        int iMax = Math.max(pointF.x, leftStart);
                        int iMax2 = Math.max(pointF2.x, leftStart);
                        int iMax3 = Math.max((pointF.x + pointF2.x) / 2, leftStart);
                        i3 = size;
                        Point point = this.f78474c;
                        i5 = leftStart;
                        Point point2 = this.f78475d;
                        int iMax4 = Math.max(i2, pointF.y);
                        int iMax5 = Math.max(i2, pointF2.y);
                        if (iMax4 < i2) {
                            iMax4 = i2;
                        }
                        if (iMax5 < i2) {
                            iMax5 = i2;
                        }
                        point.y = iMax4;
                        point.x = iMax3;
                        point2.y = iMax5;
                        point2.x = iMax3;
                        if (z5) {
                            this.m1.moveTo(iMax, iMax4);
                            z5 = false;
                        }
                        this.m1.cubicTo(point.x, point.y, point2.x, point2.y, iMax2, iMax5);
                    }
                } else {
                    i3 = size;
                    i5 = leftStart;
                }
                if ((pair4PointMode2 == null || this.f == pair4PointMode2.e()) && i8 != i3 - 2) {
                    i8++;
                    list2 = list;
                    size = i3;
                    leftStart = i5;
                    i7 = 0;
                } else {
                    this.f78477k0.setStyle(Paint.Style.STROKE);
                    if (this.f == -999) {
                        this.f = pair4PointMode.e();
                    }
                    this.f78477k0.setColor(this.p1.getModeColor(Integer.valueOf(AirChartUtils.f78418a.a(this.f))));
                    if (pair4PointMode2 != null) {
                        this.f = pair4PointMode2.e();
                    } else {
                        this.f = pair4PointMode.e();
                    }
                    canvas.drawPath(this.m1, this.f78477k0);
                    this.m1.reset();
                    if (i8 == i9) {
                        z2 = true;
                    }
                }
            }
            z5 = true;
            i8++;
            list2 = list;
            size = i3;
            leftStart = i5;
            i7 = 0;
        }
        if (z2) {
            return;
        }
        this.f78477k0.setColor(this.p1.getModeColor(Integer.valueOf(AirChartUtils.f78418a.a(this.f))));
        this.f78477k0.setStyle(Paint.Style.STROKE);
        canvas.drawPath(this.m1, this.f78477k0);
        this.m1.reset();
    }

    private void e(Canvas canvas, int i2) {
        List<TimeLine> timeLineSet = this.p1.getTimeLineSet();
        if (timeLineSet == null || timeLineSet.isEmpty()) {
            return;
        }
        float topBaselineY = getTopBaselineY();
        int bottomBaselineY = getBottomBaselineY();
        float f = bottomBaselineY;
        int i3 = this.n1 + bottomBaselineY + this.H;
        this.V0.setColor(this.G);
        float leftStart = getLeftStart();
        canvas.drawLine(leftStart, Math.max(topBaselineY + ((f - topBaselineY) * 0.060606062f), i2), leftStart, f, this.V0);
        Iterator<TimeLine> it2 = timeLineSet.iterator();
        while (it2.hasNext()) {
            float fB = leftStart + r0.b();
            long jA = it2.next().a();
            canvas.drawLine(fB, f, fB, bottomBaselineY + 13, this.V0);
            canvas.drawText(h(jA), (int) (fB - (this.T.measureText(r0) / 2.0f)), i3, this.T);
        }
    }

    private void f(Canvas canvas) {
        String str = (String) getPointInTimeStrColor().first;
        if (TextUtils.isEmpty(str)) {
            setPointTimeStamp(-1, 0L);
            return;
        }
        int pointInTimeX = this.p1.getPointInTimeX(this.f78479q1);
        if (pointInTimeX < 0 || pointInTimeX > getWidth()) {
            setPointTimeStamp(-1, 0L);
            return;
        }
        int width = 0;
        int i2 = 0;
        for (String str2 : str.split("\n")) {
            int iMeasureText = (int) (this.j1.measureText(str2) + 0.5f);
            if (iMeasureText > i2) {
                i2 = iMeasureText;
            }
        }
        int iMax = Math.max(70, i2 + (this.Q * 2));
        int i3 = this.l1 + this.N + this.P + 10;
        int i5 = iMax / 2;
        int iMin = i5 - 10;
        this.R.b(this.f78488z);
        this.R.f(20, 10);
        this.R.d(12);
        int i6 = pointInTimeX - i5;
        if (i6 <= 0) {
            iMin = Math.max(0, iMin - Math.abs(i6));
            i6 = 0;
        } else {
            int width2 = getWidth() - iMax;
            if (i6 >= width2) {
                iMin = Math.min(iMax - 20, iMin + Math.abs(i6 - width2));
                i6 = width2;
            }
        }
        int i7 = iMax + i6;
        int i8 = i3 * 3;
        int i9 = i8 + 3;
        int iMin2 = Math.min(getWidth() - this.B, Math.max(this.B, pointInTimeX));
        IndicatorDrawable4Lines.IndicatorType indicatorType = IndicatorDrawable4Lines.IndicatorType.center;
        if (pointInTimeX < 10) {
            indicatorType = IndicatorDrawable4Lines.IndicatorType.left;
            width = iMin2;
        } else if (pointInTimeX > getWidth() - 10) {
            indicatorType = IndicatorDrawable4Lines.IndicatorType.right;
            width = 10 - (getWidth() - iMin2);
        }
        this.R.g(str, this.M, this.L, this.N);
        this.R.e(iMin);
        this.R.setBounds(i6, 3, i7, i9);
        this.R.c(indicatorType, width);
        this.R.draw(canvas);
        int bottomBaselineY = getBottomBaselineY();
        this.V0.setColor(this.f78488z);
        float f = iMin2;
        canvas.drawLine(f, i8, f, bottomBaselineY, this.V0);
    }

    private int getBottomBaselineY() {
        return ((getHeight() - this.k1) - this.H) - 3;
    }

    private float getLeftStart() {
        return getPaddingStart() + this.f78478p + this.V;
    }

    private Pair<String, Integer> getPointInTimeStrColor() {
        ThPoint pointValue;
        float f;
        long j2 = this.f78479q1;
        String str = "";
        if (j2 != 0 && (pointValue = this.p1.getPointValue(j2, this.f78481s1)) != null) {
            long j3 = pointValue.f73989a;
            int i2 = pointValue.f73990b;
            if (i2 > 999) {
                i2 = 999;
            }
            int i3 = pointValue.f73991c;
            if (this.f78481s1 == TemHum.Type.pm25) {
                str = " " + (i2 < 35 ? "Excellent" : i2 < 75 ? "Good" : i2 < 115 ? "Moderate" : "Poor");
                f = i2;
            } else {
                f = 0.0f;
            }
            return new Pair<>((i(f) + " " + str) + "\n" + (this.p1.getModeShow(i3) + " ") + "\n" + TimeFormatM.getInstance().r(j3), Integer.valueOf(i3));
        }
        return new Pair<>("", 0);
    }

    private int getTopBaselineY() {
        return this.o1;
    }

    private String h(long j2) {
        TimeUtil.getChartTimeByHM(j2);
        switch (AnonymousClass1.f78489a[this.p1.getIntervalType().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return TimeUtil.getChartTimeByHM(j2);
            case 7:
                return TimeUtil.getChartTimeByWeek(j2);
            case 8:
            case 9:
            case 10:
                return TimeUtil.getChartTimeByMD(j2);
            case 11:
                return TimeUtil.getChartTimeByMonth(j2);
            default:
                throw new IncompatibleClassChangeError();
        }
    }

    private String i(float f) {
        if (this.f78480r1 > 0) {
            return ((int) NumberUtil.getValidFloatByPoint(f, this.f78480r1)) + this.f78487y;
        }
        return ((int) f) + this.f78487y;
    }

    @SuppressLint({"CustomViewStyleable"})
    private void j(AttributeSet attributeSet) {
        setLayerType(1, null);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.ThTrendChart);
        this.f78476g = typedArrayObtainStyledAttributes.getColor(R.styleable.ThTrendChart_thChart_baseLineColor, this.f78476g);
        this.f78478p = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ThTrendChart_thChart_baseLineWidth, this.f78478p);
        this.f78485w = typedArrayObtainStyledAttributes.getColor(R.styleable.ThTrendChart_thChart_desTextColor, this.f78485w);
        this.f78486x = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ThTrendChart_thChart_desTextSize, this.f78486x);
        CharSequence text = typedArrayObtainStyledAttributes.getText(R.styleable.ThTrendChart_thChart_textSuffix);
        this.f78487y = text == null ? "" : text.toString();
        this.f78488z = typedArrayObtainStyledAttributes.getColor(R.styleable.ThTrendChart_thChart_curveLineColor, this.f78488z);
        this.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ThTrendChart_thChart_curveLineWidth, this.A);
        this.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ThTrendChart_thChart_intervalLineWidth, this.B);
        this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ThTrendChart_thChart_intervalTextVerticalSpace, this.H);
        this.f78483v = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ThTrendChart_thChart_topDesTextVerticalSpace, this.f78483v);
        this.G = typedArrayObtainStyledAttributes.getColor(R.styleable.ThTrendChart_thChart_intervalLineColor, this.G);
        this.L = typedArrayObtainStyledAttributes.getColor(R.styleable.ThTrendChart_thChart_pointInTimeTextColor, this.L);
        this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ThTrendChart_thChart_pointInTimeTextSize, this.M);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ThTrendChart_thChart_pointInTimeTextPaddingTop, this.N);
        this.N = dimensionPixelSize;
        this.P = dimensionPixelSize;
        this.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ThTrendChart_thChart_pointInTimeTextPaddingHorizontal, this.Q);
        this.f78481s1 = TemHum.Type.values()[typedArrayObtainStyledAttributes.getInt(R.styleable.ThTrendChart_thChart_tc_chart_type, 0)];
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        this.S = paint;
        paint.setColor(this.f78476g);
        this.S.setStrokeWidth(this.f78478p);
        Paint paint2 = new Paint(1);
        this.T = paint2;
        paint2.setColor(this.f78485w);
        this.T.setTextSize(this.f78486x);
        Paint paint3 = new Paint(1);
        this.f78477k0 = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        this.f78477k0.setColor(this.f78488z);
        this.f78477k0.setStrokeWidth(this.A);
        Paint paint4 = new Paint(1);
        this.V0 = paint4;
        paint4.setStrokeWidth(this.B);
        this.V0.setColor(this.G);
        Paint paint5 = new Paint(1);
        this.j1 = paint5;
        paint5.setColor(this.L);
        this.j1.setTextSize(this.M);
        Paint.FontMetrics fontMetrics = this.T.getFontMetrics();
        float f = fontMetrics.bottom;
        int i2 = (int) (f - fontMetrics.top);
        this.k1 = i2;
        this.n1 = (int) (((i2 / 2.0f) + ((fontMetrics.descent - fontMetrics.ascent) / 2.0f)) - f);
        Paint.FontMetrics fontMetrics2 = this.j1.getFontMetrics();
        this.l1 = (int) (fontMetrics2.descent - fontMetrics2.top);
        this.R = new IndicatorDrawable4Lines();
        this.o1 = this.N + 3 + this.P + this.l1 + 13;
    }

    @Override // com.ihoment.base2app.skinv2.ISkinView
    public void applySkin(@NonNull HashMap<String, Integer> map) {
        int iIntValue;
        for (String str : map.keySet()) {
            iIntValue = map.get(str).intValue();
            str.getClass();
            switch (str) {
                case "thChart_intervalLineColor":
                    this.G = ResUtil.getColor(iIntValue);
                    break;
                case "thChart_baseLineColor":
                    this.f78476g = ResUtil.getColor(iIntValue);
                    break;
                case "thChart_desTextColor":
                    this.f78485w = ResUtil.getColor(iIntValue);
                    break;
                case "thChart_pointInTimeTextColor":
                    this.L = ResUtil.getColor(iIntValue);
                    break;
                case "thChart_curveLineColor":
                    this.f78488z = ResUtil.getColor(iIntValue);
                    break;
            }
        }
        this.S.setColor(this.f78476g);
        this.T.setColor(this.f78485w);
        this.f78477k0.setColor(this.f78488z);
        this.V0.setColor(this.G);
        this.j1.setColor(this.L);
        invalidate();
    }

    public int g(Canvas canvas) {
        Paint.FontMetricsInt fontMetricsInt = this.T.getFontMetricsInt();
        int bottomBaselineY = getBottomBaselineY();
        int measuredWidth = getMeasuredWidth();
        int paddingTop = (bottomBaselineY - getPaddingTop()) - getPaddingBottom();
        float leftStart = getLeftStart();
        int paddingEnd = measuredWidth - getPaddingEnd();
        canvas.save();
        canvas.translate(getScaleX(), 0.0f);
        int i2 = paddingTop / 175;
        int i3 = fontMetricsInt.bottom;
        int i5 = ((i3 - fontMetricsInt.top) / 2) - i3;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i7 > this.f78482t1) {
                canvas.drawText("(μg/m³)", 0.0f, (((i5 + paddingTop) - (i2 * (r6 * 40))) - 80) + getPaddingTop() + this.f78478p, this.T);
                return i6;
            }
            if (i7 == 0) {
                canvas.drawText("0", (getPaddingStart() + this.V) - (this.T.measureText("0") + this.W), bottomBaselineY, this.T);
            } else {
                int i8 = i7 > 1 ? 35 + ((i7 - 1) * 40) : 35;
                String strValueOf = String.valueOf(i8);
                float fMeasureText = this.T.measureText(strValueOf) + this.W;
                int i9 = i8 * i2;
                int paddingTop2 = ((i5 + paddingTop) - i9) + getPaddingTop() + this.f78478p;
                int paddingBottom = ((bottomBaselineY - getPaddingBottom()) - i9) + this.f78478p;
                canvas.drawText(strValueOf, (getPaddingStart() + this.V) - fMeasureText, paddingTop2, this.T);
                float f = paddingBottom;
                canvas.drawLine(leftStart, f, paddingEnd, f, this.S);
                i6 = paddingBottom;
            }
            i7++;
        }
    }

    @Override // com.govee.base2newth.chart.IChartView
    @NonNull
    public ViewParent getParentView() {
        return getParent();
    }

    @Override // com.govee.base2newth.chart.IChartView
    public long getPointTimeStamp() {
        return this.f78479q1;
    }

    @Override // com.govee.base2newth.chart.IChartView
    public void invalidateView() {
        invalidate();
    }

    @Override // com.govee.base2newth.chart.IChartView
    public boolean isEnabledView() {
        return isEnabled();
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        int bottomBaselineY = getBottomBaselineY() - getTopBaselineY();
        IChart4Pm iChart4Pm = this.p1;
        if (iChart4Pm == null) {
            return;
        }
        iChart4Pm.initChartWidth(getWidth(), (int) getLeftStart(), bottomBaselineY - 6, getTopBaselineY() + 3);
        int iG = g(canvas);
        e(canvas, iG);
        c(canvas, iG);
        f(canvas);
        b(canvas);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        IChart4Pm iChart4Pm = this.p1;
        if (iChart4Pm == null || iChart4Pm.onTouchEvent(this, motionEvent)) {
            return true;
        }
        getParent().requestDisallowInterceptTouchEvent(false);
        return super.onTouchEvent(motionEvent);
    }

    public void setChart(IChart4Pm iChart4Pm) {
        this.p1 = iChart4Pm;
        iChart4Pm.associatedView(this);
    }

    @Override // com.govee.base2newth.chart.IChartView
    public void setPointTimeStamp(int i2, long j2) {
        this.f78479q1 = j2;
    }

    public PmChart4Mode(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PmChart4Mode(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f78474c = new Point();
        this.f78475d = new Point();
        this.f = OtaConfig.f118431e;
        this.f78476g = -4538687;
        this.f78478p = 1;
        this.f78483v = 4;
        this.f78485w = -10197916;
        this.f78486x = 12;
        this.f78487y = "";
        this.f78488z = -12933121;
        this.A = 4;
        this.B = 1;
        this.G = -1776412;
        this.H = 6;
        this.L = -1;
        this.M = 12;
        this.N = 4;
        this.P = 4;
        this.Q = 3;
        this.V = DensityUtil.dp2px(getContext(), 37.0f);
        this.W = DensityUtil.dp2px(getContext(), 4.0f);
        this.m1 = new Path();
        this.f78480r1 = 2;
        this.f78481s1 = TemHum.Type.pm25;
        this.f78482t1 = 4;
        this.u1 = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        this.f78484v1 = new Rect();
        j(attributeSet);
    }
}