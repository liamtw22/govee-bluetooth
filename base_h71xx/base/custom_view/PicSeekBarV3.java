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

@SourceDebugExtension({"SMAP\nPicSeekBarV3.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PicSeekBarV3.kt\ncom/govee/base_h71xx/base/custom_view/PicSeekBarV3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,406:1\n1#2:407\n*E\n"})
/* loaded from: classes9.dex */
public final class PicSeekBarV3 extends View implements ISkinView {

    @NotNull
    public static final Companion k1 = new Companion(null);
    public static final int l1 = 1;
    public static final int m1 = 2;
    public static final int n1 = 3;
    private int A;
    private int B;
    private int G;
    private int H;
    private boolean L;
    private boolean M;

    @NotNull
    private String N;
    private boolean P;

    @NotNull
    private final Paint Q;

    @NotNull
    private final Paint R;

    @Nullable
    private Function2<? super Integer, ? super Integer, Unit> S;
    private boolean T;
    private boolean V;
    private int V0;
    private float W;

    /* renamed from: c, reason: collision with root package name */
    private int f76206c;

    /* renamed from: d, reason: collision with root package name */
    private int f76207d;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private int f76208g;
    private int j1;

    /* renamed from: k0, reason: collision with root package name */
    private float f76209k0;

    /* renamed from: p, reason: collision with root package name */
    private int f76210p;

    /* renamed from: v, reason: collision with root package name */
    private int f76211v;

    /* renamed from: w, reason: collision with root package name */
    private int f76212w;

    /* renamed from: x, reason: collision with root package name */
    private int f76213x;

    /* renamed from: y, reason: collision with root package name */
    private int f76214y;

