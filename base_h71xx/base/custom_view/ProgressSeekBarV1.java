package com.govee.base_h71xx.base.custom_view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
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
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nProgressSeekBarV1.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressSeekBarV1.kt\ncom/govee/base_h71xx/base/custom_view/ProgressSeekBarV1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,519:1\n1#2:520\n*E\n"})
/* loaded from: classes9.dex */
public final class ProgressSeekBarV1 extends View implements ISkinView {

    @NotNull
    public static final Companion m1 = new Companion(null);
    public static final int n1 = 1;
    public static final int o1 = 2;
    public static final int p1 = 3;
    private int A;
    private int B;
    private int G;
    private int H;
    private int L;
    private int M;
    private int N;
    private int P;
    private int Q;
    private int R;
    private boolean S;
    private boolean T;

    @NotNull
    private String V;

    @Nullable
    private Function2<? super Integer, ? super Integer, Unit> V0;

    @NotNull
    private final Paint W;

    /* renamed from: c, reason: collision with root package name */
    private int f76257c;

    /* renamed from: d, reason: collision with root package name */
    private int f76258d;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private int f76259g;

    @Nullable
    private ProgressExtraCallback j1;

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    private final Paint f76260k0;
    private boolean k1;
    private boolean l1;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    private final Paint f76261p;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private final Paint f76262v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private RectF f76263w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private RectF f76264x;

    /* renamed from: y, reason: collision with root package name */
    private int f76265y;

    /* renamed from: z, reason: collision with root package name */
    private int f76266z;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public interface ProgressExtraCallback {
        @NotNull
        String getUnityRule(int i2);
    }

    public /* synthetic */ ProgressSeekBarV1(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    private final void b(int i2, int i3, Canvas canvas, float f) {
        this.f76261p.setColor(this.f);
        this.f76262v.setColor(this.f76259g);
        float measuredWidth = ((getMeasuredWidth() - i2) / 2) + getPaddingStart();
        float measuredHeight = getMeasuredHeight() - f;
        float f3 = i3 / 2;
        float paddingBottom = (measuredHeight - f3) - getPaddingBottom();
        float f4 = i2 + measuredWidth;
        float f5 = i3 + paddingBottom;
        this.f76263w.set(measuredWidth, paddingBottom, f4, f5);
        if (this.H > 0) {
            f4 = measuredWidth + ((this.L * i2) / r2);
        }
        this.f76264x.set(measuredWidth, paddingBottom, f4, f5);
        canvas.drawRoundRect(this.f76263w, f3, f3, this.f76261p);
        canvas.drawRoundRect(this.f76264x, f3, f3, this.f76262v);
    }

    private final void c(Canvas canvas, int i2, float f) {
        String unityRule;
        int realPercent = getRealPercent();
        ProgressExtraCallback progressExtraCallback = this.j1;
        if (progressExtraCallback == null) {
            unityRule = realPercent + this.V;
        } else {
            Intrinsics.checkNotNull(progressExtraCallback);
            unityRule = progressExtraCallback.getUnityRule(realPercent);
        }
        float fMeasureText = this.W.measureText(unityRule);
        Paint.FontMetrics fontMetrics = this.f76260k0.getFontMetrics();
        float measuredWidth = ((getMeasuredWidth() - i2) / 2) + getPaddingStart();
        float fE = (fontMetrics.descent - fontMetrics.ascent) + 0.5f + e(this.R);
        float width = this.H > 0 ? ((this.L * i2) / r2) + measuredWidth : i2 + measuredWidth;
        if (this.T) {
            width = getWidth() / 2;
        }
        float fCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(width, fMeasureText + f), (getWidth() - fMeasureText) - f);
        UtlisKt.loge("ProgressSeekBar", "drawPercentText() x:" + fCoerceAtMost);
        canvas.drawText(unityRule, fCoerceAtMost, fE, this.f76260k0);
    }

