package com.govee.base_h71xx.base.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.databinding.H71xxLayoutChartViewBinding;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ChartView extends ConstraintLayout {

    /* renamed from: c, reason: collision with root package name */
    public H71xxLayoutChartViewBinding f76603c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ChartView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @NotNull
    public final H71xxLayoutChartViewBinding getMBinding() {
        H71xxLayoutChartViewBinding h71xxLayoutChartViewBinding = this.f76603c;
        if (h71xxLayoutChartViewBinding != null) {
            return h71xxLayoutChartViewBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mBinding");
        return null;
    }

    public final void setMBinding(@NotNull H71xxLayoutChartViewBinding h71xxLayoutChartViewBinding) {
        Intrinsics.checkNotNullParameter(h71xxLayoutChartViewBinding, "<set-?>");
        this.f76603c = h71xxLayoutChartViewBinding;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ChartView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ChartView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ChartView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        if (isInEditMode()) {
            View.inflate(context, R.layout.h71xx_layout_chart_view, this);
        } else {
            setMBinding((H71xxLayoutChartViewBinding) DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.h71xx_layout_chart_view, this, true));
        }
    }
}