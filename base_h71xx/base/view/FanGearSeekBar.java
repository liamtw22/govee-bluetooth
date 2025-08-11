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
import com.govee.base_h71xx.base.dialog.AccessoriesDialog;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.ui.R;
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

@SourceDebugExtension({"SMAP\nFanGearSeekBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FanGearSeekBar.kt\ncom/govee/base_h71xx/base/view/FanGearSeekBar\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,486:1\n1#2:487\n*E\n"})
/* loaded from: classes9.dex */
public final class FanGearSeekBar extends View {

    @NotNull
    public static final Companion A1 = new Companion(null);
    public static final int B1 = 1;
    public static final int C1 = 3;
    public static final int D1 = 1;
    private final int A;
    private final int B;
    private final int G;
    private int H;
    private int L;
    private int M;
    private int N;
    private int P;
    private int Q;
    private int R;
    private boolean S;
    private int T;
    private int V;

    @NotNull
    private final Paint V0;
    private int W;

    /* renamed from: c, reason: collision with root package name */
    private int f76676c;

    /* renamed from: d, reason: collision with root package name */
    private int f76677d;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private int f76678g;

    @NotNull
    private final Paint j1;

    /* renamed from: k0, reason: collision with root package name */
    private float f76679k0;

    @NotNull
    private final Paint k1;

    @NotNull
    private final Paint l1;

    @NotNull
    private final Paint m1;

    @Nullable
    private Function2<? super Integer, ? super Integer, Unit> n1;
    private boolean o1;

    /* renamed from: p, reason: collision with root package name */
    private final int f76680p;
    private boolean p1;

    /* renamed from: q1, reason: collision with root package name */
    @NotNull
    private RectF f76681q1;

    /* renamed from: r1, reason: collision with root package name */
    @NotNull
    private RectF f76682r1;

    /* renamed from: s1, reason: collision with root package name */
    private int f76683s1;

    /* renamed from: t1, reason: collision with root package name */
    @NotNull
    private ArrayList<Integer> f76684t1;
    private int u1;

    /* renamed from: v, reason: collision with root package name */
    private final int f76685v;

    /* renamed from: v1, reason: collision with root package name */
    private int f76686v1;

    /* renamed from: w, reason: collision with root package name */
    private int f76687w;

    /* renamed from: w1, reason: collision with root package name */
    private float f76688w1;

    /* renamed from: x, reason: collision with root package name */
    private int f76689x;
    private float x1;

    /* renamed from: y, reason: collision with root package name */
    private final int f76690y;
    private boolean y1;

    /* renamed from: z, reason: collision with root package name */
    private final int f76691z;

