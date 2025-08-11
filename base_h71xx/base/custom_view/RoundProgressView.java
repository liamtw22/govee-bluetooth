package com.govee.base_h71xx.base.custom_view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.govee.base_h71xx.R;
import com.ihoment.base2app.skinv2.ISkinView;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.ResUtil;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nRoundProgressView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoundProgressView.kt\ncom/govee/base_h71xx/base/custom_view/RoundProgressView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n1#2:142\n*E\n"})
/* loaded from: classes9.dex */
public final class RoundProgressView extends View implements ISkinView {

    /* renamed from: c, reason: collision with root package name */
    private float f76279c;

    /* renamed from: d, reason: collision with root package name */
    private float f76280d;
    private float f;

    /* renamed from: g, reason: collision with root package name */
    private int f76281g;

    /* renamed from: p, reason: collision with root package name */
    private int f76282p;

    /* renamed from: v, reason: collision with root package name */
    private float f76283v;

    /* renamed from: w, reason: collision with root package name */
    private float f76284w;

    /* renamed from: x, reason: collision with root package name */
    @Nullable
    private Function1<? super Float, Unit> f76285x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    private Paint f76286y;

    public /* synthetic */ RoundProgressView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    private final float a(float f) {
        return (AppUtil.getScreenWidth() * f) / this.f76279c;
    }

    private final void b(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.RoundProgressView);
        this.f76280d = a(typedArrayObtainStyledAttributes.getFloat(R.styleable.RoundProgressView_ring_radius, this.f76280d));
        this.f = a(typedArrayObtainStyledAttributes.getFloat(R.styleable.RoundProgressView_ring_width, this.f));
        this.f76281g = typedArrayObtainStyledAttributes.getColor(R.styleable.RoundProgressView_ring_bg, this.f76281g);
        this.f76282p = typedArrayObtainStyledAttributes.getColor(R.styleable.RoundProgressView_ring_progress, this.f76282p);
        this.f76283v = typedArrayObtainStyledAttributes.getFloat(R.styleable.RoundProgressView_progress_max, this.f76283v);
        this.f76284w = typedArrayObtainStyledAttributes.getFloat(R.styleable.RoundProgressView_progress_def, this.f76284w);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void c() {
        this.f76286y.setStyle(Paint.Style.STROKE);
        this.f76286y.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // com.ihoment.base2app.skinv2.ISkinView
    public void applySkin(@NotNull HashMap<String, Integer> attrMap) {
        Intrinsics.checkNotNullParameter(attrMap, "attrMap");
        for (String str : attrMap.keySet()) {
            Integer num = attrMap.get(str);
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            if (Intrinsics.areEqual(str, "ring_bg")) {
                this.f76281g = ResUtil.getColor(iIntValue);
            } else if (Intrinsics.areEqual(str, "ring_progress")) {
                this.f76282p = ResUtil.getColor(iIntValue);
            }
        }
        invalidate();
    }

    public final void d(float f) {
        this.f76284w = f;
        invalidate();
    }

    public final float getProgressMax() {
        return this.f76283v;
    }

    @NotNull
    public final Paint getRingPaint() {
        return this.f76286y;
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        this.f76286y.setColor(this.f76281g);
        this.f76286y.setStrokeWidth(this.f);
        canvas.drawCircle(width, height, this.f76280d, this.f76286y);
        canvas.save();
        canvas.rotate(-90.0f, width, height);
        this.f76286y.setColor(this.f76282p);
        float f = this.f / 2;
        RectF rectF = new RectF(f, f, getWidth() - f, getHeight() - f);
        float f3 = (this.f76284w * 360.0f) / this.f76283v;
        canvas.drawArc(rectF, 360.0f - f3, f3, false, this.f76286y);
        Function1<? super Float, Unit> function1 = this.f76285x;
        if (function1 != null) {
            function1.invoke(Float.valueOf(this.f76284w));
        }
        canvas.restore();
    }

    public final void setProgressListener(@NotNull Function1<? super Float, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f76285x = listener;
    }

    public final void setProgressMax(float f) {
        this.f76283v = f;
    }

    public final void setRingPaint(@NotNull Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<set-?>");
        this.f76286y = paint;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76279c = 375.0f;
        this.f76280d = 60.5f;
        this.f = 7.0f;
        this.f76281g = ResUtil.getColor(com.govee.ui.R.color.ui_loading_style_8_1_color);
        this.f76282p = ResUtil.getColor(com.govee.ui.R.color.ui_loading_style_8_2_color);
        this.f76283v = 100.0f;
        this.f76286y = new Paint(1);
        if (attributeSet != null) {
            b(attributeSet);
        }
        c();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundProgressView(@NotNull Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ RoundProgressView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}