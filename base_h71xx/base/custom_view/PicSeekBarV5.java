package com.govee.base_h71xx.base.custom_view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.utils.UtlisKt;
import com.ihoment.base2app.skinv2.ISkinView;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.ResUtil;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nPicSeekBarV5.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PicSeekBarV5.kt\ncom/govee/base_h71xx/base/custom_view/PicSeekBarV5\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,511:1\n1#2:512\n*E\n"})
/* loaded from: classes9.dex */
public final class PicSeekBarV5 extends View implements ISkinView {

    /* renamed from: s1, reason: collision with root package name */
    @NotNull
    public static final Companion f76232s1 = new Companion(null);

    /* renamed from: t1, reason: collision with root package name */
    public static final int f76233t1 = 1;
    public static final int u1 = 2;

    /* renamed from: v1, reason: collision with root package name */
    public static final int f76234v1 = 3;
    private int A;
    private int B;
    private int G;
    private int H;
    private int L;
    private int M;
    private int N;
    private int P;
    private int Q;
    private boolean R;
    private boolean S;

    @NotNull
    private String T;
    private boolean V;

    @Nullable
    private Function2<? super Integer, ? super Integer, Unit> V0;

    @NotNull
    private final Paint W;

    /* renamed from: c, reason: collision with root package name */
    private int f76235c;

    /* renamed from: d, reason: collision with root package name */
    private int f76236d;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private int f76237g;
    private boolean j1;

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    private final Paint f76238k0;
    private boolean k1;
    private float l1;
    private float m1;
    private int n1;
    private int o1;

    /* renamed from: p, reason: collision with root package name */
    private int f76239p;
    private int p1;

    /* renamed from: q1, reason: collision with root package name */
    private float f76240q1;

    /* renamed from: r1, reason: collision with root package name */
    private float f76241r1;

    /* renamed from: v, reason: collision with root package name */
    private int f76242v;

    /* renamed from: w, reason: collision with root package name */
    private int f76243w;

    /* renamed from: x, reason: collision with root package name */
    private int f76244x;

    /* renamed from: y, reason: collision with root package name */
    private int f76245y;

