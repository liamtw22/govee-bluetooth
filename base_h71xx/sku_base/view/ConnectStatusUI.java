package com.govee.base_h71xx.sku_base.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.databinding.H71xxLayoutConnectStatusBinding;
import com.govee.skubusiness.chain.UiStatus;
import com.govee.skubusiness.ext.UiStatusExtKt;
import com.ihoment.base2app.util.AppUtil;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ConnectStatusUI extends ConstraintLayout {

    /* renamed from: c, reason: collision with root package name */
    public H71xxLayoutConnectStatusBinding f79138c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f79139d;
    private int f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ConnectStatusUI(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void a(AttributeSet attributeSet, int i2) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.ConnectStatusUI, i2, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f79139d = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ConnectStatusUI_connect_statusBarSpace, this.f79139d);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void b(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        getBinding().f77251g.setText(name);
        requestLayout();
    }

    public final void c(@NotNull UiStatus uiStatus, boolean z2) {
        Intrinsics.checkNotNullParameter(uiStatus, "uiStatus");
        H71xxLayoutConnectStatusBinding binding = getBinding();
        ImageView ivBleStatus = binding.f77250d;
        Intrinsics.checkNotNullExpressionValue(ivBleStatus, "ivBleStatus");
        TextView tvBlestatus = binding.f;
        Intrinsics.checkNotNullExpressionValue(tvBlestatus, "tvBlestatus");
        UiStatusExtKt.refreshUiStatusIcon(uiStatus, z2, ivBleStatus, tvBlestatus);
    }

    @NotNull
    public final H71xxLayoutConnectStatusBinding getBinding() {
        H71xxLayoutConnectStatusBinding h71xxLayoutConnectStatusBinding = this.f79138c;
        if (h71xxLayoutConnectStatusBinding != null) {
            return h71xxLayoutConnectStatusBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (this.f == -100) {
            this.f = marginLayoutParams.topMargin;
        }
        if (this.f79139d) {
            marginLayoutParams.topMargin = this.f + AppUtil.getStatusBarHeight(getContext());
            setLayoutParams(marginLayoutParams);
        }
    }

    public final void setBinding(@NotNull H71xxLayoutConnectStatusBinding h71xxLayoutConnectStatusBinding) {
        Intrinsics.checkNotNullParameter(h71xxLayoutConnectStatusBinding, "<set-?>");
        this.f79138c = h71xxLayoutConnectStatusBinding;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ConnectStatusUI(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ConnectStatusUI(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ConnectStatusUI(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = -100;
        if (isInEditMode()) {
            View.inflate(context, R.layout.h71xx_layout_connect_status, this);
        } else {
            setBinding((H71xxLayoutConnectStatusBinding) DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.h71xx_layout_connect_status, this, true));
        }
        a(attributeSet, i2);
    }
}