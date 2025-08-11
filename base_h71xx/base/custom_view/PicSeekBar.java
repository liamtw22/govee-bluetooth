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

@SourceDebugExtension({"SMAP\nPicSeekBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PicSeekBar.kt\ncom/govee/base_h71xx/base/custom_view/PicSeekBar\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,386:1\n1#2:387\n*E\n"})
/* loaded from: classes9.dex */
public final class PicSeekBar extends View implements ISkinView {

    @NotNull
    public static final Companion V = new Companion(null);
    public static final int V0 = 3;
    public static final int W = 1;

    /* renamed from: k0, reason: collision with root package name */
    public static final int f76186k0 = 2;
    private int A;
    private int B;
    private int G;
    private int H;
    private boolean L;
    private boolean M;

    @NotNull
    private String N;

    @NotNull
    private final Paint P;

    @NotNull
    private final Paint Q;

    @Nullable
    private Function2<? super Integer, ? super Integer, Unit> R;
    private boolean S;
    private boolean T;

    /* renamed from: c, reason: collision with root package name */
    private int f76187c;

    /* renamed from: d, reason: collision with root package name */
    private int f76188d;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private int f76189g;

    /* renamed from: p, reason: collision with root package name */
    private int f76190p;

    /* renamed from: v, reason: collision with root package name */
    private int f76191v;

    /* renamed from: w, reason: collision with root package name */
    private int f76192w;

    /* renamed from: x, reason: collision with root package name */
    private int f76193x;

    /* renamed from: y, reason: collision with root package name */
    private int f76194y;

