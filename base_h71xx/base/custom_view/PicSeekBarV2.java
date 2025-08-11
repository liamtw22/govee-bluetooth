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
import com.ihoment.base2app.skinv2.ISkinView;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.ResUtil;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nPicSeekBarV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PicSeekBarV2.kt\ncom/govee/base_h71xx/base/custom_view/PicSeekBarV2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,399:1\n1#2:400\n*E\n"})
/* loaded from: classes9.dex */
public final class PicSeekBarV2 extends View implements ISkinView {

    @NotNull
    public static final Companion V = new Companion(null);
    public static final int V0 = 3;
    public static final int W = 1;

    /* renamed from: k0, reason: collision with root package name */
    public static final int f76196k0 = 2;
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
    private int f76197c;

    /* renamed from: d, reason: collision with root package name */
    private int f76198d;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private int f76199g;

    /* renamed from: p, reason: collision with root package name */
    private int f76200p;

    /* renamed from: v, reason: collision with root package name */
    private int f76201v;

    /* renamed from: w, reason: collision with root package name */
    private int f76202w;

    /* renamed from: x, reason: collision with root package name */
    private int f76203x;

    /* renamed from: y, reason: collision with root package name */
    private int f76204y;

    /* renamed from: z, reason: collision with root package name */
    private int f76205z;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ PicSeekBarV2(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    private final void a(Canvas canvas, int i2) {
        String str = getRealPercent() + this.N;
        float fMeasureText = this.P.measureText(str);
        Paint.FontMetrics fontMetrics = this.Q.getFontMetrics();
        float measuredWidth = ((getMeasuredWidth() - i2) / 2) + getPaddingStart();
        float f = (fontMetrics.descent - fontMetrics.ascent) + 0.5f;
        float width = ((this.f76205z * i2) / this.f76204y) + measuredWidth;
        if (this.M) {
            width = getWidth() / 2;
        }
        float f3 = fMeasureText / 2;
        canvas.drawText(str, RangesKt.coerceAtMost(RangesKt.coerceAtLeast(width, f3), getWidth() - f3), f, this.Q);
    }

    private final void b(int i2, int i3, Canvas canvas, float f, float f3) {
        float measuredWidth = ((this.f76205z * i2) / this.f76204y) + ((getMeasuredWidth() - i2) / 2) + getPaddingStart();
        float height = (getHeight() - (i3 / 2)) - getPaddingBottom();
        this.P.setColor(this.f76203x);
        canvas.drawCircle(measuredWidth, height, f3, this.P);
        this.P.setColor(this.f76202w);
        canvas.drawCircle(measuredWidth, height, f, this.P);
    }

    private final float c(int i2) {
        return (AppUtil.getScreenWidth() * i2) / this.f76199g;
    }

    private final boolean d(int i2) {
        return i2 >= getPaddingLeft() && i2 <= getWidth() - getPaddingRight();
    }

    @SuppressLint({"CustomViewStyleable"})
    private final void e(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.PicSeekBar);
        this.f76197c = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PicSeekBar_picSeekBar_drawable_bg, this.f76197c);
        this.f76198d = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_bg_h, this.f76198d);
        this.f = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_bg_w, this.f);
        this.f76199g = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_design_width, this.f76199g);
        this.f76200p = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_thumb_inside_radius, this.f76200p);
        this.f76201v = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_thumb_outside_radius, this.f76201v);
        this.f76202w = typedArrayObtainStyledAttributes.getColor(R.styleable.PicSeekBar_picSeekBar_color_thumb_inside_radius, this.f76202w);
        this.f76203x = typedArrayObtainStyledAttributes.getColor(R.styleable.PicSeekBar_picSeekBar_color_thumb_outside_radius, this.f76203x);
        this.f76204y = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_max, this.f76204y);
        this.f76205z = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_cur_progress, this.f76205z);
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

    private final void i(int i2) {
        this.S = true;
        k((i2 * this.f76204y) / getWidth());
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
                        this.f76202w = ResUtil.getColor(iIntValue);
                    }
                } else if (str.equals("picSeekBar_color_thumb_outside_radius")) {
                    this.f76203x = ResUtil.getColor(iIntValue);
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

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f A[PHI: r0
  0x001f: PHI (r0v8 int) = (r0v4 int), (r0v12 int) binds: [B:14:0x0033, B:8:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int getRealPercent() {
        /*
            r10 = this;
            int r0 = r10.G
            int r1 = r10.H
            int r0 = r0 - r1
            boolean r2 = r10.L
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L22
            int r2 = r10.f76205z
            float r6 = (float) r2
            int r7 = r10.f76204y
            float r8 = (float) r7
            float r9 = (float) r0
            float r8 = r8 / r9
            float r6 = r6 % r8
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 <= 0) goto L1a
            r3 = r5
        L1a:
            int r0 = r0 * r2
            int r0 = r0 / r7
            int r0 = r0 + r1
            if (r3 == 0) goto L36
        L1f:
            int r0 = r0 + 1
            goto L36
        L22:
            int r2 = r10.f76205z
            float r6 = (float) r2
            int r7 = r10.f76204y
            float r8 = (float) r7
            int r0 = r0 + r5
            float r9 = (float) r0
            float r8 = r8 / r9
            float r6 = r6 % r8
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 <= 0) goto L31
            r3 = r5
        L31:
            int r0 = r0 * r2
            int r0 = r0 / r7
            if (r3 == 0) goto L36
            goto L1f
        L36:
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r1)
            int r1 = r10.G
            int r0 = kotlin.ranges.RangesKt.coerceAtMost(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.base.custom_view.PicSeekBarV2.getRealPercent():int");
    }

    public final void h(int i2, int i3) {
        this.H = i2;
        this.G = i3;
        invalidate();
    }

    public final void j(int i2) {
        int i3 = this.G;
        int i5 = this.H;
        int i6 = i3 - i5;
        boolean z2 = this.L;
        int i7 = z2 ? ((i2 - i5) * this.f76204y) / i6 : (i2 * this.f76204y) / (i6 + 1);
        if (!z2) {
            i7 -= (this.f76204y / (i6 + 1)) / 2;
        }
        k(i7);
    }

    public final void k(int i2) {
        this.f76205z = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(i2, 0), this.f76204y);
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float fC = c(this.f76201v);
        float fC2 = c(this.f76200p);
        int iC = (int) c(this.f76198d);
        int iC2 = (int) c(this.f);
        int iC3 = (int) (c(this.f) - (2 * fC));
        float measuredWidth = ((getMeasuredWidth() - iC2) / 2) + getPaddingStart();
        float height = (getHeight() - iC) - getPaddingBottom();
        Bitmap bitmapWithTheme = ResUtil.getBitmapWithTheme(this.f76197c);
        Bitmap bitmapG = bitmapWithTheme != null ? g(bitmapWithTheme, iC2, iC) : null;
        if (bitmapG != null) {
            canvas.drawBitmap(bitmapG, measuredWidth, height, this.P);
        }
        b(iC3, iC, canvas, fC2, fC);
        a(canvas, iC3);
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
        if (action == 0) {
            this.T = d(x2);
            if (!d(x2)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                return false;
            }
            i(x2);
            Function2<? super Integer, ? super Integer, Unit> function2 = this.R;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(this.f76205z), 1);
            }
            i(x2);
        } else if (action == 1) {
            if (this.T) {
                i(x2);
                Function2<? super Integer, ? super Integer, Unit> function22 = this.R;
                if (function22 != null) {
                    function22.invoke(Integer.valueOf(this.f76205z), 3);
                }
            } else {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            this.S = false;
        } else if (action != 2) {
            if (action == 3) {
                if (this.T) {
                    i(x2);
                    Function2<? super Integer, ? super Integer, Unit> function23 = this.R;
                    if (function23 != null) {
                        function23.invoke(Integer.valueOf(this.f76205z), 3);
                    }
                }
                this.S = false;
            }
        } else if (this.T && d(x2)) {
            i(x2);
            Function2<? super Integer, ? super Integer, Unit> function24 = this.R;
            if (function24 != null) {
                function24.invoke(Integer.valueOf(this.f76205z), 2);
            }
        }
        return true;
    }

    public final void setListener(@NotNull Function2<? super Integer, ? super Integer, Unit> seeBarListener) {
        Intrinsics.checkNotNullParameter(seeBarListener, "seeBarListener");
        this.R = seeBarListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PicSeekBarV2(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76197c = com.govee.ui.R.mipmap.new_control_gear_slider9;
        this.f76198d = 4;
        this.f = 296;
        this.f76199g = 375;
        this.f76200p = 9;
        this.f76201v = 12;
        this.f76202w = ResUtil.getColor(com.govee.ui.R.color.FFFFFFFF);
        this.f76203x = ResUtil.getColor(com.govee.ui.R.color.FFE6E6E6);
        this.f76204y = 100;
        this.A = ResUtil.getColor(com.govee.ui.R.color.FF666666);
        this.B = (int) c(14);
        this.G = 100;
        this.N = "";
        this.P = new Paint(1);
        this.Q = new Paint(1);
        if (isInEditMode() || attributeSet == null) {
            return;
        }
        e(attributeSet);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PicSeekBarV2(@NotNull Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PicSeekBarV2(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PicSeekBarV2(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}