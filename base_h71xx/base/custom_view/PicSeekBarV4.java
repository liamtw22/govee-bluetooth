package com.govee.base_h71xx.base.custom_view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.govee.base_h71xx.R;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.skinv2.ISkinView;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.ResUtil;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nPicSeekBarV4.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PicSeekBarV4.kt\ncom/govee/base_h71xx/base/custom_view/PicSeekBarV4\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,625:1\n1#2:626\n18#3,4:627\n18#3,4:631\n18#3,4:635\n*S KotlinDebug\n*F\n+ 1 PicSeekBarV4.kt\ncom/govee/base_h71xx/base/custom_view/PicSeekBarV4\n*L\n289#1:627,4\n509#1:631,4\n548#1:635,4\n*E\n"})
/* loaded from: classes9.dex */
public final class PicSeekBarV4 extends View implements ISkinView {

    @NotNull
    public static final Companion A1 = new Companion(null);
    public static final int B1 = 1;
    public static final int C1 = 2;
    public static final int D1 = 3;
    private int A;
    private int B;
    private int G;
    private int H;
    private int L;
    private int M;
    private int N;
    private int P;
    private int Q;
    private int R;
    private int S;
    private int T;
    private int V;
    private int V0;
    private int W;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f76216c;

    /* renamed from: d, reason: collision with root package name */
    private final int f76217d;
    private final int f;

    /* renamed from: g, reason: collision with root package name */
    private int f76218g;
    private boolean j1;

    /* renamed from: k0, reason: collision with root package name */
    private int f76219k0;
    private boolean k1;

    @NotNull
    private String l1;
    private boolean m1;

    @NotNull
    private final Paint n1;

    @NotNull
    private final Paint o1;

    /* renamed from: p, reason: collision with root package name */
    private int f76220p;

    @Nullable
    private Function3<? super Integer, ? super Integer, ? super Integer, Unit> p1;

    /* renamed from: q1, reason: collision with root package name */
    private boolean f76221q1;

    /* renamed from: r1, reason: collision with root package name */
    private boolean f76222r1;

    /* renamed from: s1, reason: collision with root package name */
    private float f76223s1;

    /* renamed from: t1, reason: collision with root package name */
    private float f76224t1;
    private int u1;

    /* renamed from: v, reason: collision with root package name */
    private int f76225v;

    /* renamed from: v1, reason: collision with root package name */
    private int f76226v1;

    /* renamed from: w, reason: collision with root package name */
    private int f76227w;

    /* renamed from: w1, reason: collision with root package name */
    private float f76228w1;

    /* renamed from: x, reason: collision with root package name */
    private int f76229x;
    private float x1;

    /* renamed from: y, reason: collision with root package name */
    private int f76230y;
    private long y1;