    /* renamed from: z, reason: collision with root package name */
    private int f76195z;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ PicSeekBar(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    private final void a(Canvas canvas, int i2, float f, float f3) {
        String str = getRealPercent() + this.N;
        this.P.measureText(str);
        Paint.FontMetrics fontMetrics = this.Q.getFontMetrics();
        float f4 = f + f3;
        float f5 = (fontMetrics.descent - fontMetrics.ascent) + 0.5f;
        float width = ((this.f76195z * i2) / this.f76194y) + f4;
        if (this.M) {
            width = getWidth() / 2;
        }
        canvas.drawText(str, RangesKt.coerceAtMost(RangesKt.coerceAtLeast(width, f4), getWidth() - f4), f5, this.Q);
    }

    private final void b(int i2, int i3, Canvas canvas, float f, float f3, float f4) {
        float f5 = ((this.f76195z * i2) / this.f76194y) + f3 + f4;
        float height = (getHeight() - (i3 / 2)) - getPaddingBottom();
        this.P.setColor(this.f76193x);
        canvas.drawCircle(f5, height, f3, this.P);
        this.P.setColor(this.f76192w);
        canvas.drawCircle(f5, height, f, this.P);
    }

    private final float c(int i2) {
        return (AppUtil.getScreenWidth() * i2) / this.f76189g;
    }

    private final boolean d(int i2) {
        return i2 >= getPaddingLeft() && i2 <= getWidth() - getPaddingRight();
    }

    private final void e(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.PicSeekBar);
        this.f76187c = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PicSeekBar_picSeekBar_drawable_bg, this.f76187c);
        this.f76188d = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_bg_h, this.f76188d);
        this.f = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_bg_w, this.f);
        this.f76189g = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_design_width, this.f76189g);
        this.f76190p = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_thumb_inside_radius, this.f76190p);
        this.f76191v = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_thumb_outside_radius, this.f76191v);
        this.f76192w = typedArrayObtainStyledAttributes.getColor(R.styleable.PicSeekBar_picSeekBar_color_thumb_inside_radius, this.f76192w);
        this.f76193x = typedArrayObtainStyledAttributes.getColor(R.styleable.PicSeekBar_picSeekBar_color_thumb_outside_radius, this.f76193x);
        this.f76194y = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_max, this.f76194y);
        this.f76195z = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_cur_progress, this.f76195z);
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
        this.Q.setColor(this.A);
        this.Q.setTextSize(this.B);
        this.Q.setTextAlign(Paint.Align.CENTER);
    }

    private final void h(int i2) {
        this.S = true;
        j((i2 * this.f76194y) / getWidth());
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
                        this.f76192w = ResUtil.getColor(iIntValue);
                    }
                } else if (str.equals("picSeekBar_color_thumb_outside_radius")) {
                    this.f76193x = ResUtil.getColor(iIntValue);
                }
            } else if (str.equals("picSeekBar_color_percentStr_text")) {
                this.A = ResUtil.getColor(iIntValue);
            }
        }
        f();
        invalidate();
    }

    @NotNull
    public final Bitmap g(@NotNull Bitmap bitmap, int i2, int i3) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i2 / width, i3 / height);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    public final int getRealPercent() {
        int i2 = this.G;
        int i3 = this.H;
        int i5 = i2 - i3;
        return RangesKt.coerceAtMost(RangesKt.coerceAtLeast(MathKt.roundToInt(this.L ? (((i5 * this.f76195z) * 1.0f) / this.f76194y) + i3 : (((i5 + 1) * this.f76195z) * 1.0f) / this.f76194y), this.H), this.G);
    }

    public final void i(int i2) {
        int i3 = this.G;
        int i5 = this.H;
        int i6 = i3 - i5;
        boolean z2 = this.L;
        int i7 = z2 ? ((i2 - i5) * this.f76194y) / i6 : (i2 * this.f76194y) / (i6 + 1);
        if (!z2) {
            i7 -= (this.f76194y / (i6 + 1)) / 2;
        }
        j(i7);
    }

    public final void j(int i2) {
        this.f76195z = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(i2, 0), this.f76194y);
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float fC = c(this.f76191v);
        float fC2 = c(this.f76190p);
        int iC = (int) c(this.f76188d);
        int iC2 = (int) c(this.f);
        float f = 2;
        float width = ((getWidth() - iC2) - (fC * f)) / f;
        float height = (getHeight() - iC) - getPaddingBottom();
        Bitmap bitmapWithTheme = ResUtil.getBitmapWithTheme(this.f76187c);
        Bitmap bitmapG = bitmapWithTheme != null ? g(bitmapWithTheme, iC2, iC) : null;
        if (bitmapG != null) {
            canvas.drawBitmap(bitmapG, width + fC, height, this.P);
        }
        b(iC2, iC, canvas, fC2, fC, width);
        a(canvas, iC2, fC, width);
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
        UtlisKt.loge("PicSeekBar", "onTouchEvent: action = " + action + "; isCanTouch: " + this.T + "; eventX: " + x2);
        if (action == 0) {
            this.T = d(x2);
            if (!d(x2)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                return false;
            }
            h(x2);
            Function2<? super Integer, ? super Integer, Unit> function2 = this.R;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(this.f76195z), 1);
            }
            h(x2);
        } else if (action == 1) {
            if (this.T) {
                h(x2);
                Function2<? super Integer, ? super Integer, Unit> function22 = this.R;
                if (function22 != null) {
                    function22.invoke(Integer.valueOf(this.f76195z), 3);
                }
            } else {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            this.S = false;
        } else if (action != 2) {
            if (action == 3) {
                if (this.T) {
                    h(x2);
                    Function2<? super Integer, ? super Integer, Unit> function23 = this.R;
                    if (function23 != null) {
                        function23.invoke(Integer.valueOf(this.f76195z), 3);
                    }
                }
                this.S = false;
            }
        } else if (this.T && d(x2)) {
            h(x2);
            Function2<? super Integer, ? super Integer, Unit> function24 = this.R;
            if (function24 != null) {
                function24.invoke(Integer.valueOf(this.f76195z), 2);
            }
        }
        return true;
    }

    public final void setListener(@NotNull Function2<? super Integer, ? super Integer, Unit> seeBarListener) {
        Intrinsics.checkNotNullParameter(seeBarListener, "seeBarListener");
        this.R = seeBarListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PicSeekBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76187c = com.govee.ui.R.mipmap.new_control_gear_slider9;
        this.f76188d = 4;
        this.f = 296;
        this.f76189g = 375;
        this.f76190p = 9;
        this.f76191v = 12;
        this.f76192w = ResUtil.getColor(com.govee.ui.R.color.ui_seekbar_btn_style_5);
        this.f76193x = ResUtil.getColor(com.govee.ui.R.color.ui_seekbar_btn_style_5_stroke);
        this.f76194y = 100;
        this.A = ResUtil.getColor(com.govee.ui.R.color.FF666666);
        this.B = (int) c(14);
        this.G = 100;
        this.N = "";
        this.P = new Paint(1);
        this.Q = new Paint(1);
        if (attributeSet != null) {
            e(attributeSet);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PicSeekBar(@NotNull Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PicSeekBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PicSeekBar(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}