    /* renamed from: z, reason: collision with root package name */
    private int f76246z;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ PicSeekBarV5(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    private final void a(Canvas canvas, int i2, float f) {
        String str = getRealPercent() + this.T;
        float fMeasureText = this.f76238k0.measureText(str);
        Paint.FontMetrics fontMetrics = this.f76238k0.getFontMetrics();
        float f3 = (fontMetrics.descent - fontMetrics.ascent) + 0.5f;
        float width = ((this.L * i2) / this.H) + f;
        if (this.S) {
            width = getWidth() / 2;
        }
        float f4 = fMeasureText / 2;
        canvas.drawText(str, RangesKt.coerceAtMost(RangesKt.coerceAtLeast(width, f4), getWidth() - f4), f3, this.f76238k0);
    }

    private final void b(int i2, int i3, Canvas canvas, float f, float f3, float f4) {
        float f5 = ((this.L * i2) / this.H) + f4;
        float height = (getHeight() - (i3 / 2)) - getPaddingBottom();
        this.W.setColor(this.G);
        canvas.drawCircle(f5, height, f3, this.W);
        this.W.setColor(this.B);
        canvas.drawCircle(f5, height, f, this.W);
    }

    private final float c(int i2) {
        return (AppUtil.getScreenWidth() * i2) / this.f76245y;
    }

    private final boolean d(int i2, int i3) {
        if (i2 < getPaddingLeft() + this.f76244x + this.f76242v || i2 > ((getWidth() - getPaddingRight()) - this.f76242v) - this.f76244x) {
            return false;
        }
        float f = i3;
        float f3 = this.f76241r1;
        int i5 = this.f76243w;
        return f >= f3 - (((float) i5) * 0.5f) && f <= f3 + (((float) i5) * 1.5f);
    }

    private final boolean e(int i2, int i3) {
        if (i2 < getPaddingLeft() || i2 > getWidth() - getPaddingRight()) {
            return false;
        }
        float f = i3;
        float f3 = this.f76241r1;
        int i5 = this.f76243w;
        return f >= f3 - (((float) i5) * 0.5f) && f <= f3 + (((float) i5) * 1.5f);
    }

    private final boolean f(int i2, int i3) {
        float f = i2;
        float f3 = this.f76240q1;
        float f4 = this.l1;
        int i5 = this.o1;
        float f5 = f3 + f4 + i5;
        int i6 = this.f76244x;
        if (f < f5 + i6 || f > f3 + f4 + i5 + i6 + this.f76242v) {
            return false;
        }
        float f6 = i3;
        float f7 = this.f76241r1;
        return f6 >= f7 && f6 <= f7 + ((float) this.f76243w);
    }

    private final boolean g(int i2, int i3) {
        float f = i2;
        float f3 = this.f76240q1;
        float f4 = this.l1;
        float f5 = (f3 + f4) - this.f76242v;
        int i5 = this.f76244x;
        if (f < f5 - i5 || f > (f3 + f4) - i5) {
            return false;
        }
        float f6 = i3;
        float f7 = this.f76241r1;
        return f6 >= f7 && f6 <= f7 + ((float) this.f76243w);
    }

    @SuppressLint({"CustomViewStyleable"})
    private final void h(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.PicSeekBar);
        this.f76235c = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PicSeekBar_picSeekBar_drawable_bg, this.f76235c);
        this.f76236d = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_bg_h, this.f76236d);
        this.f = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_bg_w, this.f);
        this.f76245y = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_design_width, this.f76245y);
        this.f76246z = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_thumb_inside_radius, this.f76246z);
        this.A = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_thumb_outside_radius, this.A);
        this.B = typedArrayObtainStyledAttributes.getColor(R.styleable.PicSeekBar_picSeekBar_color_thumb_inside_radius, this.B);
        this.G = typedArrayObtainStyledAttributes.getColor(R.styleable.PicSeekBar_picSeekBar_color_thumb_outside_radius, this.G);
        this.H = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_max, this.H);
        this.L = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_cur_progress, this.L);
        this.M = typedArrayObtainStyledAttributes.getColor(R.styleable.PicSeekBar_picSeekBar_color_percentStr_text, this.M);
        this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.PicSeekBar_picSeekBar_dimen_percentStr_text_size, this.N);
        this.P = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_percentStr_max, this.P);
        this.Q = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_percentStr_min, this.Q);
        this.R = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PicSeekBar_picSeekBar_boolean_percentStr_range, false);
        this.S = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PicSeekBar_picSeekBar_boolean_percentStr_center, false);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.PicSeekBar_picSeekBar_dimen_percentStr_unity);
        if (string == null) {
            string = "";
        }
        this.T = string;
        typedArrayObtainStyledAttributes.recycle();
        i();
    }

    private final void i() {
        this.f76238k0.setColor(this.M);
        this.f76238k0.setTextSize(this.N);
        this.f76238k0.setTextAlign(Paint.Align.CENTER);
        this.l1 = c(this.A);
        this.m1 = c(this.f76246z);
        this.n1 = (int) c(this.f76236d);
        this.o1 = (int) c(this.f);
        this.f76242v = (int) c(this.f76242v);
        this.f76243w = (int) c(this.f76243w);
        this.f76244x = (int) c(this.f76244x);
    }

    private final Bitmap k(Bitmap bitmap, int i2, int i3) {
        if (bitmap == null) {
            return null;
        }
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
        return Bitmap.createBitmap(bitmap, 0, 0, i5, i6, matrix, true);
    }

    private final void l(int i2, boolean z2) {
        this.j1 = true;
        n((int) (((i2 - this.f76240q1) * this.H) / this.o1), z2);
    }

    private final void n(int i2, boolean z2) {
        int iCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(i2, 0), this.H);
        this.L = iCoerceAtMost;
        if (!z2) {
            this.p1 = iCoerceAtMost;
        }
        invalidate();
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
                        this.B = ResUtil.getColor(iIntValue);
                    }
                } else if (str.equals("picSeekBar_color_thumb_outside_radius")) {
                    this.G = ResUtil.getColor(iIntValue);
                }
            } else if (str.equals("picSeekBar_color_percentStr_text")) {
                this.M = ResUtil.getColor(iIntValue);
            }
        }
        this.f76238k0.setColor(this.M);
        this.f76238k0.setTextSize(this.N);
        this.f76238k0.setTextAlign(Paint.Align.CENTER);
        invalidate();
    }

    public final int getBgH() {
        return this.n1;
    }

    public final int getBgW() {
        return this.o1;
    }

    public final float getInRadius() {
        return this.m1;
    }

    public final float getOutRadius() {
        return this.l1;
    }

    public final int getProgressMax() {
        return this.H;
    }

    public final int getRealPercent() {
        int i2 = this.P;
        int i3 = this.Q;
        int i5 = i2 - i3;
        return RangesKt.coerceAtMost(RangesKt.coerceAtLeast(MathKt.roundToInt(this.R ? (((i5 * this.L) * 1.0f) / this.H) + i3 : (((i5 + 1) * this.L) * 1.0f) / this.H), this.Q), this.P);
    }

    public final int getTextPercentMax() {
        return this.P;
    }

    public final int getTextPercentMin() {
        return this.Q;
    }

    @NotNull
    public final String getUnity() {
        return this.T;
    }

    public final boolean j() {
        return this.V;
    }

    public final void m(int i2) {
        int i3 = this.P;
        int i5 = this.Q;
        int i6 = i3 - i5;
        boolean z2 = this.R;
        int i7 = z2 ? ((i2 - i5) * this.H) / i6 : (i2 * this.H) / (i6 + 1);
        if (!z2) {
            i7 -= (this.H / (i6 + 1)) / 2;
        }
        n(i7, false);
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = 2;
        float width = (getWidth() - this.o1) - (this.l1 * f);
        int i2 = this.f76244x;
        this.f76240q1 = (((width - (i2 * 2)) - (r4 * 2)) / f) + i2 + this.f76242v;
        float height = ((getHeight() - this.n1) - getPaddingBottom()) - ((int) c(2));
        Bitmap bitmapWithTheme = ResUtil.getBitmapWithTheme(this.f76235c);
        Bitmap bitmapK = bitmapWithTheme != null ? k(bitmapWithTheme, this.o1, this.n1) : null;
        if (bitmapK != null) {
            canvas.drawBitmap(bitmapK, this.f76240q1 + this.l1, height, this.W);
        }
        float f3 = this.f76240q1;
        float f4 = this.l1;
        float f5 = f3 + (f * f4);
        int i3 = this.o1 - (((int) f4) * 2);
        b(i3, this.n1, canvas, this.m1, f4, f5);
        a(canvas, i3, f5);
        float f6 = ((this.f76240q1 + this.l1) - this.f76242v) - this.f76244x;
        this.f76241r1 = getHeight() - this.f76243w;
        Bitmap bitmapWithTheme2 = ResUtil.getBitmapWithTheme(this.f76237g);
        Bitmap bitmapK2 = bitmapWithTheme2 != null ? k(bitmapWithTheme2, this.f76242v, this.f76243w) : null;
        if (bitmapK2 != null) {
            canvas.drawBitmap(bitmapK2, f6, this.f76241r1, this.W);
        }
        float f7 = this.f76240q1 + this.l1 + this.o1 + this.f76244x;
        Bitmap bitmapWithTheme3 = ResUtil.getBitmapWithTheme(this.f76239p);
        Bitmap bitmapK3 = bitmapWithTheme3 != null ? k(bitmapWithTheme3, this.f76242v, this.f76243w) : null;
        if (bitmapK3 != null) {
            canvas.drawBitmap(bitmapK3, f7, this.f76241r1, this.W);
        }
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isEnabled()) {
            return super.onTouchEvent(event);
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        int x2 = (int) event.getX();
        int y2 = (int) event.getY();
        int action = event.getAction();
        UtlisKt.loge("PicSeekBar", "onTouchEvent: action = " + action + "; isCanTouch: " + this.k1 + "; eventX: " + x2);
        if (action == 0) {
            boolean zD = d(x2, y2);
            this.k1 = zD;
            if (zD) {
                l(x2, true);
                Function2<? super Integer, ? super Integer, Unit> function2 = this.V0;
                if (function2 != null) {
                    function2.invoke(Integer.valueOf(this.L), 1);
                }
            } else if (f(x2, y2)) {
                this.f76239p = com.govee.ui.R.mipmap.new_bbq_detail_popup_btn_add_press;
                invalidate();
            } else if (g(x2, y2)) {
                this.f76237g = com.govee.ui.R.mipmap.new_bbq_detail_popup_btn_minus_press;
                invalidate();
            }
        } else if (action == 1) {
            if (this.k1) {
                l(x2, false);
                Function2<? super Integer, ? super Integer, Unit> function22 = this.V0;
                if (function22 != null) {
                    function22.invoke(Integer.valueOf(this.L), 3);
                }
            } else if (f(x2, y2)) {
                this.f76239p = com.govee.ui.R.mipmap.new_bbq_detail_popup_btn_add;
                this.j1 = true;
                m(getRealPercent() + 1);
                Function2<? super Integer, ? super Integer, Unit> function23 = this.V0;
                if (function23 != null) {
                    function23.invoke(Integer.valueOf(this.L), 3);
                }
            } else if (g(x2, y2)) {
                this.f76237g = com.govee.ui.R.mipmap.new_bbq_detail_popup_btn_minus;
                this.j1 = true;
                m(getRealPercent() - 1);
                Function2<? super Integer, ? super Integer, Unit> function24 = this.V0;
                if (function24 != null) {
                    function24.invoke(Integer.valueOf(this.L), 3);
                }
            } else {
                getParent().requestDisallowInterceptTouchEvent(false);
                n(this.p1, false);
            }
            this.j1 = false;
        } else if (action != 2) {
            if (action == 3) {
                if (this.k1) {
                    l(x2, false);
                    Function2<? super Integer, ? super Integer, Unit> function25 = this.V0;
                    if (function25 != null) {
                        function25.invoke(Integer.valueOf(this.L), 3);
                    }
                } else {
                    n(this.p1, false);
                }
                this.j1 = false;
            }
        } else if (this.k1 && e(x2, y2)) {
            l(x2, true);
            Function2<? super Integer, ? super Integer, Unit> function26 = this.V0;
            if (function26 != null) {
                function26.invoke(Integer.valueOf(this.L), 2);
            }
        } else {
            getParent().requestDisallowInterceptTouchEvent(false);
            this.k1 = false;
            n(this.p1, false);
            Function2<? super Integer, ? super Integer, Unit> function27 = this.V0;
            if (function27 != null) {
                function27.invoke(Integer.valueOf(this.p1), 2);
            }
        }
        return true;
    }

    public final void setBgH(int i2) {
        this.n1 = i2;
    }

    public final void setBgW(int i2) {
        this.o1 = i2;
    }

    public final void setFaq(boolean z2) {
        this.V = z2;
    }

    public final void setInRadius(float f) {
        this.m1 = f;
    }

    public final void setListener(@NotNull Function2<? super Integer, ? super Integer, Unit> seeBarListener) {
        Intrinsics.checkNotNullParameter(seeBarListener, "seeBarListener");
        this.V0 = seeBarListener;
    }

    public final void setOutRadius(float f) {
        this.l1 = f;
    }

    public final void setProgressMax(int i2) {
        this.H = i2;
    }

    public final void setTextPercentMax(int i2) {
        this.P = i2;
    }

    public final void setTextPercentMin(int i2) {
        this.Q = i2;
    }

    public final void setUnity(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.T = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PicSeekBarV5(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76235c = com.govee.ui.R.mipmap.new_control_gear_slider9;
        this.f76236d = 4;
        this.f = 296;
        this.f76237g = com.govee.ui.R.mipmap.new_bbq_detail_popup_btn_minus;
        this.f76239p = com.govee.ui.R.mipmap.new_bbq_detail_popup_btn_add;
        this.f76242v = 28;
        this.f76243w = 34;
        this.f76244x = 15;
        this.f76245y = 375;
        this.f76246z = 9;
        this.A = 12;
        this.B = ResUtil.getColor(com.govee.ui.R.color.ui_seekbar_btn_style_5);
        this.G = ResUtil.getColor(com.govee.ui.R.color.ui_seekbar_btn_style_5_stroke);
        this.H = 100;
        this.M = ResUtil.getColor(com.govee.ui.R.color.FF666666);
        this.N = (int) c(14);
        this.P = 100;
        this.T = "";
        this.V = true;
        this.W = new Paint(1);
        this.f76238k0 = new Paint(1);
        this.l1 = c(this.A);
        this.m1 = c(this.f76246z);
        this.n1 = (int) c(this.f76236d);
        this.o1 = (int) c(this.f);
        if (attributeSet != null) {
            h(attributeSet);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PicSeekBarV5(@NotNull Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PicSeekBarV5(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PicSeekBarV5(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}