    /* renamed from: z, reason: collision with root package name */
    private int f76231z;
    private float z1;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ PicSeekBarV4(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    private final boolean a(int i2) {
        return Math.abs(((float) i2) - this.z1) < this.f76223s1 && (((System.currentTimeMillis() - this.y1) > 500L ? 1 : ((System.currentTimeMillis() - this.y1) == 500L ? 0 : -1)) < 0);
    }

    private final void b(int i2) {
        int width = getWidth();
        int i3 = this.f76226v1;
        float f = this.f76223s1;
        float f3 = 2;
        int i5 = this.B;
        float f4 = (((((width - i3) - (f * f3)) - (i5 * 2)) - (r6 * 2)) / f3) + i5 + this.f76231z + (f3 * f);
        int i6 = this.R * (i3 - (((int) f) * 2));
        int i7 = this.Q;
        float f5 = (i6 / i7) + f4;
        float f6 = ((this.S * r1) / i7) + f4;
        float f7 = i2;
        boolean z2 = f7 >= f5 - f && f7 <= f5 + f;
        boolean z5 = f7 >= f6 - f && f7 <= f + f6;
        if (z2) {
            this.f76222r1 = true;
            this.f76218g = this.f76217d;
        } else if (z5) {
            this.f76222r1 = true;
            this.f76218g = this.f;
        } else {
            this.f76222r1 = false;
        }
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.f76216c;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, "checkDownTouch touchType:" + this.f76218g + " eventX:" + i2 + "  centerXMin:" + f5 + " centerXMax:" + f6);
        }
    }

    private final void c(Canvas canvas, int i2, float f) {
        String str = f(true) + this.l1;
        String str2 = f(false) + this.l1;
        float fMeasureText = this.o1.measureText(str);
        Paint.FontMetrics fontMetrics = this.o1.getFontMetrics();
        float f3 = (fontMetrics.descent - fontMetrics.ascent) + 0.5f;
        float width = ((this.R * i2) / this.Q) + f;
        if (this.k1) {
            width = getWidth() / 2;
        }
        float f4 = 2;
        float f5 = fMeasureText / f4;
        float fCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(width, f5), getWidth() - f5);
        float fMeasureText2 = this.o1.measureText(str2);
        float width2 = ((this.S * i2) / this.Q) + f;
        if (this.k1) {
            width2 = getWidth() / 2;
        }
        float f6 = fMeasureText2 / f4;
        float fCoerceAtMost2 = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(width2, f6), getWidth() - f6);
        if (fCoerceAtMost2 < fMeasureText2 + fCoerceAtMost) {
            fCoerceAtMost2 += f6;
            fCoerceAtMost -= f6;
        }
        canvas.drawText(str2, fCoerceAtMost2, f3, this.o1);
        canvas.drawText(str, fCoerceAtMost, f3, this.o1);
    }

    private final void d(int i2, int i3, Canvas canvas, float f, float f3, float f4) {
        float f5 = ((this.S * i2) / this.Q) + f4;
        float height = (getHeight() - (i3 / 2)) - getPaddingBottom();
        this.n1.setColor(this.f76218g == this.f ? this.N : this.P);
        canvas.drawCircle(f5, height, f3, this.n1);
        this.n1.setColor(this.M);
        canvas.drawCircle(f5, height, f, this.n1);
    }

    private final void e(int i2, int i3, Canvas canvas, float f, float f3, float f4) {
        float f5 = ((this.R * i2) / this.Q) + f4;
        float height = (getHeight() - (i3 / 2)) - getPaddingBottom();
        this.n1.setColor(this.f76218g == this.f76217d ? this.N : this.P);
        canvas.drawCircle(f5, height, f3, this.n1);
        this.n1.setColor(this.M);
        canvas.drawCircle(f5, height, f, this.n1);
    }

    private final float g(int i2) {
        return (AppUtil.getScreenWidth() * i2) / this.G;
    }

    private final boolean h(int i2, int i3) {
        float f = i2;
        float f3 = this.f76228w1;
        float f4 = this.f76223s1;
        int i5 = this.f76226v1;
        float f5 = f3 + f4 + i5;
        int i6 = this.B;
        if (f < f5 + i6 || f > f3 + f4 + i5 + i6 + this.f76231z) {
            return false;
        }
        float f6 = i3;
        float f7 = this.x1;
        return f6 >= f7 && f6 <= f7 + ((float) this.A);
    }

    private final boolean i(int i2, int i3) {
        float f = i2;
        float f3 = this.f76228w1;
        float f4 = this.f76223s1;
        float f5 = (f3 + f4) - this.f76231z;
        int i5 = this.B;
        if (f < f5 - i5 || f > (f3 + f4) - i5) {
            return false;
        }
        float f6 = i3;
        float f7 = this.x1;
        return f6 >= f7 && f6 <= f7 + ((float) this.A);
    }

    private final boolean j(int i2) {
        return i2 >= (getPaddingLeft() + this.B) + this.f76231z && i2 <= ((getWidth() - getPaddingRight()) - this.f76231z) - this.B;
    }

    @SuppressLint({"CustomViewStyleable"})
    private final void k(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.PicSeekBar);
        this.f76220p = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PicSeekBar_picSeekBar_drawable_bg, this.f76220p);
        this.f76225v = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_bg_h, this.f76225v);
        this.f76227w = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_bg_w, this.f76227w);
        this.G = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_design_width, this.G);
        this.H = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_thumb_inside_radius, this.H);
        this.L = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_thumb_outside_radius, this.L);
        this.M = typedArrayObtainStyledAttributes.getColor(R.styleable.PicSeekBar_picSeekBar_color_thumb_inside_radius, this.M);
        this.N = typedArrayObtainStyledAttributes.getColor(R.styleable.PicSeekBar_picSeekBar_color_thumb_outside_radius, this.P);
        this.Q = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_max, this.Q);
        this.R = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_cur_progress, this.R);
        this.V = typedArrayObtainStyledAttributes.getColor(R.styleable.PicSeekBar_picSeekBar_color_percentStr_text, this.V);
        this.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.PicSeekBar_picSeekBar_dimen_percentStr_text_size, this.W);
        this.f76219k0 = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_percentStr_max, this.f76219k0);
        this.V0 = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_percentStr_min, this.V0);
        this.j1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PicSeekBar_picSeekBar_boolean_percentStr_range, false);
        this.k1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PicSeekBar_picSeekBar_boolean_percentStr_center, false);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.PicSeekBar_picSeekBar_dimen_percentStr_unity);
        if (string == null) {
            string = "";
        }
        this.l1 = string;
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(attributeSet, R.styleable.PicSeekBarV4);
        this.S = typedArrayObtainStyledAttributes2.getInt(R.styleable.PicSeekBarV4_picSeekBar_dimen_cur_end_progress, this.S);
        this.T = typedArrayObtainStyledAttributes2.getInt(R.styleable.PicSeekBarV4_picSeekBar_thumb_interval, this.T);
        typedArrayObtainStyledAttributes2.recycle();
        l();
    }

    private final void l() {
        this.o1.setColor(this.V);
        this.o1.setTextSize(this.W);
        this.o1.setTextAlign(Paint.Align.CENTER);
        this.f76223s1 = g(this.L);
        this.f76224t1 = g(this.H);
        this.u1 = (int) g(this.f76225v);
        this.f76226v1 = (int) g(this.f76227w);
        this.f76231z = (int) g(this.f76231z);
        this.A = (int) g(this.A);
        this.B = (int) g(this.B);
    }

    private final Bitmap n(Bitmap bitmap, int i2, int i3) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width == 0 || height == 0) {
            width = 888;
            height = 90;
        }
        int i5 = width;
        int i6 = height;
        Matrix matrix = new Matrix();
        matrix.postScale(i2 / i5, i3 / i6);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, i5, i6, matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    private final void o(int i2) {
        int i3 = (int) (((i2 - this.f76228w1) * this.Q) / this.f76226v1);
        s(i3, this.f76218g);
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.f76216c;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, "updateProgress:  touchType: " + this.f76218g + "; progress:" + i3 + "   progressCurStart:" + this.R + "  progressCurEnd:" + this.S + "  eventX: " + i2);
        }
        invalidate();
    }

    private final void p(int i2, int i3, boolean z2) {
        int i5 = this.f76219k0;
        int i6 = this.V0;
        int i7 = i5 - i6;
        boolean z5 = this.j1;
        int i8 = z5 ? ((i2 - i6) * this.Q) / i7 : (i2 * this.Q) / (i7 + 1);
        int i9 = z5 ? ((i3 - i6) * this.Q) / i7 : (i3 * this.Q) / (i7 + 1);
        if (!z5) {
            int i10 = this.Q;
            int i11 = i7 + 1;
            i8 -= (i10 / i11) / 2;
            i9 -= (i10 / i11) / 2;
        }
        if (!z2) {
            this.R = i9;
            this.S = i8;
        }
        s(i8, this.f);
        s(i9, this.f76217d);
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.f76216c;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, "updateProgressUI progressCurStart:" + this.R + "  progressCurEnd:" + this.S);
        }
        invalidate();
    }

    static /* synthetic */ void q(PicSeekBarV4 picSeekBarV4, int i2, int i3, boolean z2, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            z2 = true;
        }
        picSeekBarV4.p(i2, i3, z2);
    }

    private final void s(int i2, int i3) {
        int i5;
        int i6 = i3 == this.f76217d ? this.S - ((this.T * this.Q) / (this.f76219k0 - this.V0)) : this.Q;
        int iCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(i2, (i3 != this.f || (i5 = this.R) > i6) ? 0 : i5 + ((this.T * this.Q) / (this.f76219k0 - this.V0))), i6);
        if (i3 == this.f76217d) {
            this.R = iCoerceAtMost;
        } else if (i3 == this.f) {
            this.S = iCoerceAtMost;
        }
    }

    @Override // com.ihoment.base2app.skinv2.ISkinView
    public void applySkin(@NotNull HashMap<String, Integer> attrMap) {
        Intrinsics.checkNotNullParameter(attrMap, "attrMap");
        for (String str : attrMap.keySet()) {
            Integer num = attrMap.get(str);
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            int iHashCode = str.hashCode();
            if (iHashCode != -1708273450) {
                if (iHashCode != -1583490881) {
                    if (iHashCode == 575846274 && str.equals("picSeekBar_color_thumb_inside_radius")) {
                        this.M = ResUtil.getColor(iIntValue);
                    }
                } else if (str.equals("picSeekBar_color_thumb_outside_radius")) {
                    this.N = ResUtil.getColor(iIntValue);
                }
            } else if (str.equals("picSeekBar_color_percentStr_text")) {
                this.V = ResUtil.getColor(iIntValue);
            }
        }
        this.o1.setColor(this.V);
        this.o1.setTextSize(this.W);
        this.o1.setTextAlign(Paint.Align.CENTER);
        invalidate();
    }

    public final int f(boolean z2) {
        int i2 = z2 ? this.R : this.S;
        int i3 = this.f76219k0;
        int i5 = this.V0;
        int i6 = i3 - i5;
        return RangesKt.coerceAtMost(RangesKt.coerceAtLeast(MathKt.roundToInt(this.j1 ? (((i6 * i2) * 1.0f) / this.Q) + i5 : (((i6 + 1) * i2) * 1.0f) / this.Q), this.V0), this.f76219k0);
    }

    public final int getBgH() {
        return this.u1;
    }

    public final int getBgW() {
        return this.f76226v1;
    }

    public final long getCurTimeMillis() {
        return this.y1;
    }

    public final float getInRadius() {
        return this.f76224t1;
    }

    public final float getLastX() {
        return this.z1;
    }

    public final int getProgressMax() {
        return this.Q;
    }

    @NotNull
    public final String getTAG() {
        return this.f76216c;
    }

    public final int getTextPercentMax() {
        return this.f76219k0;
    }

    public final int getTextPercentMin() {
        return this.V0;
    }

    public final int getThumbInterval() {
        return this.T;
    }

    @NotNull
    public final String getUnity() {
        return this.l1;
    }

    public final boolean m() {
        return this.m1;
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = 2;
        float width = (getWidth() - this.f76226v1) - (this.f76223s1 * f);
        int i2 = this.B;
        this.f76228w1 = (((width - (i2 * 2)) - (r6 * 2)) / f) + i2 + this.f76231z;
        float height = ((getHeight() - this.u1) - getPaddingBottom()) - ((int) g(2));
        Bitmap bitmapWithTheme = ResUtil.getBitmapWithTheme(this.f76220p);
        Bitmap bitmapN = bitmapWithTheme != null ? n(bitmapWithTheme, this.f76226v1, this.u1) : null;
        if (bitmapN != null) {
            canvas.drawBitmap(bitmapN, this.f76228w1 + this.f76223s1, height, this.n1);
        }
        float f3 = this.f76228w1;
        float f4 = this.f76223s1;
        float f5 = f3 + (f * f4);
        int i3 = this.f76226v1 - (((int) f4) * 2);
        if (this.f76218g == this.f) {
            e(i3, this.u1, canvas, this.f76224t1, f4, f5);
            d(i3, this.u1, canvas, this.f76224t1, this.f76223s1, f5);
        } else {
            d(i3, this.u1, canvas, this.f76224t1, f4, f5);
            e(i3, this.u1, canvas, this.f76224t1, this.f76223s1, f5);
        }
        c(canvas, i3, f5);
        float f6 = ((this.f76228w1 + this.f76223s1) - this.f76231z) - this.B;
        this.x1 = getHeight() - this.A;
        Bitmap bitmapWithTheme2 = ResUtil.getBitmapWithTheme(this.f76229x);
        Bitmap bitmapN2 = bitmapWithTheme2 != null ? n(bitmapWithTheme2, this.f76231z, this.A) : null;
        if (bitmapN2 != null) {
            canvas.drawBitmap(bitmapN2, f6, this.x1, this.n1);
        }
        float f7 = this.f76228w1 + this.f76223s1 + this.f76226v1 + this.B;
        Bitmap bitmapWithTheme3 = ResUtil.getBitmapWithTheme(this.f76230y);
        Bitmap bitmapN3 = bitmapWithTheme3 != null ? n(bitmapWithTheme3, this.f76231z, this.A) : null;
        if (bitmapN3 != null) {
            canvas.drawBitmap(bitmapN3, f7, this.x1, this.n1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007c  */
    @Override // android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(@org.jetbrains.annotations.NotNull android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.base.custom_view.PicSeekBarV4.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void r(int i2, int i3) {
        p(i2, i3, false);
    }

    public final void setBgH(int i2) {
        this.u1 = i2;
    }

    public final void setBgW(int i2) {
        this.f76226v1 = i2;
    }

    public final void setCurTimeMillis(long j2) {
        this.y1 = j2;
    }

    public final void setFaq(boolean z2) {
        this.m1 = z2;
    }

    public final void setInRadius(float f) {
        this.f76224t1 = f;
    }

    public final void setLastX(float f) {
        this.z1 = f;
    }

    public final void setListener(@NotNull Function3<? super Integer, ? super Integer, ? super Integer, Unit> seeBarListener) {
        Intrinsics.checkNotNullParameter(seeBarListener, "seeBarListener");
        this.p1 = seeBarListener;
    }

    public final void setProgressMax(int i2) {
        this.Q = i2;
    }

    public final void setTextPercentMax(int i2) {
        this.f76219k0 = i2;
    }

    public final void setTextPercentMin(int i2) {
        this.V0 = i2;
    }

    public final void setThumbInterval(int i2) {
        this.T = i2;
    }

    public final void setUnity(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PicSeekBarV4(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76216c = "PicSeekBarV4";
        this.f76217d = 1;
        this.f = 2;
        this.f76218g = 2;
        this.f76220p = com.govee.ui.R.mipmap.new_control_gear_slider9;
        this.f76225v = 4;
        this.f76227w = 296;
        this.f76229x = com.govee.ui.R.mipmap.new_bbq_detail_popup_btn_minus;
        this.f76230y = com.govee.ui.R.mipmap.new_bbq_detail_popup_btn_add;
        this.f76231z = 28;
        this.A = 34;
        this.B = 15;
        this.G = 375;
        this.H = 9;
        this.L = 12;
        this.M = ResUtil.getColor(com.govee.ui.R.color.ui_seekbar_btn_style_5);
        int i3 = com.govee.ui.R.color.ui_seekbar_btn_style_5_stroke;
        this.N = ResUtil.getColor(i3);
        this.P = ResUtil.getColor(i3);
        this.Q = 100;
        this.T = 3;
        this.V = ResUtil.getColor(com.govee.ui.R.color.FF666666);
        this.W = (int) g(14);
        this.f76219k0 = 100;
        this.l1 = "";
        this.m1 = true;
        this.n1 = new Paint(1);
        this.o1 = new Paint(1);
        this.f76223s1 = g(this.L);
        this.f76224t1 = g(this.H);
        this.u1 = (int) g(this.f76225v);
        this.f76226v1 = (int) g(this.f76227w);
        if (attributeSet != null) {
            k(attributeSet);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PicSeekBarV4(@NotNull Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PicSeekBarV4(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PicSeekBarV4(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}