package com.govee.base_h71xx.base.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.ColorRes;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.ui.R;
import com.ihoment.base2app.util.ResUtil;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nH71xxRangeSeekBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 H71xxRangeSeekBar.kt\ncom/govee/base_h71xx/base/view/H71xxRangeSeekBar\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,426:1\n1#2:427\n*E\n"})
/* loaded from: classes9.dex */
public final class H71xxRangeSeekBar extends View {

    @NotNull
    public static final Companion V0 = new Companion(null);
    public static final int j1 = 1;
    public static final int k1 = 2;
    public static final int l1 = 1;
    public static final int m1 = 2;
    private float A;
    private int B;
    private int G;
    private int H;
    private int L;

    @NotNull
    private String M;
    private boolean N;
    private float P;
    private int Q;
    private int R;

    @Nullable
    private Bitmap S;

    @Nullable
    private Bitmap T;

    @Nullable
    private Function4<? super Range, ? super RangeF, ? super Integer, ? super Integer, Unit> V;
    private int W;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final Lazy f76711c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final Lazy f76712d;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private int f76713g;

    /* renamed from: k0, reason: collision with root package name */
    private int f76714k0;

    /* renamed from: p, reason: collision with root package name */
    private float f76715p;

    /* renamed from: v, reason: collision with root package name */
    private float f76716v;

    /* renamed from: w, reason: collision with root package name */
    private float f76717w;

    /* renamed from: x, reason: collision with root package name */
    private int f76718x;

    /* renamed from: y, reason: collision with root package name */
    private int f76719y;

    /* renamed from: z, reason: collision with root package name */
    private int f76720z;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public static final class Config {

        /* renamed from: a, reason: collision with root package name */
        @Nullable
        private final Integer f76721a;

        /* renamed from: b, reason: collision with root package name */
        @Nullable
        private final Integer f76722b;

        /* renamed from: c, reason: collision with root package name */
        @Nullable
        private final Integer f76723c;

        /* renamed from: d, reason: collision with root package name */
        @Nullable
        private final Integer f76724d;

        /* renamed from: e, reason: collision with root package name */
        @Nullable
        private final Integer f76725e;

        @Nullable
        private final String f;

        public Config() {
            this(null, null, null, null, null, null, 63, null);
        }

        public static /* synthetic */ Config copy$default(Config config, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                num = config.f76721a;
            }
            if ((i2 & 2) != 0) {
                num2 = config.f76722b;
            }
            if ((i2 & 4) != 0) {
                num3 = config.f76723c;
            }
            if ((i2 & 8) != 0) {
                num4 = config.f76724d;
            }
            if ((i2 & 16) != 0) {
                num5 = config.f76725e;
            }
            if ((i2 & 32) != 0) {
                str = config.f;
            }
            Integer num6 = num5;
            String str2 = str;
            return config.g(num, num2, num3, num4, num6, str2);
        }

        @Nullable
        public final Integer a() {
            return this.f76721a;
        }

        @Nullable
        public final Integer b() {
            return this.f76722b;
        }

        @Nullable
        public final Integer c() {
            return this.f76723c;
        }

        @Nullable
        public final Integer d() {
            return this.f76724d;
        }

        @Nullable
        public final Integer e() {
            return this.f76725e;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return Intrinsics.areEqual(this.f76721a, config.f76721a) && Intrinsics.areEqual(this.f76722b, config.f76722b) && Intrinsics.areEqual(this.f76723c, config.f76723c) && Intrinsics.areEqual(this.f76724d, config.f76724d) && Intrinsics.areEqual(this.f76725e, config.f76725e) && Intrinsics.areEqual(this.f, config.f);
        }

        @Nullable
        public final String f() {
            return this.f;
        }

        @NotNull
        public final Config g(@ColorRes @Nullable Integer num, @ColorRes @Nullable Integer num2, @ColorRes @Nullable Integer num3, @ColorRes @Nullable Integer num4, @Nullable Integer num5, @Nullable String str) {
            return new Config(num, num2, num3, num4, num5, str);
        }

