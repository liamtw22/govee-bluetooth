package com.govee.base_h71xx.base.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.databinding.H71xxLayoutAbsItemSwitchBinding;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class AbsItemSwitch extends ConstraintLayout {

    /* renamed from: c, reason: collision with root package name */
    public H71xxLayoutAbsItemSwitchBinding f76597c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f76598d;

    @Nullable
    private Function1<? super Boolean, Unit> f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AbsItemSwitch(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void b() {
        setMDatabind((H71xxLayoutAbsItemSwitchBinding) DataBindingUtil.inflate(LayoutInflater.from(getContext()), R.layout.h71xx_layout_abs_item_switch, this, true));
        ConstraintLayout itemContainer = getMDatabind().f77221c;
        Intrinsics.checkNotNullExpressionValue(itemContainer, "itemContainer");
        Ext4ViewKt.clickDelay$default(itemContainer, 0L, new Function0() { // from class: com.govee.base_h71xx.base.view.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbsItemSwitch.c(this.f76793c);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(AbsItemSwitch absItemSwitch) {
        absItemSwitch.setSelectStatus(!absItemSwitch.f76598d);
        Function1<? super Boolean, Unit> function1 = absItemSwitch.f;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(absItemSwitch.f76598d));
        }
        return Unit.f141676a;
    }

    public final boolean d() {
        return this.f76598d;
    }

    @NotNull
    public final H71xxLayoutAbsItemSwitchBinding getMDatabind() {
        H71xxLayoutAbsItemSwitchBinding h71xxLayoutAbsItemSwitchBinding = this.f76597c;
        if (h71xxLayoutAbsItemSwitchBinding != null) {
            return h71xxLayoutAbsItemSwitchBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mDatabind");
        return null;
    }

    @Nullable
    public final Function1<Boolean, Unit> getSwitchStatusCallback() {
        return this.f;
    }

    public final void setItemName(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        getMDatabind().f.setText(name);
    }

    public final void setMDatabind(@NotNull H71xxLayoutAbsItemSwitchBinding h71xxLayoutAbsItemSwitchBinding) {
        Intrinsics.checkNotNullParameter(h71xxLayoutAbsItemSwitchBinding, "<set-?>");
        this.f76597c = h71xxLayoutAbsItemSwitchBinding;
    }

    public final void setSelect(boolean z2) {
        this.f76598d = z2;
    }

    public final void setSelectStatus(boolean z2) {
        this.f76598d = z2;
        getMDatabind().f77222d.setSelected(z2);
    }

    public final void setSwitchStatusCallback(@Nullable Function1<? super Boolean, Unit> function1) {
        this.f = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AbsItemSwitch(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ AbsItemSwitch(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AbsItemSwitch(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        if (isInEditMode()) {
            View.inflate(context, R.layout.h71xx_layout_abs_item_switch, this);
        } else {
            b();
        }
    }
}