    @Nullable
    private String z1;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ FanGearSeekBar(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    private final int a(int i2) {
        float f = this.x1;
        float f3 = this.f76688w1;
        float f4 = f - (f3 / 2);
        float f5 = i2;
        if (f5 <= f4) {
            return 1;
        }
        return RangesKt.coerceAtMost(this.f76686v1, ((int) ((f5 - f4) / f3)) + 1);
    }

    private final void b(int i2, int i3, Canvas canvas) {
        this.f76682r1.set(getPaddingStart(), getPaddingTop(), i2, i3);
        this.l1.setColor(ResUtil.getColor(R.color.ui_seekbar_style_9_1));
        float f = i3 / 2;
        canvas.drawRoundRect(this.f76682r1, f, f, this.l1);
        c(i3, canvas);
    }

    private final void c(int i2, Canvas canvas) {
        float f;
        float f3;
        float fH = h(this.f76690y);
        float fH2 = h(this.B);
        float fH3 = h(this.A);
        int i3 = this.f76686v1;
        for (int i5 = 0; i5 < i3; i5++) {
            float f4 = i2;
            float f5 = 2;
            float f6 = (f4 - fH) / f5;
            float f7 = (f4 - fH2) / f5;
            if (i5 == 0 || i5 == this.f76686v1 - 1) {
                f = this.x1 + (i5 * this.f76688w1);
                f3 = fH / f5;
            } else {
                f = this.x1 + (i5 * this.f76688w1);
                f3 = fH3 / f5;
            }
            float f8 = f - f3;
            if (i5 == 0) {
                Bitmap bitmapWithTheme = ResUtil.getBitmapWithTheme(this.f76676c);
                if (bitmapWithTheme != null) {
                    int i6 = (int) fH;
                    canvas.drawBitmap(l(bitmapWithTheme, i6, i6), f8, f6, this.V0);
                }
            } else if (i5 == this.f76686v1 - 1) {
                Bitmap bitmapWithTheme2 = ResUtil.getBitmapWithTheme(this.f76677d);
                if (bitmapWithTheme2 != null) {
                    int i7 = (int) fH;
                    canvas.drawBitmap(l(bitmapWithTheme2, i7, i7), f8, f6, this.V0);
                }
            } else {
                this.V0.setColor(this.W);
                RectF rectF = new RectF(f8, f7, f8 + fH3, f7 + fH2);
                float f9 = fH3 / f5;
                canvas.drawRoundRect(rectF, f9, f9, this.V0);
            }
        }
    }

    private final void d(Canvas canvas) {
        int i2 = this.f76686v1;
        int i3 = 1;
        if (1 > i2) {
            return;
        }
        while (true) {
            String strValueOf = this.z1;
            if (strValueOf == null || i3 != this.f76686v1) {
                strValueOf = String.valueOf(i3);
            } else {
                Intrinsics.checkNotNull(strValueOf);
            }
            this.m1.setTextSize(this.f76679k0);
            float fMeasureText = this.m1.measureText(strValueOf);
            Paint.FontMetrics fontMetrics = this.m1.getFontMetrics();
            float f = fontMetrics.bottom;
            float f3 = 2;
            float fH = h(62) + (((f - fontMetrics.top) / f3) - f);
            float paddingStart = ((getPaddingStart() + this.x1) + ((i3 - 1) * this.f76688w1)) - (fMeasureText / f3);
            if (i3 == this.u1) {
                this.m1.setColor(this.S ? this.Q : this.R);
                this.m1.setTypeface(Typeface.DEFAULT_BOLD);
            } else {
                this.m1.setColor(this.W);
                this.m1.setTypeface(Typeface.DEFAULT);
            }
            canvas.drawText(strValueOf, paddingStart, fH, this.m1);
            if (i3 == i2) {
                return;
            } else {
                i3++;
            }
        }
    }

    private final void e(int i2, int i3, Canvas canvas) {
        this.k1.setStyle(Paint.Style.FILL);
        this.f76681q1.set(getPaddingStart(), getPaddingTop(), i2 - ((this.f76686v1 - this.u1) * this.f76688w1), i3);
        this.k1.setColor(this.S ? this.Q : this.R);
        float f = i3 / 2;
        canvas.drawRoundRect(this.f76681q1, f, f, this.k1);
        f(i3, canvas);
    }

    private final void f(int i2, Canvas canvas) {
        float f;
        float f3;
        float fH = h(this.f76690y);
        float fH2 = h(this.B);
        float fH3 = h(this.A);
        this.j1.setColor(this.S ? this.T : this.V);
        int i3 = this.u1;
        for (int i5 = 0; i5 < i3; i5++) {
            float f4 = i2;
            float f5 = 2;
            float f6 = (f4 - fH) / f5;
            float f7 = (f4 - fH2) / f5;
            if (i5 == 0 || i5 == this.f76686v1 - 1) {
                f = this.x1 + (i5 * this.f76688w1);
                f3 = fH / f5;
            } else {
                f = this.x1 + (i5 * this.f76688w1);
                f3 = fH3 / f5;
            }
            float f8 = f - f3;
            if (i5 == 0) {
                Bitmap bitmapWithTheme = ResUtil.getBitmapWithTheme(this.f);
                if (bitmapWithTheme != null) {
                    int i6 = (int) fH;
                    canvas.drawBitmap(l(bitmapWithTheme, i6, i6), f8, f6, (Paint) null);
                }
            } else if (i5 == this.f76686v1 - 1) {
                Bitmap bitmapWithTheme2 = ResUtil.getBitmapWithTheme(this.f76678g);
                if (bitmapWithTheme2 != null) {
                    int i7 = (int) fH;
                    canvas.drawBitmap(l(bitmapWithTheme2, i7, i7), f8, f6, (Paint) null);
                }
            } else {
                RectF rectF = new RectF(f8, f7, f8 + fH3, f7 + fH2);
                float f9 = fH3 / f5;
                canvas.drawRoundRect(rectF, f9, f9, this.j1);
            }
        }
    }

    private final void g(int i2, Canvas canvas, float f) {
        if (getContext() == null) {
            return;
        }
        float f3 = 2;
        float f4 = f * f3;
        float f5 = (i2 - f4) / f3;
        float f6 = (this.x1 + ((this.u1 - 1) * this.f76688w1)) - f;
        Bitmap bitmap = ResUtil.getBitmap(this.S ? this.f76680p : this.f76685v);
        if (bitmap != null) {
            int i3 = (int) f4;
            Bitmap bitmapL = l(bitmap, i3, i3);
            canvas.drawBitmap(bitmapL, f6, f5, this.V0);
            Log.i(AccessoriesDialog.f76288v, "drawThumb: x = " + getX() + " height: " + getHeight() + " / bgH: " + i2 + " / bitmapLast: " + bitmapL.getHeight());
        }
    }

    private final float h(int i2) {
        return (AppUtil.getScreenWidth() * i2) / this.M;
    }

    private final boolean i(int i2) {
        return i2 >= getPaddingLeft() + (this.N * 2) && i2 <= getWidth() - getPaddingRight();
    }

    @SuppressLint({"CustomViewStyleable"})
    private final void j(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.govee.base_h71xx.R.styleable.GearSeekBar);
        this.f76687w = typedArrayObtainStyledAttributes.getInt(com.govee.base_h71xx.R.styleable.GearSeekBar_GearSeekBar_dimen_bg_h, this.f76687w);
        this.f76689x = typedArrayObtainStyledAttributes.getInt(com.govee.base_h71xx.R.styleable.GearSeekBar_GearSeekBar_dimen_bg_w, this.f76689x);
        this.M = typedArrayObtainStyledAttributes.getInt(com.govee.base_h71xx.R.styleable.GearSeekBar_GearSeekBar_dimen_design_width, this.M);
        this.N = typedArrayObtainStyledAttributes.getInt(com.govee.base_h71xx.R.styleable.GearSeekBar_GearSeekBar_dimen_thumb_inside_radius, this.N);
        this.P = typedArrayObtainStyledAttributes.getColor(com.govee.base_h71xx.R.styleable.GearSeekBar_GearSeekBar_color_thumb_inside_radius, this.P);
        this.f76686v1 = typedArrayObtainStyledAttributes.getInt(com.govee.base_h71xx.R.styleable.GearSeekBar_GearSeekBar_max_gear, this.f76686v1);
        this.z1 = typedArrayObtainStyledAttributes.getString(com.govee.base_h71xx.R.styleable.GearSeekBar_GearSeekBar_max_gear_text);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final Bitmap l(Bitmap bitmap, int i2, int i3) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i2 / width, i3 / height);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    private final void p(int i2) {
        int iA = a(RangesKt.coerceAtMost(getWidth() - getPaddingRight(), RangesKt.coerceAtLeast(0, i2)));
        this.u1 = iA;
        Log.i(AccessoriesDialog.f76288v, "updateProgress: eventX: " + i2 + " gearNum = " + iA + " progressRightX = " + this.f76683s1);
        invalidate();
    }

