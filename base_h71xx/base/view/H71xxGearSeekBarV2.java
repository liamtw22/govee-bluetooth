package com.govee.base_h71xx.base.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.dialog.AccessoriesDialog;
import com.govee.base_h71xx.utils.UtlisKt;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.ResUtil;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nH71xxGearSeekBarV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 H71xxGearSeekBarV2.kt\ncom/govee/base_h71xx/base/view/H71xxGearSeekBarV2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,520:1\n1#2:521\n*E\n"})
/* loaded from: classes9.dex */
public final class H71xxGearSeekBarV2 extends View {

    @NotNull
    public static final Companion F1 = new Companion(null);
    public static final int G1 = 1;
    public static final int H1 = 3;
    public static final int I1 = 1;
    private int A;

    @NotNull
    private ArrayList<Integer> A1;
    private final int B;
    private int B1;
    private int C1;
    private float D1;
    private float E1;
    private final int G;
    private final int H;
    private final int L;
    private final int M;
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
    private int f76695c;

    /* renamed from: d, reason: collision with root package name */
    private int f76696d;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private int f76697g;
    private int j1;

    /* renamed from: k0, reason: collision with root package name */
    private boolean f76698k0;
    private int k1;
    private int l1;
    private int m1;
    private int n1;
    private float o1;

    /* renamed from: p, reason: collision with root package name */
    private int f76699p;

    @NotNull
    private final Paint p1;

    /* renamed from: q1, reason: collision with root package name */
    @NotNull
    private final Paint f76700q1;

    /* renamed from: r1, reason: collision with root package name */
    @NotNull
    private final Paint f76701r1;

    /* renamed from: s1, reason: collision with root package name */
    @NotNull
    private final Paint f76702s1;

    /* renamed from: t1, reason: collision with root package name */
    @NotNull
    private final Paint f76703t1;

    @Nullable
    private Function2<? super Integer, ? super Integer, Unit> u1;

    /* renamed from: v, reason: collision with root package name */
    private int f76704v;

    /* renamed from: v1, reason: collision with root package name */
    private boolean f76705v1;

    /* renamed from: w, reason: collision with root package name */
    private final int f76706w;

    /* renamed from: w1, reason: collision with root package name */
    private boolean f76707w1;

    /* renamed from: x, reason: collision with root package name */
    private final int f76708x;

    @NotNull
    private RectF x1;

    /* renamed from: y, reason: collision with root package name */
    private final int f76709y;

    @NotNull
    private RectF y1;