    /* renamed from: z, reason: collision with root package name */
    private int f76215z;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ PicSeekBarV3(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    private final void a(Canvas canvas, int i2, float f) {
        String str = getRealPercent() + this.N;
        float fMeasureText = this.R.measureText(str);
        Paint.FontMetrics fontMetrics = this.R.getFontMetrics();
        float f3 = (fontMetrics.descent - fontMetrics.ascent) + 0.5f;
        float width = ((this.f76215z * i2) / this.f76214y) + f;
        if (this.M) {
            width = getWidth() / 2;
        }
        float f4 = fMeasureText / 2;
        canvas.drawText(str, RangesKt.coerceAtMost(RangesKt.coerceAtLeast(width, f4), getWidth() - f4), f3, this.R);
    }

    private final void b(int i2, int i3, Canvas canvas, float f, float f3, float f4) {
        float f5 = ((this.f76215z * i2) / this.f76214y) + f4;
        float height = (getHeight() - (i3 / 2)) - getPaddingBottom();
        this.Q.setColor(this.f76213x);
        canvas.drawCircle(f5, height, f3, this.Q);
        this.Q.setColor(this.f76212w);
        canvas.drawCircle(f5, height, f, this.Q);
    }

    private final float c(int i2) {
        return (AppUtil.getScreenWidth() * i2) / this.f76208g;
    }

    private final boolean d(int i2) {
        return i2 >= getPaddingLeft() && i2 <= getWidth() - getPaddingRight();
    }

    @SuppressLint({"CustomViewStyleable"})
    private final void e(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.PicSeekBar);
        this.f76206c = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PicSeekBar_picSeekBar_drawable_bg, this.f76206c);
        this.f76207d = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_bg_h, this.f76207d);
        this.f = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_bg_w, this.f);
        this.f76208g = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_design_width, this.f76208g);
        this.f76210p = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_thumb_inside_radius, this.f76210p);
        this.f76211v = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_thumb_outside_radius, this.f76211v);
        this.f76212w = typedArrayObtainStyledAttributes.getColor(R.styleable.PicSeekBar_picSeekBar_color_thumb_inside_radius, this.f76212w);
        this.f76213x = typedArrayObtainStyledAttributes.getColor(R.styleable.PicSeekBar_picSeekBar_color_thumb_outside_radius, this.f76213x);
        this.f76214y = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_max, this.f76214y);
        this.f76215z = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_cur_progress, this.f76215z);
        this.A = typedArrayObtainStyledAttributes.getColor(R.styleable.PicSeekBar_picSeekBar_color_percentStr_text, this.A);
        this.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.PicSeekBar_picSeekBar_dimen_percentStr_text_size, this.B);
        this.G = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_percentStr_max, this.G);
        this.H = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_percentStr_min, this.H);
        this.L = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PicSeekBar_picSeekBar_boolean_percentStr_range, false);
        this.M = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PicSeekBar_picSeekBar_boolean_percentStr_center, false);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.PicSeekBar_picSeekBar_dimen_percentStr_unity);
        if (string == null) {
            string = "";
        }
        this.N = string;
        typedArrayObtainStyledAttributes.recycle();
        f();
    }

    private final void f() {
        this.R.setColor(this.A);
        this.R.setTextSize(this.B);
        this.R.setTextAlign(Paint.Align.CENTER);
        this.W = c(this.f76211v);
        this.f76209k0 = c(this.f76210p);
        this.V0 = (int) c(this.f76207d);
        this.j1 = (int) c(this.f);
    }

    private final Bitmap h(Bitmap bitmap, int i2, int i3) {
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

    private final void i(int i2) {
        this.T = true;
        k((i2 * this.f76214y) / (getWidth() - (((int) this.W) * 2)));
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
                        this.f76212w = ResUtil.getColor(iIntValue);
                    }
                } else if (str.equals("picSeekBar_color_thumb_outside_radius")) {
                    this.f76213x = ResUtil.getColor(iIntValue);
                }
            } else if (str.equals("picSeekBar_color_percentStr_text")) {
                this.A = ResUtil.getColor(iIntValue);
            }
        }
        this.R.setColor(this.A);
        this.R.setTextSize(this.B);
        this.R.setTextAlign(Paint.Align.CENTER);
        invalidate();
    }

    public final boolean g() {
        return this.P;
    }

    public final int getBgH() {
        return this.V0;
    }

    public final int getBgW() {
        return this.j1;
    }

    public final float getInRadius() {
        return this.f76209k0;
    }

    public final float getOutRadius() {
        return this.W;
    }

    public final int getProgressMax() {
        return this.f76214y;
    }

    public final int getRealPercent() {
        int i2 = this.G;
        int i3 = this.H;
        int i5 = i2 - i3;
        return RangesKt.coerceAtMost(RangesKt.coerceAtLeast(MathKt.roundToInt(this.L ? (((i5 * this.f76215z) * 1.0f) / this.f76214y) + i3 : (((i5 + 1) * this.f76215z) * 1.0f) / this.f76214y), this.H), this.G);
    }

    public final int getTextPercentMax() {
        return this.G;
    }

    public final int getTextPercentMin() {
        return this.H;
    }

    @NotNull
    public final String getUnity() {
        return this.N;
    }

    public final void j(int i2) {
        int i3 = this.G;
        int i5 = this.H;
        int i6 = i3 - i5;
        boolean z2 = this.L;
        int i7 = z2 ? ((i2 - i5) * this.f76214y) / i6 : (i2 * this.f76214y) / (i6 + 1);
        if (!z2) {
            i7 -= (this.f76214y / (i6 + 1)) / 2;
        }
        k(i7);
    }

    public final void k(int i2) {
        this.f76215z = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(i2, 0), this.f76214y);
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = 2;
        float width = ((getWidth() - this.j1) - (this.W * f)) / f;
        float height = (getHeight() - this.V0) - getPaddingBottom();
        Bitmap bitmapWithTheme = ResUtil.getBitmapWithTheme(this.f76206c);
        Bitmap bitmapH = bitmapWithTheme != null ? h(bitmapWithTheme, this.j1, this.V0) : null;
        if (bitmapH != null) {
            canvas.drawBitmap(bitmapH, this.W + width, height, this.Q);
        }
        float f3 = this.W;
        float f4 = width + (f * f3);
        int i2 = this.j1 - (((int) f3) * 2);
        b(i2, this.V0, canvas, this.f76209k0, f3, f4);
        a(canvas, i2, f4);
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
        int action = event.getAction();
        UtlisKt.loge("PicSeekBar", "onTouchEvent: action = " + action + "; isCanTouch: " + this.V + "; eventX: " + x2);
        if (action == 0) {
            this.V = d(x2);
            if (!d(x2)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                return false;
            }
            i(x2);
            Function2<? super Integer, ? super Integer, Unit> function2 = this.S;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(this.f76215z), 1);
            }
            i(x2);
        } else if (action == 1) {
            if (this.V) {
                i(x2);
                Function2<? super Integer, ? super Integer, Unit> function22 = this.S;
                if (function22 != null) {
                    function22.invoke(Integer.valueOf(this.f76215z), 3);
                }
            } else {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            this.T = false;
        } else if (action != 2) {
            if (action == 3) {
                if (this.V) {
                    i(x2);
                    Function2<? super Integer, ? super Integer, Unit> function23 = this.S;
                    if (function23 != null) {
                        function23.invoke(Integer.valueOf(this.f76215z), 3);
                    }
                }
                this.T = false;
            }
        } else if (this.V && d(x2)) {
            i(x2);
            Function2<? super Integer, ? super Integer, Unit> function24 = this.S;
            if (function24 != null) {
                function24.invoke(Integer.valueOf(this.f76215z), 2);
            }
        }
        return true;
    }

    public final void setBgH(int i2) {
        this.V0 = i2;
    }

    public final void setBgW(int i2) {
        this.j1 = i2;
    }

    public final void setFaq(boolean z2) {
        this.P = z2;
    }

    public final void setInRadius(float f) {
        this.f76209k0 = f;
    }

    public final void setListener(@NotNull Function2<? super Integer, ? super Integer, Unit> seeBarListener) {
        Intrinsics.checkNotNullParameter(seeBarListener, "seeBarListener");
        this.S = seeBarListener;
    }

    public final void setOutRadius(float f) {
        this.W = f;
    }

    public final void setProgressMax(int i2) {
        this.f76214y = i2;
    }

    public final void setTextPercentMax(int i2) {
        this.G = i2;
    }

    public final void setTextPercentMin(int i2) {
        this.H = i2;
    }

    public final void setUnity(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.N = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PicSeekBarV3(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76206c = com.govee.ui.R.mipmap.new_control_gear_slider9;
        this.f76207d = 4;
        this.f = 296;
        this.f76208g = 375;
        this.f76210p = 9;
        this.f76211v = 12;
        this.f76212w = ResUtil.getColor(com.govee.ui.R.color.ui_seekbar_btn_style_5);
        this.f76213x = ResUtil.getColor(com.govee.ui.R.color.ui_seekbar_btn_style_5_stroke);
        this.f76214y = 100;
        this.A = ResUtil.getColor(com.govee.ui.R.color.FF666666);
        this.B = (int) c(14);
        this.G = 100;
        this.N = "";
        this.P = true;
        this.Q = new Paint(1);
        this.R = new Paint(1);
        this.W = c(this.f76211v);
        this.f76209k0 = c(this.f76210p);
        this.V0 = (int) c(this.f76207d);
        this.j1 = (int) c(this.f);
        if (attributeSet != null) {
            e(attributeSet);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PicSeekBarV3(@NotNull Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PicSeekBarV3(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PicSeekBarV3(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}