        @Nullable
        public final Integer h() {
            return this.f76722b;
        }

        public int hashCode() {
            Integer num = this.f76721a;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.f76722b;
            int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.f76723c;
            int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
            Integer num4 = this.f76724d;
            int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
            Integer num5 = this.f76725e;
            int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
            String str = this.f;
            return iHashCode5 + (str != null ? str.hashCode() : 0);
        }

        @Nullable
        public final Integer i() {
            return this.f76723c;
        }

        @Nullable
        public final Integer j() {
            return this.f76724d;
        }

        @Nullable
        public final Integer k() {
            return this.f76725e;
        }

        @Nullable
        public final Integer l() {
            return this.f76721a;
        }

        @Nullable
        public final String m() {
            return this.f;
        }

        @NotNull
        public String toString() {
            return "Config(textColorResId=" + this.f76721a + ", ballInnerColorResId=" + this.f76722b + ", ballOutColorResId=" + this.f76723c + ", ballSelectColorResId=" + this.f76724d + ", sliderBgResId=" + this.f76725e + ", textSuffixStr=" + this.f + ")";
        }

        public Config(@ColorRes @Nullable Integer num, @ColorRes @Nullable Integer num2, @ColorRes @Nullable Integer num3, @ColorRes @Nullable Integer num4, @Nullable Integer num5, @Nullable String str) {
            this.f76721a = num;
            this.f76722b = num2;
            this.f76723c = num3;
            this.f76724d = num4;
            this.f76725e = num5;
            this.f = str;
        }

