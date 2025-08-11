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

@SourceDebugExtension({"SMAP\nProgressSeekBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressSeekBar.kt\ncom/govee/base_h71xx/base/custom_view/ProgressSeekBar\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,470:1\n1#2:471\n*E\n"})
/* loaded from: classes9.dex */
public final class ProgressSeekBar extends View implements ISkinView {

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
    private int f76247c;

    /* renamed from: d, reason: collision with root package name */
    private int f76248d;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private int f76249g;

    @Nullable
    private ProgressExtraCallback j1;

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    private final Paint f76250k0;
    private boolean k1;
    private boolean l1;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    private final Paint f76251p;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private final Paint f76252v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private RectF f76253w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private RectF f76254x;

    /* renamed from: y, reason: collision with root package name */
    private int f76255y;

    /* renamed from: z, reason: collision with root package name */
    private int f76256z;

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

    public /* synthetic */ ProgressSeekBar(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    private final void a(int i2, int i3, Canvas canvas, float f) {
        this.f76251p.setColor(this.f);
        this.f76252v.setColor(this.f76249g);
        float measuredWidth = ((getMeasuredWidth() - i2) / 2) + getPaddingStart();
        float measuredHeight = getMeasuredHeight() - f;
        float f3 = i3 / 2;
        float paddingBottom = (measuredHeight - f3) - getPaddingBottom();
        float f4 = i2 + measuredWidth;
        float f5 = i3 + paddingBottom;
        this.f76253w.set(measuredWidth, paddingBottom, f4, f5);
        if (this.H > 0) {
            f4 = measuredWidth + ((this.L * i2) / r2);
        }
        this.f76254x.set(measuredWidth, paddingBottom, f4, f5);
        canvas.drawRoundRect(this.f76253w, f3, f3, this.f76251p);
        canvas.drawRoundRect(this.f76254x, f3, f3, this.f76252v);
    }

    private final void b(Canvas canvas, int i2, float f) {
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
        Paint.FontMetrics fontMetrics = this.f76250k0.getFontMetrics();
        float measuredWidth = ((getMeasuredWidth() - i2) / 2) + getPaddingStart();
        float fD = (fontMetrics.descent - fontMetrics.ascent) + 0.5f + d(this.R);
        float width = this.H > 0 ? ((this.L * i2) / r2) + measuredWidth : i2 + measuredWidth;
        if (this.T) {
            width = getWidth() / 2;
        }
        float fCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(width, fMeasureText + f), (getWidth() - fMeasureText) - f);
        UtlisKt.loge("ProgressSeekBar", "drawPercentText() x:" + fCoerceAtMost);
        canvas.drawText(unityRule, fCoerceAtMost, fD, this.f76250k0);
    }

    private final void c(int i2, Canvas canvas, float f, float f3) {
        float measuredWidth = ((getMeasuredWidth() - i2) / 2) + getPaddingStart();
        float f4 = this.H > 0 ? ((this.L * i2) / r1) + measuredWidth : i2 + measuredWidth;
        float measuredHeight = (getMeasuredHeight() - f3) - getPaddingBottom();
        this.W.setColor(this.G);
        canvas.drawCircle(f4, measuredHeight, f3, this.W);
        this.W.setColor(this.B);
        canvas.drawCircle(f4, measuredHeight, f, this.W);
    }

    private final float d(int i2) {
        return (AppUtil.getScreenWidth() * i2) / this.f76255y;
    }

    private final boolean e(int i2) {
        return i2 >= getPaddingLeft() && i2 <= getWidth() - getPaddingRight();
    }

    private final void f(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.ProgressSeekBar);
        this.f = typedArrayObtainStyledAttributes.getColor(R.styleable.ProgressSeekBar_sb_progress_color_first, this.f);
        this.f76249g = typedArrayObtainStyledAttributes.getColor(R.styleable.ProgressSeekBar_sb_progress_color_second, this.f76249g);
        this.f76247c = typedArrayObtainStyledAttributes.getInt(R.styleable.ProgressSeekBar_sb_dimen_bg_h, this.f76247c);
        this.f76248d = typedArrayObtainStyledAttributes.getInt(R.styleable.ProgressSeekBar_sb_dimen_bg_w, this.f76248d);
        this.f76255y = typedArrayObtainStyledAttributes.getInt(R.styleable.ProgressSeekBar_sb_dimen_design_width, this.f76255y);
        this.f76256z = typedArrayObtainStyledAttributes.getInt(R.styleable.ProgressSeekBar_sb_dimen_thumb_inside_radius, this.f76256z);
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
        g();
    }

    private final void g() {
        this.f76250k0.setColor(this.M);
        this.f76250k0.setTextSize(this.N);
        this.f76250k0.setTextAlign(Paint.Align.CENTER);
    }

    private final void h(int i2) {
        this.k1 = true;
        j((i2 * this.H) / getWidth());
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
                        this.f76249g = ResUtil.getColor(iIntValue);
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
        g();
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

    public final void i(int i2) {
        int i3 = this.P;
        int i5 = this.Q;
        int i6 = i3 - i5;
        if (i6 == 0) {
            j(0);
            return;
        }
        boolean z2 = this.S;
        int i7 = z2 ? ((i2 - i5) * this.H) / i6 : (i2 * this.H) / (i6 + 1);
        if (!z2) {
            i7 -= (this.H / (i6 + 1)) / 2;
        }
        j(i7);
    }

    public final void j(int i2) {
        this.L = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(i2, 0), this.H);
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float fD = d(this.A);
        float fD2 = d(this.f76256z);
        int iD = (int) d(this.f76247c);
        int iD2 = (int) d(this.f76248d);
        int iD3 = (int) (d(this.f76248d) - (2 * fD));
        a(iD2, iD, canvas, fD);
        c(iD3, canvas, fD2, fD);
        b(canvas, iD3, fD);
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
            this.l1 = e(x2);
            if (!e(x2)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                return false;
            }
            h(x2);
            Function2<? super Integer, ? super Integer, Unit> function2 = this.V0;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(this.L), 1);
            }
            h(x2);
        } else if (action == 1) {
            if (this.l1) {
                h(x2);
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
                    h(x2);
                    Function2<? super Integer, ? super Integer, Unit> function23 = this.V0;
                    if (function23 != null) {
                        function23.invoke(Integer.valueOf(this.L), 3);
                    }
                }
                this.k1 = false;
            }
        } else if (this.l1 && e(x2)) {
            h(x2);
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
    public ProgressSeekBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76247c = 4;
        this.f76248d = 270;
        this.f = ResUtil.getColor(com.govee.ui.R.color.ui_seekbar_style_4_1);
        this.f76249g = ResUtil.getColor(com.govee.ui.R.color.ui_seekbar_style_4_2);
        this.f76251p = new Paint(1);
        this.f76252v = new Paint(1);
        this.f76253w = new RectF();
        this.f76254x = new RectF();
        this.f76255y = 375;
        this.f76256z = 9;
        this.A = 12;
        this.B = ResUtil.getColor(com.govee.ui.R.color.FFFFFFFF);
        this.G = ResUtil.getColor(com.govee.ui.R.color.FFE6E6E6);
        this.H = 100;
        this.M = ResUtil.getColor(com.govee.ui.R.color.FF666666);
        this.N = (int) d(14);
        this.P = 100;
        this.V = "";
        this.W = new Paint(1);
        this.f76250k0 = new Paint(1);
        if (attributeSet != null) {
            f(attributeSet);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProgressSeekBar(@NotNull Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProgressSeekBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ProgressSeekBar(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}