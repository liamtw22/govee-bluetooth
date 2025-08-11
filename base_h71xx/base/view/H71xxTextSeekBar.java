package com.govee.base_h71xx.base.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.ui.R;
import com.ihoment.base2app.util.ResUtil;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class H71xxTextSeekBar extends View {

    @NotNull
    public static final Companion V = new Companion(null);
    public static final int W = 1;

    /* renamed from: k0, reason: collision with root package name */
    public static final int f76731k0 = 2;
    private int A;
    private int B;
    private int G;
    private int H;

    @NotNull
    private String L;
    private boolean M;
    private float N;
    private int P;

    @Nullable
    private Bitmap Q;

    @Nullable
    private Bitmap R;

    @Nullable
    private Function3<? super Integer, ? super Float, ? super Integer, Unit> S;
    private int T;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final Lazy f76732c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final Lazy f76733d;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private int f76734g;

    /* renamed from: p, reason: collision with root package name */
    private float f76735p;

    /* renamed from: v, reason: collision with root package name */
    private float f76736v;

    /* renamed from: w, reason: collision with root package name */
    private float f76737w;

    /* renamed from: x, reason: collision with root package name */
    private int f76738x;

    /* renamed from: y, reason: collision with root package name */
    private int f76739y;

    /* renamed from: z, reason: collision with root package name */
    private float f76740z;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public H71xxTextSeekBar(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Paint c() {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setStrokeCap(Paint.Cap.ROUND);
        return paint;
    }

    private final void d() {
        int i2 = this.T;
        int i3 = this.B;
        if (i2 < i3 || i2 > (i3 = this.G)) {
            i2 = i3;
        }
        setProgress(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Paint e() {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        return paint;
    }

    private final Bitmap f(Bitmap bitmap, float f, float f3) {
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

    private final Paint getBgPaint() {
        return (Paint) this.f76732c.getValue();
    }

    private final Paint getPaint() {
        return (Paint) this.f76733d.getValue();
    }

    private final String getProgressText() {
        int i2 = this.H;
        if (i2 == 1) {
            return this.T + this.L;
        }
        return (this.T / i2) + this.L;
    }

    public final void g(int i2, int i3) {
        this.B = i2;
        this.G = i3;
        this.H = 1;
        d();
        invalidate();
    }

    public final int getProgress() {
        return this.T;
    }

    @Nullable
    public final Function3<Integer, Float, Integer, Unit> getProgressChangeListener() {
        return this.S;
    }

    public final void h(float f, float f3, int i2) {
        float f4 = i2;
        this.B = (int) (f * f4);
        this.G = (int) (f3 * f4);
        if (i2 <= 0) {
            i2 = 1;
        }
        this.H = i2;
        d();
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        getBgPaint().setStrokeWidth(this.f76735p);
        float dp = this.N + UtlisKt.getDp(13.5f) + (this.f76736v / 2.0f);
        float paddingStart = getPaddingStart() + this.f76736v;
        float paddingEnd = getPaddingEnd() + this.f76736v;
        Bitmap bitmap = this.R;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, paddingStart, dp - (bitmap.getHeight() / 2), getPaint());
        }
        getPaint().setColor(this.f76738x);
        float width = (getWidth() - paddingStart) - paddingEnd;
        int i2 = this.G;
        int i3 = this.B;
        float f = ((width / (i2 - i3)) * (this.T - i3)) + paddingStart;
        canvas.drawCircle(f, dp, this.f76736v, getPaint());
        getPaint().setColor(this.f76739y);
        canvas.drawCircle(f, dp, this.f76737w, getPaint());
        if (this.M) {
            getPaint().setColor(this.A);
            getPaint().setTextSize(this.f76740z);
            String progressText = getProgressText();
            float fMeasureText = getPaint().measureText(progressText);
            Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
            canvas.drawText(progressText, f - (fMeasureText / 2.0f), fontMetrics.descent - fontMetrics.ascent, getPaint());
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int size = View.MeasureSpec.getSize(i2);
        getPaint().setTextSize(this.f76740z);
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        float f = fontMetrics.bottom - fontMetrics.top;
        this.N = f;
        float f3 = 2;
        int dp = (int) (f + (this.f76737w * f3) + UtlisKt.getDp(19.5f));
        this.R = f(this.Q, (size - (getPaddingEnd() + this.f76736v)) - (getPaddingStart() + this.f76736v), (this.f76737w * f3) + UtlisKt.getDp(12.5f));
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
            Bitmap bitmap = this.R;
            int height = bitmap != null ? bitmap.getHeight() : 0;
            float dp = this.N + UtlisKt.getDp(13.5f) + (this.f76736v / 2.0f);
            float f = height / 2;
            if (event.getY() <= dp - f || event.getY() >= dp + f) {
                return false;
            }
            getParent().requestDisallowInterceptTouchEvent(true);
            return true;
        }
        if (action == 1 || action == 2 || action == 3) {
            float paddingStart = getPaddingStart() + this.f76736v;
            float width = (getWidth() - paddingStart) - (getPaddingEnd() + this.f76737w);
            float x2 = event.getX() - paddingStart;
            int i2 = this.G;
            setProgress((int) ((x2 / (width / (i2 - r6))) + this.B));
            invalidate();
            if (event.getAction() == 2) {
                Function3<? super Integer, ? super Float, ? super Integer, Unit> function3 = this.S;
                if (function3 != null) {
                    function3.invoke(Integer.valueOf(this.T / this.H), Float.valueOf(this.T / this.H), 1);
                }
            } else {
                Function3<? super Integer, ? super Float, ? super Integer, Unit> function32 = this.S;
                if (function32 != null) {
                    function32.invoke(Integer.valueOf(this.T / this.H), Float.valueOf(this.T / this.H), 2);
                }
            }
            if (event.getAction() != 2) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        return super.onTouchEvent(event);
    }

    public final void setProgress(int i2) {
        int i3 = this.B;
        if (i2 < i3 || i2 > (i3 = this.G)) {
            i2 = i3;
        }
        this.T = i2;
        invalidate();
    }

    public final void setProgressChangeListener(@Nullable Function3<? super Integer, ? super Float, ? super Integer, Unit> function3) {
        this.S = function3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public H71xxTextSeekBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ H71xxTextSeekBar(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public H71xxTextSeekBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76732c = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.k1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return H71xxTextSeekBar.c();
            }
        });
        this.f76733d = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.l1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return H71xxTextSeekBar.e();
            }
        });
        this.f = Color.parseColor("#FFBBE1FF");
        this.f76734g = Color.parseColor("#FF0089FF");
        this.f76735p = UtlisKt.getDp(5.0f);
        this.f76736v = UtlisKt.getDp(12.0f);
        this.f76737w = UtlisKt.getDp(9.0f);
        this.f76738x = Color.parseColor("#FFE6E6E6");
        this.f76739y = Color.parseColor("#FFFFFFFF");
        this.f76740z = UtlisKt.getDp(14.0f);
        this.A = Color.parseColor("#FF666666");
        this.G = 100;
        this.H = 1;
        this.L = "";
        this.M = true;
        this.P = R.drawable.new_control_slider_shidu;
        this.T = this.B;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.govee.base_h71xx.R.styleable.H71xxTextSeekBar);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f = typedArrayObtainStyledAttributes.getColor(com.govee.base_h71xx.R.styleable.H71xxTextSeekBar_startColor, this.f);
        this.f76734g = typedArrayObtainStyledAttributes.getColor(com.govee.base_h71xx.R.styleable.H71xxTextSeekBar_endColor, this.f76734g);
        this.f76735p = typedArrayObtainStyledAttributes.getDimension(com.govee.base_h71xx.R.styleable.H71xxTextSeekBar_bgHeight, this.f76735p);
        this.f76738x = typedArrayObtainStyledAttributes.getColor(com.govee.base_h71xx.R.styleable.H71xxTextSeekBar_ballOutColor, this.f76738x);
        this.f76739y = typedArrayObtainStyledAttributes.getColor(com.govee.base_h71xx.R.styleable.H71xxTextSeekBar_ballInnerColor, this.f76739y);
        this.A = typedArrayObtainStyledAttributes.getColor(com.govee.base_h71xx.R.styleable.H71xxTextSeekBar_tsbTextColor, this.A);
        this.f76736v = typedArrayObtainStyledAttributes.getDimension(com.govee.base_h71xx.R.styleable.H71xxTextSeekBar_ballOutRadius, this.f76736v);
        this.f76737w = typedArrayObtainStyledAttributes.getDimension(com.govee.base_h71xx.R.styleable.H71xxTextSeekBar_ballInnerRadius, this.f76737w);
        this.f76740z = typedArrayObtainStyledAttributes.getDimension(com.govee.base_h71xx.R.styleable.H71xxTextSeekBar_tsbTextSize, this.f76740z);
        this.B = typedArrayObtainStyledAttributes.getInt(com.govee.base_h71xx.R.styleable.H71xxTextSeekBar_minValue, this.B);
        this.G = typedArrayObtainStyledAttributes.getInt(com.govee.base_h71xx.R.styleable.H71xxTextSeekBar_maxValue, this.G);
        this.H = typedArrayObtainStyledAttributes.getInt(com.govee.base_h71xx.R.styleable.H71xxTextSeekBar_progressFactor, this.H);
        String string = typedArrayObtainStyledAttributes.getString(com.govee.base_h71xx.R.styleable.H71xxTextSeekBar_textSuffix);
        this.L = string == null ? this.L : string;
        this.M = typedArrayObtainStyledAttributes.getBoolean(com.govee.base_h71xx.R.styleable.H71xxTextSeekBar_showText, this.M);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(com.govee.base_h71xx.R.styleable.H71xxTextSeekBar_slider, this.P);
        this.P = resourceId;
        this.Q = ResUtil.getBitmapWithTheme(resourceId);
        setProgress(this.B);
        typedArrayObtainStyledAttributes.recycle();
    }
}