    /* renamed from: z, reason: collision with root package name */
    private int f76710z;
    private int z1;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ H71xxGearSeekBarV2(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    private final int a(int i2) {
        float f = this.E1;
        float f3 = this.D1;
        float f4 = f - (f3 / 2);
        float f5 = i2;
        if (f5 <= f4) {
            return 1;
        }
        return RangesKt.coerceAtMost(this.C1, ((int) ((f5 - f4) / f3)) + 1);
    }

    private final void b(int i2, int i3, Canvas canvas) {
        this.y1.set(getPaddingStart(), getPaddingTop(), i2, i3);
        this.f76702s1.setColor(this.R);
        float f = i3 / 2;
        canvas.drawRoundRect(this.y1, f, f, this.f76702s1);
        c(i3, canvas);
    }

    private final void c(int i2, Canvas canvas) {
        float f;
        float f3;
        float fH = h(this.B);
        float fH2 = h(this.L);
        float fH3 = h(this.H);
        int i3 = this.C1;
        for (int i5 = 0; i5 < i3; i5++) {
            float f4 = i2;
            float f5 = 2;
            float f6 = (f4 - fH) / f5;
            float f7 = (f4 - fH2) / f5;
            if (i5 == 0 || i5 == 4 || i5 == this.C1 - 1) {
                f = this.E1 + (i5 * this.D1);
                f3 = fH / f5;
            } else {
                f = this.E1 + (i5 * this.D1);
                f3 = fH3 / f5;
            }
            float f8 = f - f3;
            if (i5 == 0) {
                Bitmap bitmapWithTheme = ResUtil.getBitmapWithTheme(this.f76695c);
                if (bitmapWithTheme != null) {
                    int i6 = (int) fH;
                    canvas.drawBitmap(k(bitmapWithTheme, i6, i6), f8, f6, (Paint) null);
                }
            } else if (i5 == 4) {
                Bitmap bitmapWithTheme2 = ResUtil.getBitmapWithTheme(this.f76696d);
                if (bitmapWithTheme2 != null) {
                    int i7 = (int) fH;
                    canvas.drawBitmap(k(bitmapWithTheme2, i7, i7), f8, f6, (Paint) null);
                }
            } else if (i5 == this.C1 - 1) {
                Bitmap bitmapWithTheme3 = ResUtil.getBitmapWithTheme(this.f);
                if (bitmapWithTheme3 != null) {
                    int i8 = (int) fH;
                    canvas.drawBitmap(k(bitmapWithTheme3, i8, i8), f8, f6, (Paint) null);
                }
            } else {
                this.p1.setColor(this.k1);
                RectF rectF = new RectF(f8, f7, f8 + fH3, f7 + fH2);
                float f9 = fH3 / f5;
                canvas.drawRoundRect(rectF, f9, f9, this.p1);
            }
        }
    }

    private final void d(Canvas canvas) {
        int i2 = this.C1;
        if (1 > i2) {
            return;
        }
        int i3 = 1;
        while (true) {
            String strValueOf = String.valueOf(i3);
            this.f76703t1.setTextSize(this.o1);
            float fMeasureText = this.f76703t1.measureText(strValueOf);
            Paint.FontMetrics fontMetrics = this.f76703t1.getFontMetrics();
            float f = fontMetrics.bottom;
            float f3 = 2;
            float fH = h(62) + (((f - fontMetrics.top) / f3) - f);
            float paddingStart = ((getPaddingStart() + this.E1) + ((i3 - 1) * this.D1)) - (fMeasureText / f3);
            int i5 = this.B1;
            if (i3 == i5) {
                this.f76703t1.setColor(i5 != 1 ? (i5 == 2 || i5 == 3 || i5 == 4 || i5 == 5) ? this.m1 : this.n1 : this.l1);
                this.f76703t1.setTypeface(Typeface.DEFAULT_BOLD);
            } else {
                this.f76703t1.setColor(this.k1);
                this.f76703t1.setTypeface(Typeface.DEFAULT);
            }
            canvas.drawText(strValueOf, paddingStart, fH, this.f76703t1);
            if (i3 == i2) {
                return;
            } else {
                i3++;
            }
        }
    }

    private final void e(int i2, int i3, Canvas canvas) {
        this.f76701r1.setStyle(Paint.Style.FILL);
        this.x1.set(getPaddingStart(), getPaddingTop(), i2 - ((this.C1 - this.B1) * this.D1), i3);
        this.f76701r1.setColor(this.f76698k0 ? this.V : this.W);
        float f = i3 / 2;
        canvas.drawRoundRect(this.x1, f, f, this.f76701r1);
        f(i3, canvas);
    }

    private final void f(int i2, Canvas canvas) {
        float f;
        float f3;
        float fH = h(this.B);
        float fH2 = h(this.L);
        float fH3 = h(this.H);
        this.f76700q1.setColor(this.f76698k0 ? this.V0 : this.j1);
        int i3 = this.B1;
        for (int i5 = 0; i5 < i3; i5++) {
            float f4 = i2;
            float f5 = 2;
            float f6 = (f4 - fH) / f5;
            float f7 = (f4 - fH2) / f5;
            if (i5 == 0 || i5 == 4 || i5 == this.C1 - 1) {
                f = this.E1 + (i5 * this.D1);
                f3 = fH / f5;
            } else {
                f = this.E1 + (i5 * this.D1);
                f3 = fH3 / f5;
            }
            float f8 = f - f3;
            if (i5 == 0) {
                Bitmap bitmapWithTheme = ResUtil.getBitmapWithTheme(this.f76697g);
                if (bitmapWithTheme != null) {
                    int i6 = (int) fH;
                    canvas.drawBitmap(k(bitmapWithTheme, i6, i6), f8, f6, (Paint) null);
                }
            } else if (i5 == 4) {
                Bitmap bitmapWithTheme2 = ResUtil.getBitmapWithTheme(this.f76699p);
                if (bitmapWithTheme2 != null) {
                    int i7 = (int) fH;
                    canvas.drawBitmap(k(bitmapWithTheme2, i7, i7), f8, f6, (Paint) null);
                }
            } else if (i5 == this.C1 - 1) {
                Bitmap bitmapWithTheme3 = ResUtil.getBitmapWithTheme(this.f76704v);
                if (bitmapWithTheme3 != null) {
                    int i8 = (int) fH;
                    canvas.drawBitmap(k(bitmapWithTheme3, i8, i8), f8, f6, (Paint) null);
                }
            } else {
                RectF rectF = new RectF(f8, f7, f8 + fH3, f7 + fH2);
                float f9 = fH3 / f5;
                canvas.drawRoundRect(rectF, f9, f9, this.f76700q1);
            }
        }
    }

    private final void g(int i2, Canvas canvas, float f) {
        float f3 = 2;
        float f4 = f * f3;
        float f5 = (i2 - f4) / f3;
        float f6 = this.E1;
        int i3 = this.B1;
        float f7 = (f6 + ((i3 - 1) * this.D1)) - f;
        Bitmap bitmapWithTheme = ResUtil.getBitmapWithTheme(i3 == 1 ? this.f76709y : (2 > i3 || i3 >= 6) ? this.f76706w : this.f76708x);
        if (bitmapWithTheme != null) {
            int i5 = (int) f4;
            Bitmap bitmapK = k(bitmapWithTheme, i5, i5);
            canvas.drawBitmap(bitmapK, f7, f5, this.p1);
            Log.i(AccessoriesDialog.f76288v, "drawThumb: x = " + getX() + " height: " + getHeight() + " / bgH: " + i2 + " / bitmapLast: " + bitmapK.getHeight());
        }
    }

    private final float h(int i2) {
        return (AppUtil.getScreenWidth() * i2) / this.Q;
    }

    private final boolean i(int i2) {
        return i2 >= getPaddingLeft() + (this.S * 2) && i2 <= getWidth() - getPaddingRight();
    }

    @SuppressLint({"CustomViewStyleable"})
    private final void j(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.GearSeekBar);
        this.f76710z = typedArrayObtainStyledAttributes.getInt(R.styleable.GearSeekBar_GearSeekBar_dimen_bg_h, this.f76710z);
        this.A = typedArrayObtainStyledAttributes.getInt(R.styleable.GearSeekBar_GearSeekBar_dimen_bg_w, this.A);
        this.Q = typedArrayObtainStyledAttributes.getInt(R.styleable.GearSeekBar_GearSeekBar_dimen_design_width, this.Q);
        this.S = typedArrayObtainStyledAttributes.getInt(R.styleable.GearSeekBar_GearSeekBar_dimen_thumb_inside_radius, this.S);
        this.T = typedArrayObtainStyledAttributes.getColor(R.styleable.GearSeekBar_GearSeekBar_color_thumb_inside_radius, this.T);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final Bitmap k(Bitmap bitmap, int i2, int i3) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i2 / width, i3 / height);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    private final void m(int i2) {
        int iA = a(RangesKt.coerceAtMost(getWidth() - getPaddingRight(), RangesKt.coerceAtLeast(0, i2)));
        this.B1 = iA;
        Log.i(AccessoriesDialog.f76288v, "updateProgress: eventX: " + i2 + " gearNum = " + iA + " progressRightX = " + this.z1);
        invalidate();
    }