    public static /* synthetic */ void setMaxGearTextStr$default(FanGearSeekBar fanGearSeekBar, int i2, String str, boolean z2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z2 = true;
        }
        fanGearSeekBar.n(i2, str, z2);
    }

    public final boolean k() {
        return this.y1;
    }

    public final void m(int i2, boolean z2) {
        this.f76686v1 = i2;
        if (z2) {
            invalidate();
        }
    }

    public final void n(int i2, @Nullable String str, boolean z2) {
        this.z1 = str;
        m(i2, z2);
    }

    public final void o(int i2) {
        this.u1 = i2;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float fH = h(this.N);
        int iH = (int) h(this.f76687w);
        int iH2 = (int) h(this.f76689x);
        float fH2 = h(this.G);
        this.x1 = fH2;
        this.f76688w1 = (iH2 - (2 * fH2)) / (this.f76686v1 - 1);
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
            this.p1 = i(x2);
            if (!i(x2)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                return false;
            }
            p(x2);
        } else if (action == 1) {
            if (this.p1) {
                p(x2);
                Function2<? super Integer, ? super Integer, Unit> function2 = this.n1;
                if (function2 != null) {
                    function2.invoke(Integer.valueOf(this.u1), 3);
                }
            } else {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            this.o1 = false;
        } else if (action != 2) {
            if (action == 3) {
                if (this.p1) {
                    p(x2);
                    Function2<? super Integer, ? super Integer, Unit> function22 = this.n1;
                    if (function22 != null) {
                        function22.invoke(Integer.valueOf(this.u1), 3);
                    }
                }
                this.o1 = false;
            }
        } else if (this.p1 && i(x2)) {
            p(x2);
        }
        return true;
    }

    public final void setEnable(boolean z2) {
        this.S = z2;
        invalidate();
    }

    public final void setGearSelected(boolean z2) {
        this.y1 = z2;
    }

    public final void setListener(@NotNull Function2<? super Integer, ? super Integer, Unit> seeBarListener) {
        Intrinsics.checkNotNullParameter(seeBarListener, "seeBarListener");
        this.n1 = seeBarListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FanGearSeekBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76676c = R.mipmap.new_h7111_icon_huagan_1_unchoose;
        this.f76677d = R.mipmap.new_h7111_icon_huagan_8_unchoose;
        this.f = R.mipmap.new_h7111_icon_huagan_1_choose;
        this.f76678g = R.mipmap.new_h7111_icon_huagan_8_choose;
        this.f76680p = R.mipmap.new_h7111_icon_gear_round_blue;
        this.f76685v = R.mipmap.new_h7111_icon_gear_round_grey;
        this.f76687w = 40;
        this.f76689x = 215;
        this.f76690y = 20;
        this.f76691z = 20;
        this.A = 2;
        this.B = 10;
        this.G = 20;
        this.H = 28;
        this.L = 47;
        this.M = 375;
        this.N = 18;
        this.P = ResUtil.getColor(R.color.ui_seekbar_style_9_5);
        this.Q = ResUtil.getColor(R.color.ui_seekbar_style_9_2);
        this.R = ResUtil.getColor(R.color.ui_seekbar_style_9_7);
        this.S = true;
        int i3 = R.color.ui_seekbar_style_9_3;
        this.T = ResUtil.getColor(i3);
        this.V = ResUtil.getColor(i3);
        this.W = ResUtil.getColor(R.color.ui_seekbar_style_9_4);
        this.f76679k0 = UtlisKt.getDp(12.0f);
        this.V0 = new Paint(1);
        this.j1 = new Paint(1);
        this.k1 = new Paint(1);
        this.l1 = new Paint(1);
        this.m1 = new Paint(1);
        this.f76681q1 = new RectF();
        this.f76682r1 = new RectF();
        this.f76683s1 = (int) h(this.N * 2);
        this.f76684t1 = new ArrayList<>();
        this.u1 = 1;
        this.f76686v1 = 8;
        if (attributeSet != null) {
            j(attributeSet);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FanGearSeekBar(@NotNull Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FanGearSeekBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ FanGearSeekBar(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}