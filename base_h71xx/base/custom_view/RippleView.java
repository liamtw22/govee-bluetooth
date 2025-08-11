package com.govee.base_h71xx.base.custom_view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.govee.ui.R;
import com.ihoment.base2app.skinv2.ISkinView;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.ResUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SuppressLint({"CustomViewStyleable"})
/* loaded from: classes9.dex */
public final class RippleView extends View implements ISkinView {
    private final boolean A;
    private final boolean B;
    private float G;

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    private Context f76267c;

    /* renamed from: d, reason: collision with root package name */
    private Paint f76268d;
    private float f;

    /* renamed from: g, reason: collision with root package name */
    private float f76269g;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    private List<Circle> f76270p;

    /* renamed from: v, reason: collision with root package name */
    private int f76271v;

    /* renamed from: w, reason: collision with root package name */
    private final int f76272w;

    /* renamed from: x, reason: collision with root package name */
    private final int f76273x;

    /* renamed from: y, reason: collision with root package name */
    private int f76274y;

    /* renamed from: z, reason: collision with root package name */
    private int f76275z;

    public final class Circle {

        /* renamed from: a, reason: collision with root package name */
        private int f76276a;

        /* renamed from: b, reason: collision with root package name */
        private int f76277b;

        public Circle(int i2, int i3) {
            this.f76276a = i2;
            this.f76277b = i3;
        }

        public final int a() {
            return this.f76277b;
        }

        public final int b() {
            return this.f76276a;
        }

        public final void c(int i2) {
            this.f76277b = i2;
        }