        public /* synthetic */ Config(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : num2, (i2 & 4) != 0 ? null : num3, (i2 & 8) != 0 ? null : num4, (i2 & 16) != 0 ? null : num5, (i2 & 32) != 0 ? null : str);
        }
    }

    public static final class Range {

        /* renamed from: a, reason: collision with root package name */
        private final int f76726a;

        /* renamed from: b, reason: collision with root package name */
        private final int f76727b;

        public Range(int i2, int i3) {
            this.f76726a = i2;
            this.f76727b = i3;
        }

        public static /* synthetic */ Range copy$default(Range range, int i2, int i3, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i2 = range.f76726a;
            }
            if ((i5 & 2) != 0) {
                i3 = range.f76727b;
            }
            return range.c(i2, i3);
        }

        public final int a() {
            return this.f76726a;
        }

        public final int b() {
            return this.f76727b;
        }

        @NotNull
        public final Range c(int i2, int i3) {
            return new Range(i2, i3);
        }

        public final int d() {
            return this.f76727b;
        }

        public final int e() {
            return this.f76726a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Range)) {
                return false;
            }
            Range range = (Range) obj;
            return this.f76726a == range.f76726a && this.f76727b == range.f76727b;
        }

        public int hashCode() {
            return (Integer.hashCode(this.f76726a) * 31) + Integer.hashCode(this.f76727b);
        }

        @NotNull
        public String toString() {
            return "Range(min=" + this.f76726a + ", max=" + this.f76727b + ")";
        }
    }

    public static final class RangeF {

        /* renamed from: a, reason: collision with root package name */
        private final float f76728a;

        /* renamed from: b, reason: collision with root package name */
        private final float f76729b;

        public RangeF(float f, float f3) {
            this.f76728a = f;
            this.f76729b = f3;
        }

        public static /* synthetic */ RangeF copy$default(RangeF rangeF, float f, float f3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                f = rangeF.f76728a;
            }
            if ((i2 & 2) != 0) {
                f3 = rangeF.f76729b;
            }
            return rangeF.c(f, f3);
        }

        public final float a() {
            return this.f76728a;
        }

        public final float b() {
            return this.f76729b;
        }

        @NotNull
        public final RangeF c(float f, float f3) {
            return new RangeF(f, f3);
        }

        public final float d() {
            return this.f76729b;
        }

        public final float e() {
            return this.f76728a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RangeF)) {
                return false;
            }
            RangeF rangeF = (RangeF) obj;
            return Float.compare(this.f76728a, rangeF.f76728a) == 0 && Float.compare(this.f76729b, rangeF.f76729b) == 0;
        }

        public int hashCode() {
            return (Float.hashCode(this.f76728a) * 31) + Float.hashCode(this.f76729b);
        }

        @NotNull
        public String toString() {
            return "RangeF(min=" + this.f76728a + ", max=" + this.f76729b + ")";
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public H71xxRangeSeekBar(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Paint e() {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setStrokeCap(Paint.Cap.ROUND);
        return paint;
    }

    private final void f(int i2) {
        Function4<? super Range, ? super RangeF, ? super Integer, ? super Integer, Unit> function4 = this.V;
        if (function4 != null) {
            Range range = new Range(this.f76714k0, this.W);
            float f = this.f76714k0;
            int i3 = this.L;
            function4.invoke(range, new RangeF(f / i3, this.W / i3), Integer.valueOf(this.L), Integer.valueOf(i2));
        }
    }

    private final boolean g(float f) {
        float paddingStart = getPaddingStart() + this.f76716v;
        float width = (getWidth() - paddingStart) - (getPaddingEnd() + this.f76716v);
        int i2 = this.H;
        int i3 = this.G;
        float f3 = (width / (i2 - i3)) * (this.f76714k0 - i3);
        float f4 = f - paddingStart;
        float f5 = this.f76716v;
        float f6 = 2;
        if (f4 >= f3 - (f5 / f6) && f4 <= f3 + (f5 / f6)) {
            getParent().requestDisallowInterceptTouchEvent(true);
            this.Q = 1;
            return true;
        }
        float f7 = (width / (i2 - i3)) * (this.W - i3);
        if (f4 < f7 - (f5 / f6) || f4 > f7 + (f5 / f6)) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.Q = 2;
        return true;
    }

    private final Paint getBgPaint() {
        return (Paint) this.f76711c.getValue();
    }

    private final String getMaxProgressText() {
        int i2 = this.L;
        if (i2 == 1) {
            return this.W + this.M;
        }
        return (this.W / i2) + this.M;
    }

    private final String getMinProgressText() {
        int i2 = this.L;
        if (i2 == 1) {
            return this.f76714k0 + this.M;
        }
        return (this.f76714k0 / i2) + this.M;
    }

    private final Paint getPaint() {
        return (Paint) this.f76712d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Paint i() {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        return paint;
    }

    private final Bitmap j(Bitmap bitmap, float f, float f3) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width == 0 || height == 0) {
            width = 888;
            height = 90;
        }
        int i2 = width;
        int i3 = height;
        Matrix matrix = new Matrix();
        matrix.postScale(f / i2, f3 / i3);
        return Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(Config config, H71xxRangeSeekBar h71xxRangeSeekBar) {
        Integer numL = config.l();
        if (numL != null) {
            h71xxRangeSeekBar.B = ResUtil.getColor(numL.intValue());
        }
        Integer numH = config.h();
        if (numH != null) {
            h71xxRangeSeekBar.f76719y = ResUtil.getColor(numH.intValue());
        }
        Integer numI = config.i();
        if (numI != null) {
            h71xxRangeSeekBar.f76718x = ResUtil.getColor(numI.intValue());
        }
        Integer numJ = config.j();
        if (numJ != null) {
            h71xxRangeSeekBar.f76720z = ResUtil.getColor(numJ.intValue());
        }
        Integer numK = config.k();
        if (numK != null) {
            h71xxRangeSeekBar.R = numK.intValue();
            h71xxRangeSeekBar.S = BitmapFactory.decodeResource(h71xxRangeSeekBar.getResources(), h71xxRangeSeekBar.R);
            if (h71xxRangeSeekBar.getVisibility() == 0 && h71xxRangeSeekBar.getWidth() > 0) {
                h71xxRangeSeekBar.T = h71xxRangeSeekBar.j(h71xxRangeSeekBar.S, (h71xxRangeSeekBar.getWidth() - h71xxRangeSeekBar.getPaddingStart()) - h71xxRangeSeekBar.getPaddingStart(), (h71xxRangeSeekBar.f76717w * 2) + UtlisKt.getDp(12.5f));
            }
        }
        String strM = config.m();
        if (strM != null) {
            h71xxRangeSeekBar.M = strM;
        }
        h71xxRangeSeekBar.invalidate();
    }

    private final void setMaxProgress(int i2) {
        int i3 = this.G;
        if (i2 <= i3) {
            i2 = i3 + 1;
        } else {
            int i5 = this.H;
            if (i2 > i5) {
                i2 = i5;
            }
        }
        this.W = i2;
    }

    private final void setMinProgress(int i2) {
        int i3 = this.G;
        if (i2 < i3) {
            i2 = i3;
        } else {
            int i5 = this.W;
            if (i2 >= i5) {
                i2 = i5 - 1;
            }
        }
        this.f76714k0 = i2;
    }

    public final void d() {
        int i2;
        int i3;
        int i5 = this.Q;
        if (i5 == 1 && (i3 = this.f76714k0) < this.W - 1) {
            setMinProgress(i3 + 1);
        } else if (i5 == 2 && (i2 = this.W) < this.H) {
            setMaxProgress(i2 + 1);
        }
        f(2);
        invalidate();
    }

    @Nullable
    public final Function4<Range, RangeF, Integer, Integer, Unit> getProgressChangeListener() {
        return this.V;
    }

    public final void h() {
        int i2;
        int i3;
        int i5 = this.Q;
        if (i5 == 1 && (i3 = this.f76714k0) > this.G) {
            setMinProgress(i3 - 1);
        } else if (i5 == 2 && (i2 = this.W) > this.f76714k0 + 1) {
            setMaxProgress(i2 - 1);
        }
        f(2);
        invalidate();
    }

    public final void l(int i2, int i3) {
        this.G = i2;
        this.H = i3;
        this.L = 1;
        invalidate();
    }

    public final void m(float f, float f3, int i2) {
        if (i2 <= 0) {
            i2 = 1;
        }
        this.L = i2;
        this.G = (int) (f * i2);
        this.H = (int) (f3 * i2);
        invalidate();
    }

    public final void n(int i2, int i3) {
        setMaxProgress(i3);
        setMinProgress(i2);
        invalidate();
    }

    public final void o(float f, float f3) {
        setMaxProgress((int) (f3 * this.L));
        setMinProgress((int) (f * this.L));
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        getBgPaint().setStrokeWidth(this.f76715p);
        float dp = this.P + UtlisKt.getDp(13.5f) + (this.f76716v / 2.0f);
        float paddingStart = getPaddingStart() + this.f76716v;
        float paddingEnd = getPaddingEnd() + this.f76716v;
        Bitmap bitmap = this.T;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, getPaddingStart(), dp - (bitmap.getHeight() / 2), getPaint());
        }
        float width = (getWidth() - paddingStart) - paddingEnd;
        getPaint().setColor(this.Q == 1 ? this.f76720z : this.f76718x);
        int i2 = this.H;
        int i3 = this.G;
        float f = ((width / (i2 - i3)) * (this.f76714k0 - i3)) + paddingStart;
        canvas.drawCircle(f, dp, this.f76716v, getPaint());
        getPaint().setColor(this.f76719y);
        canvas.drawCircle(f, dp, this.f76717w, getPaint());
        getPaint().setColor(this.Q == 2 ? this.f76720z : this.f76718x);
        int i5 = this.H;
        int i6 = this.G;
        float f3 = ((width / (i5 - i6)) * (this.W - i6)) + paddingStart;
        canvas.drawCircle(f3, dp, this.f76716v, getPaint());
        getPaint().setColor(this.f76719y);
        canvas.drawCircle(f3, dp, this.f76717w, getPaint());
        if (this.N) {
            getPaint().setColor(this.B);
            getPaint().setTextSize(this.A);
            String minProgressText = getMinProgressText();
            float fMeasureText = getPaint().measureText(minProgressText);
            Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
            String maxProgressText = getMaxProgressText();
            float fMeasureText2 = getPaint().measureText(maxProgressText);
            Paint.FontMetrics fontMetrics2 = getPaint().getFontMetrics();
            float f4 = f - (fMeasureText / 2.0f);
            float f5 = f3 - (fMeasureText2 / 2.0f);
            if (f4 + fMeasureText > f5) {
                f4 = f - fMeasureText;
            } else {
                f3 = f5;
            }
            canvas.drawText(minProgressText, f4, fontMetrics.descent - fontMetrics.ascent, getPaint());
            canvas.drawText(maxProgressText, f3, fontMetrics2.descent - fontMetrics2.ascent, getPaint());
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int size = View.MeasureSpec.getSize(i2);
        getPaint().setTextSize(this.A);
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        float f = fontMetrics.bottom - fontMetrics.top;
        this.P = f;
        float f3 = 2;
        int dp = (int) (f + (this.f76717w * f3) + UtlisKt.getDp(19.5f));
        this.T = j(this.S, (size - getPaddingStart()) - getPaddingEnd(), (this.f76717w * f3) + UtlisKt.getDp(12.5f));
        setMeasuredDimension(size, dp);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isEnabled()) {
            return false;
        }
        int action = event.getAction();
        if (action == 0) {
            Bitmap bitmap = this.T;
            int height = bitmap != null ? bitmap.getHeight() : 0;
            float dp = this.P + UtlisKt.getDp(13.5f) + (this.f76716v / 2.0f);
            float f = height / 2;
            if (event.getY() <= dp - f || event.getY() >= dp + f) {
                return false;
            }
            return g(event.getX());
        }
        if (action == 1 || action == 2 || action == 3) {
            float paddingStart = getPaddingStart() + this.f76716v;
            float width = (getWidth() - paddingStart) - (getPaddingEnd() + this.f76717w);
            if (this.Q == 1) {
                float x2 = event.getX() - paddingStart;
                int i2 = this.H;
                int i3 = (int) ((x2 / (width / (i2 - r6))) + this.G);
                if (i3 < this.W) {
                    setMinProgress(i3);
                }
            } else {
                float x5 = event.getX() - paddingStart;
                int i5 = this.H;
                int i6 = (int) ((x5 / (width / (i5 - r6))) + this.G);
                if (i6 > this.f76714k0) {
                    setMaxProgress(i6);
                }
            }
            invalidate();
            if (event.getAction() == 2) {
                f(1);
            } else {
                f(2);
            }
            if (event.getAction() != 2) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        return super.onTouchEvent(event);
    }

    public final void setConfig(@NotNull final Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        post(new Runnable() { // from class: com.govee.base_h71xx.base.view.h1
            @Override // java.lang.Runnable
            public final void run() {
                H71xxRangeSeekBar.k(config, this);
            }
        });
    }

    public final void setProgressChangeListener(@Nullable Function4<? super Range, ? super RangeF, ? super Integer, ? super Integer, Unit> function4) {
        this.V = function4;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public H71xxRangeSeekBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ H71xxRangeSeekBar(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public H71xxRangeSeekBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76711c = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.f1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return H71xxRangeSeekBar.e();
            }
        });
        this.f76712d = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.g1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return H71xxRangeSeekBar.i();
            }
        });
        this.f = Color.parseColor("#FFBBE1FF");
        this.f76713g = Color.parseColor("#FF0089FF");
        this.f76715p = UtlisKt.getDp(5.0f);
        this.f76716v = UtlisKt.getDp(12.0f);
        this.f76717w = UtlisKt.getDp(9.0f);
        this.f76718x = Color.parseColor("#FFE6E6E6");
        this.f76719y = Color.parseColor("#FFFFFFFF");
        this.f76720z = Color.parseColor("#FF00ACE7");
        this.A = UtlisKt.getDp(14.0f);
        this.B = Color.parseColor("#FF666666");
        this.H = 100;
        this.L = 1;
        this.M = "";
        this.N = true;
        this.Q = 1;
        this.R = R.drawable.new_control_slider_shidu;
        this.W = 100;
        this.f76714k0 = this.G;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.govee.base_h71xx.R.styleable.H71xxRangeSeekBar);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f = typedArrayObtainStyledAttributes.getColor(com.govee.base_h71xx.R.styleable.H71xxRangeSeekBar_rsbStartColor, this.f);
        this.f76713g = typedArrayObtainStyledAttributes.getColor(com.govee.base_h71xx.R.styleable.H71xxRangeSeekBar_rsbEndColor, this.f76713g);
        this.f76715p = typedArrayObtainStyledAttributes.getDimension(com.govee.base_h71xx.R.styleable.H71xxRangeSeekBar_rsbBgHeight, this.f76715p);
        this.f76716v = typedArrayObtainStyledAttributes.getDimension(com.govee.base_h71xx.R.styleable.H71xxRangeSeekBar_rsbBallOutRadius, this.f76716v);
        this.f76717w = typedArrayObtainStyledAttributes.getDimension(com.govee.base_h71xx.R.styleable.H71xxRangeSeekBar_rsbBallInnerRadius, this.f76717w);
        this.f76718x = typedArrayObtainStyledAttributes.getColor(com.govee.base_h71xx.R.styleable.H71xxRangeSeekBar_rsbBallOutColor, this.f76718x);
        this.f76719y = typedArrayObtainStyledAttributes.getColor(com.govee.base_h71xx.R.styleable.H71xxRangeSeekBar_rsbBallInnerColor, this.f76719y);
        this.f76720z = typedArrayObtainStyledAttributes.getColor(com.govee.base_h71xx.R.styleable.H71xxRangeSeekBar_rsbBallSelectColor, this.f76720z);
        this.A = typedArrayObtainStyledAttributes.getDimension(com.govee.base_h71xx.R.styleable.H71xxRangeSeekBar_rsbTextSize, this.A);
        this.B = typedArrayObtainStyledAttributes.getColor(com.govee.base_h71xx.R.styleable.H71xxRangeSeekBar_rsbTextColor, this.B);
        this.G = typedArrayObtainStyledAttributes.getInt(com.govee.base_h71xx.R.styleable.H71xxRangeSeekBar_rsbMinValue, this.G);
        this.H = typedArrayObtainStyledAttributes.getInt(com.govee.base_h71xx.R.styleable.H71xxRangeSeekBar_rsbMaxValue, this.H);
        this.L = typedArrayObtainStyledAttributes.getInt(com.govee.base_h71xx.R.styleable.H71xxRangeSeekBar_rsbProgressFactor, this.L);
        String string = typedArrayObtainStyledAttributes.getString(com.govee.base_h71xx.R.styleable.H71xxRangeSeekBar_rsbTextSuffix);
        this.M = string == null ? this.M : string;
        this.N = typedArrayObtainStyledAttributes.getBoolean(com.govee.base_h71xx.R.styleable.H71xxRangeSeekBar_rsbShowText, this.N);
        this.R = typedArrayObtainStyledAttributes.getResourceId(com.govee.base_h71xx.R.styleable.H71xxRangeSeekBar_rsbSlider, this.R);
        setMaxProgress(typedArrayObtainStyledAttributes.getInt(com.govee.base_h71xx.R.styleable.H71xxRangeSeekBar_rsbMaxProgress, this.H));
        setMinProgress(typedArrayObtainStyledAttributes.getInt(com.govee.base_h71xx.R.styleable.H71xxRangeSeekBar_rsbMinProgress, this.G));
        this.S = BitmapFactory.decodeResource(getResources(), this.R);
        typedArrayObtainStyledAttributes.recycle();
    }
}