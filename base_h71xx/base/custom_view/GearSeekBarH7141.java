package com.govee.base_h71xx.base.custom_view;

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
import com.ihoment.base2app.skinv2.ISkinView;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.ResUtil;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nGearSeekBarH7141.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GearSeekBarH7141.kt\ncom/govee/base_h71xx/base/custom_view/GearSeekBarH7141\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,518:1\n1#2:519\n*E\n"})
/* loaded from: classes9.dex */
public final class GearSeekBarH7141 extends View implements ISkinView {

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
    private boolean R;
    private int S;
    private int T;
    private int V;
    private int V0;
    private int W;

    /* renamed from: c, reason: collision with root package name */
    private int f76154c;

    /* renamed from: d, reason: collision with root package name */
    private int f76155d;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private int f76156g;
    private float j1;

    /* renamed from: k0, reason: collision with root package name */
    private int f76157k0;

    @NotNull
    private final Paint k1;

    @NotNull
    private final Paint l1;

    @NotNull
    private final Paint m1;

    @NotNull
    private final Paint n1;

    @NotNull
    private final Paint o1;

    /* renamed from: p, reason: collision with root package name */
    private int f76158p;

    @Nullable
    private Function2<? super Integer, ? super Integer, Unit> p1;

    /* renamed from: q1, reason: collision with root package name */
    private boolean f76159q1;

    /* renamed from: r1, reason: collision with root package name */
    private boolean f76160r1;

    /* renamed from: s1, reason: collision with root package name */
    @NotNull
    private RectF f76161s1;

    /* renamed from: t1, reason: collision with root package name */
    @NotNull
    private RectF f76162t1;
    private int u1;

    /* renamed from: v, reason: collision with root package name */
    private int f76163v;

    /* renamed from: v1, reason: collision with root package name */
    @NotNull
    private ArrayList<Integer> f76164v1;

    /* renamed from: w, reason: collision with root package name */
    private int f76165w;

    /* renamed from: w1, reason: collision with root package name */
    private int f76166w1;

    /* renamed from: x, reason: collision with root package name */
    private int f76167x;
    private int x1;

    /* renamed from: y, reason: collision with root package name */
    private int f76168y;
    private float y1;