    public final int getGearNum() {
        return this.B1;
    }

    public final void l(int i2) {
        this.B1 = RangesKt.coerceAtLeast(i2, 1);
        this.B1 = RangesKt.coerceAtMost(i2, this.C1);
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float fH = h(this.S);
        int iH = (int) h(this.f76710z);
        int iH2 = (int) h(this.A);
        float fH2 = h(this.M);
        this.E1 = fH2;
        this.D1 = (iH2 - (2 * fH2)) / (this.C1 - 1);
        b(iH2, iH, canvas);
        e(iH2, iH, canvas);
        d(canvas);
        g(iH, canvas, fH);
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
        Log.i(AccessoriesDialog.f76288v, "onTouchEvent: action + " + action + " + x = " + x2);
        if (action == 0) {
            Function2<? super Integer, ? super Integer, Unit> function2 = this.u1;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(this.B1), 1);
            }
            this.f76707w1 = i(x2);
            if (!i(x2)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                return false;
            }
            m(x2);
        } else if (action == 1) {
            if (this.f76707w1) {
                m(x2);
                Function2<? super Integer, ? super Integer, Unit> function22 = this.u1;
                if (function22 != null) {
                    function22.invoke(Integer.valueOf(this.B1), 3);
                }
            } else {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            this.f76705v1 = false;
        } else if (action != 2) {
            if (action == 3) {
                if (this.f76707w1) {
                    m(x2);
                    Function2<? super Integer, ? super Integer, Unit> function23 = this.u1;
                    if (function23 != null) {
                        function23.invoke(Integer.valueOf(this.B1), 3);
                    }
                }
                this.f76705v1 = false;
            }
        } else if (this.f76707w1 && i(x2)) {
            m(x2);
        }
        return true;
    }

    public final void setEnable(boolean z2) {
        this.f76698k0 = z2;
        invalidate();
    }

    public final void setGearNum(int i2) {
        this.B1 = i2;
    }

    public final void setListener(@NotNull Function2<? super Integer, ? super Integer, Unit> seeBarListener) {
        Intrinsics.checkNotNullParameter(seeBarListener, "seeBarListener");
        this.u1 = seeBarListener;
    }

    public final void setMaxGear(int i2) {
        this.C1 = i2;
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H71xxGearSeekBarV2(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76695c = com.govee.ui.R.mipmap.new_h7143_icon_huagan_1_unchoose;
        this.f76696d = com.govee.ui.R.mipmap.new_h7143_icon_huagan_5_unchoose;
        this.f = com.govee.ui.R.mipmap.new_h7143_icon_huagan_9_unchoose;
        this.f76697g = com.govee.ui.R.mipmap.new_h7143_icon_huagan_1_choose;
        this.f76699p = com.govee.ui.R.mipmap.new_h7143_icon_huagan_5_choose;
        this.f76704v = com.govee.ui.R.mipmap.new_h7143_icon_huagan_9_choose;
        int i3 = com.govee.ui.R.mipmap.new_h7160_zhishi_middle;
        this.f76706w = i3;
        this.f76708x = i3;
        this.f76709y = i3;
        this.f76710z = 40;
        this.A = 215;
        this.B = 20;
        this.G = 20;
        this.H = 2;
        this.L = 10;
        this.M = 20;
        this.N = 28;
        this.P = 47;
        this.Q = 375;
        this.R = ResUtil.getColor(com.govee.ui.R.color.ui_seekbar_style_10_1);
        this.S = 18;
        this.T = ResUtil.getColor(com.govee.ui.R.color.ui_seekbar_style_10_5);
        int i5 = com.govee.ui.R.color.ui_seekbar_style_10_2;
        this.V = ResUtil.getColor(i5);
        this.W = ResUtil.getColor(i5);
        this.f76698k0 = true;
        int i6 = com.govee.ui.R.color.ui_seekbar_style_10_3;
        this.V0 = ResUtil.getColor(i6);
        this.j1 = ResUtil.getColor(i6);
        this.k1 = ResUtil.getColor(com.govee.ui.R.color.font_style_223_1_textColor);
        int i7 = com.govee.ui.R.color.font_style_223_3_textColor;
        this.l1 = ResUtil.getColor(i7);
        this.m1 = ResUtil.getColor(i7);
        this.n1 = ResUtil.getColor(i7);
        this.o1 = UtlisKt.getDp(12.0f);
        this.p1 = new Paint(1);
        this.f76700q1 = new Paint(1);
        this.f76701r1 = new Paint(1);
        this.f76702s1 = new Paint(1);
        this.f76703t1 = new Paint(1);
        this.x1 = new RectF();
        this.y1 = new RectF();
        this.z1 = (int) h(this.S * 2);
        this.A1 = new ArrayList<>();
        this.B1 = 1;
        this.C1 = 9;
        if (attributeSet != null) {
            j(attributeSet);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public H71xxGearSeekBarV2(@NotNull Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public H71xxGearSeekBarV2(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ H71xxGearSeekBarV2(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}