        public final void d(int i2) {
            this.f76276a = i2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RippleView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void a(Canvas canvas) {
        int i2;
        canvas.save();
        int size = this.f76270p.size();
        int i3 = 0;
        int i5 = -1;
        while (i3 < size) {
            Circle circle = this.f76270p.get(i3);
            Paint paint = this.f76268d;
            Paint paint2 = null;
            if (paint == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                paint = null;
            }
            paint.setAlpha(circle.a());
            float f = 2;
            float f3 = this.f / f;
            float f4 = this.f76269g / f;
            float fB = circle.b();
            Paint paint3 = this.f76268d;
            if (paint3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                paint3 = null;
            }
            float strokeWidth = fB - paint3.getStrokeWidth();
            Paint paint4 = this.f76268d;
            if (paint4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPaint");
            } else {
                paint2 = paint4;
            }
            canvas.drawCircle(f3, f4, strokeWidth, paint2);
            if (circle.b() > this.f / f) {
                i5 = i3;
                i2 = i5;
            } else {
                if (this.B) {
                    i2 = i3;
                    circle.c((int) (this.f76273x - (circle.b() * (this.f76273x / (this.f / 2)))));
                } else {
                    i2 = i3;
                }
                circle.d(circle.b() + this.f76272w);
            }
            i3 = i2 + 1;
        }
        if (i5 != -1) {
            this.f76270p.remove(i5);
        }
        if (this.f76270p.size() > 0) {
            int iB = this.f76270p.get(r1.size() - 1).b();
            float f5 = 2;
            float f6 = this.f / f5;
            float f7 = this.G;
            if (iB == ((int) ((f6 + f7) / f5))) {
                this.f76270p.add(new Circle((int) f7, this.f76273x));
            }
        }
        postInvalidateDelayed(6L);
        canvas.restore();
    }

    private final void b(Canvas canvas) {
        canvas.save();
        float f = this.f;
        float f3 = this.f76269g;
        this.f76271v = (int) (Math.sqrt((f * f) + (f3 * f3)) / 2);
        int size = this.f76270p.size();
        for (int i2 = 0; i2 < size; i2++) {
            Circle circle = this.f76270p.get(i2);
            Paint paint = this.f76268d;
            Paint paint2 = null;
            if (paint == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                paint = null;
            }
            paint.setAlpha(circle.a());
            float f4 = 2;
            float f5 = this.f / f4;
            float f6 = this.f76269g / f4;
            float fB = circle.b();
            Paint paint3 = this.f76268d;
            if (paint3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                paint3 = null;
            }
            float strokeWidth = fB - paint3.getStrokeWidth();
            Paint paint4 = this.f76268d;
            if (paint4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPaint");
            } else {
                paint2 = paint4;
            }
            canvas.drawCircle(f5, f6, strokeWidth, paint2);
            if (circle.b() > this.f76271v) {
                this.f76270p.remove(i2);
            } else {
                circle.c((int) (this.f76273x - (circle.b() * (this.f76273x / this.f76271v))));
                circle.d(circle.b() + 1);
            }
        }
        if (this.f76270p.size() > 0) {
            if (this.f76270p.get(r0.size() - 1).b() == 50) {
                this.f76270p.add(new Circle((int) this.G, this.f76273x));
            }
        }
        postInvalidateDelayed(6L);
        canvas.restore();
    }

    private final float c(float f) {
        return (AppUtil.getScreenWidth() * f) / 375.0f;
    }

    private final float d(int i2) {
        return (AppUtil.getScreenWidth() * i2) / 375.0f;
    }

    private final void e() {
        this.f76267c = getContext();
        this.f76274y = (int) d(this.f76274y);
        this.G = c(this.G);
        Paint paint = new Paint();
        this.f76268d = paint;
        paint.setColor(this.f76275z);
        Paint paint2 = this.f76268d;
        Paint paint3 = null;
        if (paint2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaint");
            paint2 = null;
        }
        paint2.setStrokeWidth(d(1));
        if (this.A) {
            Paint paint4 = this.f76268d;
            if (paint4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                paint4 = null;
            }
            paint4.setStyle(Paint.Style.FILL);
        } else {
            Paint paint5 = this.f76268d;
            if (paint5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                paint5 = null;
            }
            paint5.setStyle(Paint.Style.STROKE);
        }
        Paint paint6 = this.f76268d;
        if (paint6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaint");
            paint6 = null;
        }
        paint6.setStrokeCap(Paint.Cap.ROUND);
        Paint paint7 = this.f76268d;
        if (paint7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaint");
        } else {
            paint3 = paint7;
        }
        paint3.setAntiAlias(true);
        this.f76270p.add(new Circle((int) this.G, this.f76273x));
        setBackgroundColor(ResUtil.getColor(R.color.transparent));
    }

    @Override // com.ihoment.base2app.skinv2.ISkinView
    public void applySkin(@NotNull HashMap<String, Integer> attrMap) {
        Intrinsics.checkNotNullParameter(attrMap, "attrMap");
        for (String str : attrMap.keySet()) {
            Integer num = attrMap.get(str);
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            if (Intrinsics.areEqual(str, "cColor")) {
                this.f76275z = ResUtil.getColor(iIntValue);
            }
        }
        e();
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        a(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        this.f = mode == 1073741824 ? size : d(120);
        float fD = mode2 == 1073741824 ? size2 : d(120);
        this.f76269g = fD;
        setMeasuredDimension((int) this.f, (int) fD);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RippleView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ RippleView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RippleView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76270p = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.govee.base_h71xx.R.styleable.mRippleView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f76275z = typedArrayObtainStyledAttributes.getColor(com.govee.base_h71xx.R.styleable.mRippleView_cColor, -16776961);
        this.f76272w = typedArrayObtainStyledAttributes.getInt(com.govee.base_h71xx.R.styleable.mRippleView_cSpeed, 1);
        this.f76273x = typedArrayObtainStyledAttributes.getInt(com.govee.base_h71xx.R.styleable.mRippleView_cStartAlpha, 255);
        this.f76274y = typedArrayObtainStyledAttributes.getInt(com.govee.base_h71xx.R.styleable.mRippleView_cDensity, 1);
        this.A = typedArrayObtainStyledAttributes.getBoolean(com.govee.base_h71xx.R.styleable.mRippleView_cIsFill, false);
        this.B = typedArrayObtainStyledAttributes.getBoolean(com.govee.base_h71xx.R.styleable.mRippleView_cIsAlpha, false);
        this.G = typedArrayObtainStyledAttributes.getFloat(com.govee.base_h71xx.R.styleable.mRippleView_cMinRadius, 92.0f);
        typedArrayObtainStyledAttributes.recycle();
        e();
    }
}