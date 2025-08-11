package com.govee.base_h71xx.base.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import com.govee.base2kt.ext.Ext4NumberKt;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.databinding.H71xxLayoutTimerModeAutoBinding;
import com.govee.ui.R;
import com.ihoment.base2app.util.ResUtil;
import com.zhy.android.percent.support.PercentLayoutHelper;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class TimerAutoModeUI extends ConstraintLayout {

    /* renamed from: c, reason: collision with root package name */
    private final boolean f76770c;

    /* renamed from: d, reason: collision with root package name */
    public H71xxLayoutTimerModeAutoBinding f76771d;

    @NotNull
    private TimerAutoModeBean f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private Function1<? super TimerAutoModeBean, Unit> f76772g;

    /* renamed from: p, reason: collision with root package name */
    @Nullable
    private Function0<Unit> f76773p;

    /* renamed from: v, reason: collision with root package name */
    @Nullable
    private Function0<Unit> f76774v;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimerAutoModeUI(@NotNull Context context) {
        this(context, null, 0, false, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void h() {
        H71xxLayoutTimerModeAutoBinding mBinding = getMBinding();
        ImageView ivComfortableSwitch = mBinding.B;
        Intrinsics.checkNotNullExpressionValue(ivComfortableSwitch, "ivComfortableSwitch");
        Ext4ViewKt.clickDelay$default(ivComfortableSwitch, 0L, new Function0() { // from class: com.govee.base_h71xx.base.view.w1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimerAutoModeUI.i(this.f76857c);
            }
        }, 1, null);
        ImageView ivComfortableRemind = mBinding.A;
        Intrinsics.checkNotNullExpressionValue(ivComfortableRemind, "ivComfortableRemind");
        Ext4ViewKt.clickDelay$default(ivComfortableRemind, 0L, new Function0() { // from class: com.govee.base_h71xx.base.view.x1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimerAutoModeUI.j(this.f76860c);
            }
        }, 1, null);
        ImageView ivTargetSwitch = mBinding.M;
        Intrinsics.checkNotNullExpressionValue(ivTargetSwitch, "ivTargetSwitch");
        Ext4ViewKt.clickDelay$default(ivTargetSwitch, 0L, new Function0() { // from class: com.govee.base_h71xx.base.view.y1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimerAutoModeUI.k(this.f76863c);
            }
        }, 1, null);
        mBinding.f77320c.setListener(new Function2() { // from class: com.govee.base_h71xx.base.view.z1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TimerAutoModeUI.l(this.f76867c, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        ImageView ivAutoCloseSwitch = mBinding.f77326x;
        Intrinsics.checkNotNullExpressionValue(ivAutoCloseSwitch, "ivAutoCloseSwitch");
        Ext4ViewKt.clickDelay$default(ivAutoCloseSwitch, 0L, new Function0() { // from class: com.govee.base_h71xx.base.view.a2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimerAutoModeUI.m(this.f76784c);
            }
        }, 1, null);
        ImageView ivAutoTargetHumidifyRemind = mBinding.f77327y;
        Intrinsics.checkNotNullExpressionValue(ivAutoTargetHumidifyRemind, "ivAutoTargetHumidifyRemind");
        Ext4ViewKt.clickDelay$default(ivAutoTargetHumidifyRemind, 0L, new Function0() { // from class: com.govee.base_h71xx.base.view.b2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimerAutoModeUI.n(this.f76788c);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(TimerAutoModeUI timerAutoModeUI) {
        timerAutoModeUI.f.setSwitchComfortable(!r0.getSwitchComfortable());
        timerAutoModeUI.q();
        Function1<? super TimerAutoModeBean, Unit> function1 = timerAutoModeUI.f76772g;
        if (function1 != null) {
            function1.invoke(timerAutoModeUI.f);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(TimerAutoModeUI timerAutoModeUI) {
        Function0<Unit> function0 = timerAutoModeUI.f76773p;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(TimerAutoModeUI timerAutoModeUI) {
        timerAutoModeUI.f.setTargetSwitch(!r0.isTargetSwitch());
        timerAutoModeUI.r();
        Function1<? super TimerAutoModeBean, Unit> function1 = timerAutoModeUI.f76772g;
        if (function1 != null) {
            function1.invoke(timerAutoModeUI.f);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(TimerAutoModeUI timerAutoModeUI, int i2, int i3) {
        if (timerAutoModeUI.f.getSwitchComfortable()) {
            return Unit.f141676a;
        }
        if (i3 == 3) {
            timerAutoModeUI.f.setHumidifyValue(timerAutoModeUI.getMBinding().f77320c.getRealPercent());
            Function1<? super TimerAutoModeBean, Unit> function1 = timerAutoModeUI.f76772g;
            if (function1 != null) {
                function1.invoke(timerAutoModeUI.f);
            }
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(TimerAutoModeUI timerAutoModeUI) {
        timerAutoModeUI.f.setAutoClose(!r0.getAutoClose());
        timerAutoModeUI.p();
        Function1<? super TimerAutoModeBean, Unit> function1 = timerAutoModeUI.f76772g;
        if (function1 != null) {
            function1.invoke(timerAutoModeUI.f);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(TimerAutoModeUI timerAutoModeUI) {
        Function0<Unit> function0 = timerAutoModeUI.f76774v;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f141676a;
    }

    private final void p() {
        getMBinding().f77326x.setImageDrawable(ResUtil.getDrawable(this.f.getAutoClose() ? R.mipmap.new_public_btn_switch_off : R.mipmap.new_public_btn_switch_on));
    }

    private final void q() {
        getMBinding().B.setImageDrawable(ResUtil.getDrawable(this.f.getSwitchComfortable() ? R.mipmap.new_public_btn_switch_on : R.mipmap.new_public_btn_switch_off));
        ConstraintLayout constraintHumidify = getMBinding().f77321d;
        Intrinsics.checkNotNullExpressionValue(constraintHumidify, "constraintHumidify");
        Ext4ViewKt.setAlphaClickByBoolean$default((ViewGroup) constraintHumidify, !this.f.getSwitchComfortable(), 0.0f, 4, (Object) null);
        boolean z2 = this.f.getSwitchComfortable() || (this.f76770c && !this.f.isTargetSwitch());
        ConstraintLayout groupSeekBar = getMBinding().f77324v;
        Intrinsics.checkNotNullExpressionValue(groupSeekBar, "groupSeekBar");
        Ext4ViewKt.setAlphaClickByBoolean$default((ViewGroup) groupSeekBar, !z2, 0.0f, 4, (Object) null);
    }

    private final void r() {
        getMBinding().M.setImageDrawable(ResUtil.getDrawable(this.f.isTargetSwitch() ? R.mipmap.new_public_btn_switch_on : R.mipmap.new_public_btn_switch_off));
        ConstraintLayout constraintHumidify = getMBinding().f77321d;
        Intrinsics.checkNotNullExpressionValue(constraintHumidify, "constraintHumidify");
        Ext4ViewKt.setAlphaClickByBoolean$default((ViewGroup) constraintHumidify, !this.f.getSwitchComfortable(), 0.0f, 4, (Object) null);
        boolean z2 = this.f.getSwitchComfortable() || (this.f76770c && !this.f.isTargetSwitch());
        ConstraintLayout groupSeekBar = getMBinding().f77324v;
        Intrinsics.checkNotNullExpressionValue(groupSeekBar, "groupSeekBar");
        Ext4ViewKt.setAlphaClickByBoolean$default((ViewGroup) groupSeekBar, !z2, 0.0f, 4, (Object) null);
    }

    public final void g(@NotNull TimerAutoModeBean autoBean, @NotNull Function1<? super TimerAutoModeBean, Unit> modeAutoChange) {
        Intrinsics.checkNotNullParameter(autoBean, "autoBean");
        Intrinsics.checkNotNullParameter(modeAutoChange, "modeAutoChange");
        this.f = autoBean;
        this.f76772g = modeAutoChange;
        q();
        p();
        r();
        getMBinding().f77320c.j(autoBean.getHumidifyValue());
    }

    @Nullable
    public final Function0<Unit> getAutoModeRemindDialog() {
        return this.f76774v;
    }

    @Nullable
    public final Function0<Unit> getComfortableRemindDialog() {
        return this.f76773p;
    }

    @NotNull
    public final H71xxLayoutTimerModeAutoBinding getMBinding() {
        H71xxLayoutTimerModeAutoBinding h71xxLayoutTimerModeAutoBinding = this.f76771d;
        if (h71xxLayoutTimerModeAutoBinding != null) {
            return h71xxLayoutTimerModeAutoBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mBinding");
        return null;
    }

    @SuppressLint({"SetTextI18n"})
    public final void o(int i2, int i3) {
        H71xxLayoutTimerModeAutoBinding mBinding = getMBinding();
        mBinding.W.setText(i2 + PercentLayoutHelper.PercentLayoutInfo.BASEMODE.PERCENT);
        mBinding.V.setText(i3 + PercentLayoutHelper.PercentLayoutInfo.BASEMODE.PERCENT);
        getMBinding().f77320c.h(i2, i3);
    }

    public final void setArrowGravity(int i2) {
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(Ext4NumberKt.getDp4Int(12.0f), Ext4NumberKt.getDp4Int(6.0f));
        if (i2 == 8388611) {
            layoutParams.startToStart = 0;
            layoutParams.setMarginStart(Ext4NumberKt.getDp4Int(40));
        } else if (i2 == 8388613) {
            layoutParams.endToEnd = 0;
            layoutParams.setMarginEnd(Ext4NumberKt.getDp4Int(40));
        }
        getMBinding().H.setLayoutParams(layoutParams);
    }

    public final void setAutoModeRemindDialog(@Nullable Function0<Unit> function0) {
        this.f76774v = function0;
    }

    public final void setComfortableRemindDialog(@Nullable Function0<Unit> function0) {
        this.f76773p = function0;
    }

    public final void setMBinding(@NotNull H71xxLayoutTimerModeAutoBinding h71xxLayoutTimerModeAutoBinding) {
        Intrinsics.checkNotNullParameter(h71xxLayoutTimerModeAutoBinding, "<set-?>");
        this.f76771d = h71xxLayoutTimerModeAutoBinding;
    }

    public final void setRemind(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TextView textView = getMBinding().P;
        textView.setText(str);
        Intrinsics.checkNotNull(textView);
        Ext4ViewKt.visibleByBoolean(textView, true);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimerAutoModeUI(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, false, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimerAutoModeUI(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, false, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ TimerAutoModeUI(Context context, AttributeSet attributeSet, int i2, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? true : z2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimerAutoModeUI(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2, boolean z2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76770c = z2;
        this.f = new TimerAutoModeBean(false, 0, false, false, 15, null);
        if (isInEditMode()) {
            View.inflate(context, com.govee.base_h71xx.R.layout.h71xx_layout_timer_mode_auto, this);
            return;
        }
        setMBinding((H71xxLayoutTimerModeAutoBinding) DataBindingUtil.inflate(LayoutInflater.from(context), com.govee.base_h71xx.R.layout.h71xx_layout_timer_mode_auto, this, true));
        h();
        if (z2) {
            return;
        }
        ImageView ivTargetSwitch = getMBinding().M;
        Intrinsics.checkNotNullExpressionValue(ivTargetSwitch, "ivTargetSwitch");
        Ext4ViewKt.gone(ivTargetSwitch);
    }
}