    private final void d(int i2, Canvas canvas, float f, float f3) {
        float measuredWidth = ((getMeasuredWidth() - i2) / 2) + getPaddingStart();
        float f4 = this.H > 0 ? ((this.L * i2) / r1) + measuredWidth : i2 + measuredWidth;
        float measuredHeight = (getMeasuredHeight() - f3) - getPaddingBottom();
        this.W.setColor(this.G);
        canvas.drawCircle(f4, measuredHeight, f3, this.W);
        this.W.setColor(this.B);
        canvas.drawCircle(f4, measuredHeight, f, this.W);
    }

    private final float e(int i2) {
        return (AppUtil.getScreenWidth() * i2) / this.f76265y;
    }

    private final boolean f(int i2) {
        return i2 >= getPaddingLeft() && i2 <= getWidth() - getPaddingRight();
    }

    @SuppressLint({"CustomViewStyleable"})
    private final void g(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.ProgressSeekBar);
        this.f = typedArrayObtainStyledAttributes.getColor(R.styleable.ProgressSeekBar_sb_progress_color_first, this.f);
        this.f76259g = typedArrayObtainStyledAttributes.getColor(R.styleable.ProgressSeekBar_sb_progress_color_second, this.f76259g);
        this.f76257c = typedArrayObtainStyledAttributes.getInt(R.styleable.ProgressSeekBar_sb_dimen_bg_h, this.f76257c);
        this.f76258d = typedArrayObtainStyledAttributes.getInt(R.styleable.ProgressSeekBar_sb_dimen_bg_w, this.f76258d);
        this.f76265y = typedArrayObtainStyledAttributes.getInt(R.styleable.ProgressSeekBar_sb_dimen_design_width, this.f76265y);
        this.f76266z = typedArrayObtainStyledAttributes.getInt(R.styleable.ProgressSeekBar_sb_dimen_thumb_inside_radius, this.f76266z);
        this.A = typedArrayObtainStyledAttributes.getInt(R.styleable.ProgressSeekBar_sb_dimen_thumb_outside_radius, this.A);
        this.B = typedArrayObtainStyledAttributes.getColor(R.styleable.ProgressSeekBar_sb_color_thumb_inside_radius, this.B);
        this.G = typedArrayObtainStyledAttributes.getColor(R.styleable.ProgressSeekBar_sb_color_thumb_outside_radius, this.G);
        this.H = typedArrayObtainStyledAttributes.getInt(R.styleable.ProgressSeekBar_sb_dimen_max, this.H);
        this.L = typedArrayObtainStyledAttributes.getInt(R.styleable.ProgressSeekBar_sb_dimen_cur_progress, this.L);
        this.M = typedArrayObtainStyledAttributes.getColor(R.styleable.ProgressSeekBar_sb_color_percentStr_text, this.M);
        this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ProgressSeekBar_sb_dimen_percentStr_text_size, this.N);
        this.P = typedArrayObtainStyledAttributes.getInt(R.styleable.ProgressSeekBar_sb_dimen_percentStr_max, this.P);
        this.Q = typedArrayObtainStyledAttributes.getInt(R.styleable.ProgressSeekBar_sb_dimen_percentStr_min, this.Q);
        this.R = typedArrayObtainStyledAttributes.getInt(R.styleable.ProgressSeekBar_sb_dimen_percentStr_text_margin_top, this.R);
        this.S = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ProgressSeekBar_sb_boolean_percentStr_range, false);
        this.T = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ProgressSeekBar_sb_boolean_percentStr_center, false);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ProgressSeekBar_sb_dimen_percentStr_unity);
        if (string == null) {
            string = "";
        }
        this.V = string;
        typedArrayObtainStyledAttributes.recycle();
        h();
    }

    private final void h() {
        this.f76260k0.setColor(this.M);
        this.f76260k0.setTextSize(this.N);
        this.f76260k0.setTextAlign(Paint.Align.CENTER);
    }

    private final void i(int i2, boolean z2) {
        this.k1 = true;
        l((i2 * this.H) / getWidth(), z2);
    }

    static /* synthetic */ void j(ProgressSeekBarV1 progressSeekBarV1, int i2, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        progressSeekBarV1.i(i2, z2);
    }

    private final void m(int i2) {
        this.L = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(i2, 0), this.H);
        invalidate();
    }

    public static /* synthetic */ void updateProgressUI$default(ProgressSeekBarV1 progressSeekBarV1, int i2, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        progressSeekBarV1.l(i2, z2);
    }

    public final int a(int i2) {
        int i3;
        int i5;
        int i6 = this.P;
        int i7 = this.Q;
        int i8 = i6 - i7;
        if (this.S) {
            int i9 = this.H;
            i3 = ((float) i2) % (((float) i9) / ((float) i8)) > 0.0f ? 1 : 0;
            i5 = i9 > 0 ? ((i8 * i2) / i9) + i7 : i7;
            if (i3 != 0) {
                i5++;
            }
        } else {
            int i10 = this.H;
            int i11 = i8 + 1;
            boolean z2 = ((float) i2) % (((float) i10) / ((float) i11)) > 0.0f;
            i3 = i10 > 0 ? (i11 * i2) / i10 : 0;
            i5 = z2 ? i3 + 1 : i3;
        }
        return RangesKt.coerceAtMost(RangesKt.coerceAtLeast(i5, i7), this.P);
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
                case -944851022:
                    if (str.equals("sb_progress_color_first")) {
                        this.f = ResUtil.getColor(iIntValue);
                        break;
                    } else {
                        break;
                    }
                case 394607296:
                    if (str.equals("sb_color_thumb_inside_radius")) {
                        this.B = ResUtil.getColor(iIntValue);
                        break;
                    } else {
                        break;
                    }
                case 1142423474:
                    if (str.equals("sb_progress_color_second")) {
                        this.f76259g = ResUtil.getColor(iIntValue);
                        break;
                    } else {
                        break;
                    }
                case 1388035393:
                    if (str.equals("sb_color_thumb_outside_radius")) {
                        this.G = ResUtil.getColor(iIntValue);
                        break;
                    } else {
                        break;
                    }
                case 1697620756:
                    if (str.equals("sb_color_percentStr_text")) {
                        this.M = ResUtil.getColor(iIntValue);
                        break;
                    } else {
                        break;
                    }
            }
        }
        h();
        invalidate();
    }

    public final int getProgressMax() {
        return this.H;
    }

    public final int getRealPercent() {
        int i2;
        int i3;
        int i5 = this.P;
        int i6 = this.Q;
        int i7 = i5 - i6;
        if (this.S) {
            int i8 = this.L;
            int i9 = this.H;
            i2 = ((float) i8) % (((float) i9) / ((float) i7)) > 0.0f ? 1 : 0;
            i3 = i9 > 0 ? ((i7 * i8) / i9) + i6 : i6;
            if (i2 != 0) {
                i3++;
            }
        } else {
            int i10 = this.L;
            int i11 = this.H;
            int i12 = i7 + 1;
            boolean z2 = ((float) i10) % (((float) i11) / ((float) i12)) > 0.0f;
            i2 = i11 > 0 ? (i12 * i10) / i11 : 0;
            i3 = z2 ? i2 + 1 : i2;
        }
        return RangesKt.coerceAtMost(RangesKt.coerceAtLeast(i3, i6), this.P);
    }

    public final int getTextMarginTop() {
        return this.R;
    }

    public final int getTextPercentMax() {
        return this.P;
    }

    public final int getTextPercentMin() {
        return this.Q;
    }

    @NotNull
    public final String getUnity() {
        return this.V;
    }

    public final void k(int i2) {
        int i3 = this.P;
        int i5 = this.Q;
        int i6 = i3 - i5;
        if (i6 == 0) {
            updateProgressUI$default(this, 0, false, 2, null);
            return;
        }
        boolean z2 = this.S;
        int i7 = z2 ? ((i2 - i5) * this.H) / i6 : (i2 * this.H) / (i6 + 1);
        if (!z2) {
            i7 -= (this.H / (i6 + 1)) / 2;
        }
        m(i7);
    }

    public final void l(int i2, boolean z2) {
        int iCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(i2, 0), this.H);
        if (z2) {
            k(a(i2));
        } else {
            this.L = iCoerceAtMost;
            invalidate();
        }
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float fE = e(this.A);
        float fE2 = e(this.f76266z);
        int iE = (int) e(this.f76257c);
        int iE2 = (int) e(this.f76258d);
        int iE3 = (int) (e(this.f76258d) - (2 * fE));
        b(iE2, iE, canvas, fE);
        d(iE3, canvas, fE2, fE);
        c(canvas, iE3, fE);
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
        UtlisKt.loge("PicSeekBar", "onTouchEvent: action = " + action + "; isCanTouch: " + this.l1 + "; eventX: " + x2);
        if (action == 0) {
            this.l1 = f(x2);
            if (!f(x2)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                return false;
            }
            j(this, x2, false, 2, null);
            Function2<? super Integer, ? super Integer, Unit> function2 = this.V0;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(this.L), 1);
            }
            j(this, x2, false, 2, null);
        } else if (action == 1) {
            if (this.l1) {
                i(x2, true);
                Function2<? super Integer, ? super Integer, Unit> function22 = this.V0;
                if (function22 != null) {
                    function22.invoke(Integer.valueOf(this.L), 3);
                }
            } else {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            this.k1 = false;
        } else if (action != 2) {
            if (action == 3) {
                if (this.l1) {
                    i(x2, true);
                    Function2<? super Integer, ? super Integer, Unit> function23 = this.V0;
                    if (function23 != null) {
                        function23.invoke(Integer.valueOf(this.L), 3);
                    }
                }
                this.k1 = false;
            }
        } else if (this.l1 && f(x2)) {
            j(this, x2, false, 2, null);
            Function2<? super Integer, ? super Integer, Unit> function24 = this.V0;
            if (function24 != null) {
                function24.invoke(Integer.valueOf(this.L), 2);
            }
        }
        return true;
    }

    public final void setListener(@NotNull Function2<? super Integer, ? super Integer, Unit> seeBarListener) {
        Intrinsics.checkNotNullParameter(seeBarListener, "seeBarListener");
        this.V0 = seeBarListener;
    }

    public final void setProgressExta(@NotNull ProgressExtraCallback progressExtraCallback) {
        Intrinsics.checkNotNullParameter(progressExtraCallback, "progressExtraCallback");
        this.j1 = progressExtraCallback;
    }

    public final void setProgressMax(int i2) {
        this.H = i2;
    }

    public final void setTextMarginTop(int i2) {
        this.R = i2;
    }

    public final void setTextPercentMax(int i2) {
        this.P = i2;
    }

    public final void setTextPercentMin(int i2) {
        this.Q = i2;
    }

    public final void setUnity(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.V = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressSeekBarV1(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76257c = 4;
        this.f76258d = 270;
        this.f = ResUtil.getColor(com.govee.ui.R.color.ui_seekbar_style_4_1);
        this.f76259g = ResUtil.getColor(com.govee.ui.R.color.ui_seekbar_style_4_2);
        this.f76261p = new Paint(1);
        this.f76262v = new Paint(1);
        this.f76263w = new RectF();
        this.f76264x = new RectF();
        this.f76265y = 375;
        this.f76266z = 9;
        this.A = 12;
        this.B = ResUtil.getColor(com.govee.ui.R.color.FFFFFFFF);
        this.G = ResUtil.getColor(com.govee.ui.R.color.FFE6E6E6);
        this.H = 100;
        this.M = ResUtil.getColor(com.govee.ui.R.color.FF666666);
        this.N = (int) e(14);
        this.P = 100;
        this.V = "";
        this.W = new Paint(1);
        this.f76260k0 = new Paint(1);
        if (attributeSet != null) {
            g(attributeSet);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProgressSeekBarV1(@NotNull Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProgressSeekBarV1(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ProgressSeekBarV1(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}