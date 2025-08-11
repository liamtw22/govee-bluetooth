package com.govee.base_h71xx.base.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.view.H71xxRangeSeekBar;
import com.govee.base_h71xx.databinding.H71xxLayoutRangeSeekBarViewBinding;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class H71xxRangeSeekBarView extends ConstraintLayout {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final H71xxLayoutRangeSeekBarViewBinding f76730c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public H71xxRangeSeekBarView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(H71xxRangeSeekBarView h71xxRangeSeekBarView) {
        h71xxRangeSeekBarView.f76730c.f.d();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(H71xxRangeSeekBarView h71xxRangeSeekBarView) {
        h71xxRangeSeekBarView.f76730c.f.h();
        return Unit.f141676a;
    }

    @SuppressLint({"SetTextI18n"})
    public final void e(int i2, int i3, @NotNull String suffix) {
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        this.f76730c.f77287p.setText(i2 + suffix);
        this.f76730c.f77286g.setText(i3 + suffix);
        this.f76730c.f.l(i2, i3);
        this.f76730c.f.setConfig(new H71xxRangeSeekBar.Config(null, null, null, null, null, suffix, 31, null));
    }

    @SuppressLint({"SetTextI18n"})
    public final void f(float f, float f3, @NotNull String suffix, int i2) {
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        this.f76730c.f77287p.setText(f + suffix);
        this.f76730c.f77286g.setText(f3 + suffix);
        this.f76730c.f.m(f, f3, i2);
        this.f76730c.f.setConfig(new H71xxRangeSeekBar.Config(null, null, null, null, null, suffix, 31, null));
    }

    @NotNull
    public final H71xxLayoutRangeSeekBarViewBinding getRangeBinding() {
        return this.f76730c;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public H71xxRangeSeekBarView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ H71xxRangeSeekBarView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public H71xxRangeSeekBarView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        H71xxLayoutRangeSeekBarViewBinding h71xxLayoutRangeSeekBarViewBinding = (H71xxLayoutRangeSeekBarViewBinding) DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.h71xx_layout_range_seek_bar_view, this, true);
        this.f76730c = h71xxLayoutRangeSeekBarViewBinding;
        ImageView ivAdd = h71xxLayoutRangeSeekBarViewBinding.f77284c;
        Intrinsics.checkNotNullExpressionValue(ivAdd, "ivAdd");
        Ext4ViewKt.clickDelay$default(ivAdd, 0L, new Function0() { // from class: com.govee.base_h71xx.base.view.i1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return H71xxRangeSeekBarView.c(this.f76814c);
            }
        }, 1, null);
        ImageView ivMinus = h71xxLayoutRangeSeekBarViewBinding.f77285d;
        Intrinsics.checkNotNullExpressionValue(ivMinus, "ivMinus");
        Ext4ViewKt.clickDelay$default(ivMinus, 0L, new Function0() { // from class: com.govee.base_h71xx.base.view.j1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return H71xxRangeSeekBarView.d(this.f76817c);
            }
        }, 1, null);
    }
}