    /* renamed from: z, reason: collision with root package name */
    private final int f76169z;
    private float z1;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ GearSeekBarH7141(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    private final int a(int i2) {
        float f = this.z1;
        float f3 = this.y1;
        float f4 = f - (f3 / 2);
        float f5 = i2;
        if (f5 <= f4) {
            return 1;
        }
        return RangesKt.coerceAtMost(this.x1, ((int) ((f5 - f4) / f3)) + 1);
    }

    private final void b(int i2, int i3, Canvas canvas) {
        this.f76162t1.set(getPaddingStart(), getPaddingTop(), i2, i3);
        this.n1.setColor(this.L);
        float f = i3 / 2;
        canvas.drawRoundRect(this.f76162t1, f, f, this.n1);
        c(i3, canvas);
    }

    private final void c(int i2, Canvas canvas) {
        float f;
        float f3;
        Bitmap bitmapK;
        Bitmap bitmapK2;
        float fH = h(this.f76169z);
        float fH2 = h(this.B);
        float fH3 = h(this.A);
        int i3 = this.x1;
        for (int i5 = 0; i5 < i3; i5++) {
            float f4 = i2;
            float f5 = 2;
            float f6 = (f4 - fH) / f5;
            float f7 = (f4 - fH2) / f5;
            if (i5 == 0 || i5 == this.x1 - 1) {
                f = this.z1 + (i5 * this.y1);
                f3 = fH / f5;
            } else {
                f = this.z1 + (i5 * this.y1);
                f3 = fH3 / f5;
            }
            float f8 = f - f3;
            if (i5 == 0) {
                Bitmap bitmapWithTheme = ResUtil.getBitmapWithTheme(this.f76154c);
                if (bitmapWithTheme != null) {
                    int i6 = (int) fH;
                    bitmapK2 = k(bitmapWithTheme, i6, i6);
                } else {
                    bitmapK2 = null;
                }
                if (bitmapK2 != null) {
                    canvas.drawBitmap(bitmapK2, f8, f6, (Paint) null);
                }
            } else if (i5 == this.x1 - 1) {
                Bitmap bitmapWithTheme2 = ResUtil.getBitmapWithTheme(this.f76155d);
                if (bitmapWithTheme2 != null) {
                    int i7 = (int) fH;
                    bitmapK = k(bitmapWithTheme2, i7, i7);
                } else {
                    bitmapK = null;
                }
                if (bitmapK != null) {
                    canvas.drawBitmap(bitmapK, f8, f6, (Paint) null);
                }
            } else {
                this.k1.setColor(this.V);
                RectF rectF = new RectF(f8, f7, f8 + fH3, f7 + fH2);
                float f9 = fH3 / f5;
                canvas.drawRoundRect(rectF, f9, f9, this.k1);
            }
        }
    }

    private final void d(Canvas canvas) {
        int i2 = this.x1;
        if (1 > i2) {
            return;
        }
        int i3 = 1;
        while (true) {
            String strValueOf = String.valueOf(i3);
            this.o1.setTextSize(this.j1);
            float fMeasureText = this.o1.measureText(strValueOf);
            Paint.FontMetrics fontMetrics = this.o1.getFontMetrics();
            float f = fontMetrics.bottom;
            float f3 = 2;
            float fH = h(62) + (((f - fontMetrics.top) / f3) - f);
            float paddingStart = ((getPaddingStart() + this.z1) + ((i3 - 1) * this.y1)) - (fMeasureText / f3);
            int i5 = this.f76166w1;
            if (i3 == i5) {
                this.o1.setColor(i5 != 1 ? (i5 == 2 || i5 == 3 || i5 == 4 || i5 == 5) ? this.f76157k0 : this.V0 : this.W);
                this.o1.setTypeface(Typeface.DEFAULT_BOLD);
            } else {
                this.o1.setColor(this.V);
                this.o1.setTypeface(Typeface.DEFAULT);
            }
            canvas.drawText(strValueOf, paddingStart, fH, this.o1);
            if (i3 == i2) {
                return;
            } else {
                i3++;
            }
        }
    }

    private final void e(int i2, int i3, Canvas canvas) {
        this.m1.setStyle(Paint.Style.FILL);
        this.f76161s1.set(getPaddingStart(), getPaddingTop(), i2 - ((this.x1 - this.f76166w1) * this.y1), i3);
        this.m1.setColor(this.R ? this.P : this.Q);
        float f = i3 / 2;
        canvas.drawRoundRect(this.f76161s1, f, f, this.m1);
        f(i3, canvas);
    }

    private final void f(int i2, Canvas canvas) {
        float f;
        float f3;
        Bitmap bitmapK;
        Bitmap bitmapK2;
        float fH = h(this.f76169z);
        float fH2 = h(this.B);
        float fH3 = h(this.A);
        this.l1.setColor(this.R ? this.S : this.T);
        int i3 = this.f76166w1;
        for (int i5 = 0; i5 < i3; i5++) {
            float f4 = i2;
            float f5 = 2;
            float f6 = (f4 - fH) / f5;
            float f7 = (f4 - fH2) / f5;
            if (i5 == 0 || i5 == this.x1 - 1) {
                f = this.z1 + (i5 * this.y1);
                f3 = fH / f5;
            } else {
                f = this.z1 + (i5 * this.y1);
                f3 = fH3 / f5;
            }
            float f8 = f - f3;
            if (i5 == 0) {
                Bitmap bitmapWithTheme = ResUtil.getBitmapWithTheme(this.f);
                if (bitmapWithTheme != null) {
                    int i6 = (int) fH;
                    bitmapK2 = k(bitmapWithTheme, i6, i6);
                } else {
                    bitmapK2 = null;
                }
                if (bitmapK2 != null) {
                    canvas.drawBitmap(bitmapK2, f8, f6, (Paint) null);
                }
            } else if (i5 == this.x1 - 1) {
                Bitmap bitmapWithTheme2 = ResUtil.getBitmapWithTheme(this.f76156g);
                if (bitmapWithTheme2 != null) {
                    int i7 = (int) fH;
                    bitmapK = k(bitmapWithTheme2, i7, i7);
                } else {
                    bitmapK = null;
                }
                if (bitmapK != null) {
                    canvas.drawBitmap(bitmapK, f8, f6, (Paint) null);
                }
            } else {
                RectF rectF = new RectF(f8, f7, f8 + fH3, f7 + fH2);
                float f9 = fH3 / f5;
                canvas.drawRoundRect(rectF, f9, f9, this.l1);
            }
        }
    }

    private final void g(int i2, Canvas canvas, float f) {
        Bitmap bitmapK;
        float f3 = 2;
        float f4 = f * f3;
        float f5 = (i2 - f4) / f3;
        float f6 = this.z1;
        int i3 = this.f76166w1;
        float f7 = (f6 + ((i3 - 1) * this.y1)) - f;
        Bitmap bitmapWithTheme = ResUtil.getBitmapWithTheme(i3 == 1 ? this.f76165w : (2 > i3 || i3 >= 6) ? this.f76158p : this.f76163v);
        if (bitmapWithTheme != null) {
            int i5 = (int) f4;
            bitmapK = k(bitmapWithTheme, i5, i5);
        } else {
            bitmapK = null;
        }
        if (bitmapK != null) {
            canvas.drawBitmap(bitmapK, f7, f5, this.k1);
        }
        Log.i(AccessoriesDialog.f76288v, "drawThumb: x = " + getX() + " height: " + getHeight() + " / bgH: " + i2 + " / bitmapLast: " + (bitmapK != null ? Integer.valueOf(bitmapK.getHeight()) : null));
    }

    private final float h(int i2) {
        return (AppUtil.getScreenWidth() * i2) / this.H;
    }

    private final boolean i(int i2) {
        return i2 >= getPaddingLeft() + (this.M * 2) && i2 <= getWidth() - getPaddingRight();
    }

    @SuppressLint({"CustomViewStyleable"})
    private final void j(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.GearSeekBar);
        this.f76165w = typedArrayObtainStyledAttributes.getResourceId(R.styleable.GearSeekBar_GearSeekBar_low_gear_icon, this.f76165w);
        this.f76163v = typedArrayObtainStyledAttributes.getResourceId(R.styleable.GearSeekBar_GearSeekBar_mid_gear_icon, this.f76163v);
        this.f76158p = typedArrayObtainStyledAttributes.getResourceId(R.styleable.GearSeekBar_GearSeekBar_high_gear_icon, this.f76158p);
        this.W = typedArrayObtainStyledAttributes.getColor(R.styleable.GearSeekBar_GearSeekBar_low_gear_color, this.W);
        this.f76157k0 = typedArrayObtainStyledAttributes.getColor(R.styleable.GearSeekBar_GearSeekBar_mid_gear_color, this.f76157k0);
        this.V0 = typedArrayObtainStyledAttributes.getColor(R.styleable.GearSeekBar_GearSeekBar_high_gear_color, this.V0);
        this.f76167x = typedArrayObtainStyledAttributes.getInt(R.styleable.GearSeekBar_GearSeekBar_dimen_bg_h, this.f76167x);
        this.f76168y = typedArrayObtainStyledAttributes.getInt(R.styleable.GearSeekBar_GearSeekBar_dimen_bg_w, this.f76168y);
        this.x1 = typedArrayObtainStyledAttributes.getInt(R.styleable.GearSeekBar_GearSeekBar_max_gear, this.x1);
        this.H = typedArrayObtainStyledAttributes.getInt(R.styleable.GearSeekBar_GearSeekBar_dimen_design_width, this.H);
        this.M = typedArrayObtainStyledAttributes.getInt(R.styleable.GearSeekBar_GearSeekBar_dimen_thumb_inside_radius, this.M);
        this.N = typedArrayObtainStyledAttributes.getColor(R.styleable.GearSeekBar_GearSeekBar_color_thumb_inside_radius, this.N);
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
        this.f76166w1 = iA;
        Log.i(AccessoriesDialog.f76288v, "updateProgress: eventX: " + i2 + " gearNum = " + iA + " progressRightX = " + this.u1);
        invalidate();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // com.ihoment.base2app.skinv2.ISkinView
    public void applySkin(@NotNull HashMap<String, Integer> attrMap) {
        Intrinsics.checkNotNullParameter(attrMap, "attrMap");
        for (String str : attrMap.keySet()) {
            Integer num = attrMap.get(str);
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            switch (str.hashCode()) {
                case -977733155:
                    if (str.equals("GearSeekBar_mid_gear_color")) {
                        this.f76157k0 = ResUtil.getColor(iIntValue);
                        break;
                    } else {
                        break;
                    }
                case -754230531:
                    if (str.equals("GearSeekBar_high_gear_color")) {
                        this.V0 = ResUtil.getColor(iIntValue);
                        break;
                    } else {
                        break;
                    }
                case -180521987:
                    if (str.equals("GearSeekBar_color_thumb_inside_radius")) {
                        this.N = ResUtil.getColor(iIntValue);
                        break;
                    } else {
                        break;
                    }
                case -169919809:
                    if (str.equals("GearSeekBar_mid_gear_icon")) {
                        this.f76163v = iIntValue;
                        break;
                    } else {
                        break;
                    }
                case 219979089:
                    if (str.equals("GearSeekBar_low_gear_color")) {
                        this.W = ResUtil.getColor(iIntValue);
                        break;
                    } else {
                        break;
                    }
                case 1115642059:
                    if (str.equals("GearSeekBar_low_gear_icon")) {
                        this.f76165w = iIntValue;
                        break;
                    } else {
                        break;
                    }
                case 1915499935:
                    if (str.equals("GearSeekBar_high_gear_icon")) {
                        this.f76158p = iIntValue;
                        break;
                    } else {
                        break;
                    }
            }
        }
        invalidate();
    }

    public final int getGearNum() {
        return this.f76166w1;
    }

    public final int getMaxGear() {
        return this.x1;
    }

    public final void l(int i2) {
        this.f76166w1 = RangesKt.coerceAtLeast(i2, 1);
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float fH = h(this.M);
        int iH = (int) h(this.f76167x);
        int iH2 = (int) h(this.f76168y);
        float fH2 = h(this.G);
        this.z1 = fH2;
        this.y1 = (iH2 - (2 * fH2)) / (this.x1 - 1);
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
            this.f76160r1 = i(x2);
            if (!i(x2)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                return false;
            }
            m(x2);
        } else if (action == 1) {
            if (this.f76160r1) {
                m(x2);
                Function2<? super Integer, ? super Integer, Unit> function2 = this.p1;
                if (function2 != null) {
                    function2.invoke(Integer.valueOf(this.f76166w1), 3);
                }
            } else {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            this.f76159q1 = false;
        } else if (action != 2) {
            if (action == 3) {
                if (this.f76160r1) {
                    m(x2);
                    Function2<? super Integer, ? super Integer, Unit> function22 = this.p1;
                    if (function22 != null) {
                        function22.invoke(Integer.valueOf(this.f76166w1), 3);
                    }
                }
                this.f76159q1 = false;
            }
        } else if (this.f76160r1 && i(x2)) {
            m(x2);
        }
        return true;
    }

    public final void setEnable(boolean z2) {
        this.R = z2;
        invalidate();
    }

    public final void setGearNum(int i2) {
        this.f76166w1 = i2;
    }

    public final void setListener(@NotNull Function2<? super Integer, ? super Integer, Unit> seeBarListener) {
        Intrinsics.checkNotNullParameter(seeBarListener, "seeBarListener");
        this.p1 = seeBarListener;
    }

    public final void setMaxGear(int i2) {
        this.x1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GearSeekBarH7141(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76154c = com.govee.ui.R.mipmap.new_h7160_icon_huagan_1_unchoose;
        this.f76155d = com.govee.ui.R.mipmap.new_h7160_icon_huagan_9_unchoose;
        this.f = com.govee.ui.R.mipmap.new_h7160_icon_huagan_1_choose;
        this.f76156g = com.govee.ui.R.mipmap.new_h7160_icon_huagan_9_choose;
        int i3 = com.govee.ui.R.mipmap.new_h7160_zhishi_middle;
        this.f76158p = i3;
        this.f76163v = i3;
        this.f76165w = i3;
        this.f76167x = 40;
        this.f76168y = 215;
        this.f76169z = 20;
        this.A = 2;
        this.B = 10;
        this.G = 20;
        this.H = 375;
        this.L = ResUtil.getColor(com.govee.ui.R.color.ui_seekbar_style_10_1);
        this.M = 18;
        this.N = ResUtil.getColor(com.govee.ui.R.color.ui_seekbar_style_10_5);
        int i5 = com.govee.ui.R.color.ui_seekbar_style_10_2;
        this.P = ResUtil.getColor(i5);
        this.Q = ResUtil.getColor(i5);
        this.R = true;
        int i6 = com.govee.ui.R.color.ui_seekbar_style_10_3;
        this.S = ResUtil.getColor(i6);
        this.T = ResUtil.getColor(i6);
        this.V = ResUtil.getColor(com.govee.ui.R.color.font_style_223_1_textColor);
        int i7 = com.govee.ui.R.color.font_style_223_3_textColor;
        this.W = ResUtil.getColor(i7);
        this.f76157k0 = ResUtil.getColor(i7);
        this.V0 = ResUtil.getColor(i7);
        this.j1 = UtlisKt.getDp(12.0f);
        this.k1 = new Paint(1);
        this.l1 = new Paint(1);
        this.m1 = new Paint(1);
        this.n1 = new Paint(1);
        this.o1 = new Paint(1);
        this.f76161s1 = new RectF();
        this.f76162t1 = new RectF();
        this.u1 = (int) h(this.M * 2);
        this.f76164v1 = new ArrayList<>();
        this.f76166w1 = 1;
        this.x1 = 9;
        if (attributeSet != null) {
            j(attributeSet);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GearSeekBarH7141(@NotNull Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GearSeekBarH7141(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ GearSeekBarH7141(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}