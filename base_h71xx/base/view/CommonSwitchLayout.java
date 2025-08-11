package com.govee.base_h71xx.base.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.ui.dialog.ConfirmDialogV5;
import com.govee.ui.dialog.HintDialog1;
import com.ihoment.base2app.util.ResUtil;
import com.zhy.android.percent.support.PercentLinearLayout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nCommonSwitchLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonSwitchLayout.kt\ncom/govee/base_h71xx/base/view/CommonSwitchLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,233:1\n1#2:234\n*E\n"})
/* loaded from: classes9.dex */
public final class CommonSwitchLayout extends ConstraintLayout {
    private boolean A;
    private boolean B;
    private boolean G;
    private boolean H;
    private int L;

    @NotNull
    private String M;
    private int N;
    private int P;
    private int Q;
    private int R;
    private int S;

    @Nullable
    private Function0<Unit> T;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final Lazy f76604c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final Lazy f76605d;

    @NotNull
    private final Lazy f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private final Lazy f76606g;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    private final Lazy f76607p;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private final Lazy f76608v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private final Lazy f76609w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private final Lazy f76610x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f76611y;

    /* renamed from: z, reason: collision with root package name */
    @Nullable
    private Function1<? super Boolean, Unit> f76612z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommonSwitchLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final PercentLinearLayout getBottomLine() {
        return (PercentLinearLayout) this.f76610x.getValue();
    }

    private final ConstraintLayout getItemContainer() {
        return (ConstraintLayout) this.f76604c.getValue();
    }

    private final ImageView getIvIcon() {
        return (ImageView) this.f.getValue();
    }

    private final ImageView getIvRemind() {
        return (ImageView) this.f76608v.getValue();
    }

    private final ImageView getIvRightArrow() {
        return (ImageView) this.f76609w.getValue();
    }

    private final ImageView getIvSwitch() {
        return (ImageView) this.f76605d.getValue();
    }

    private final TextView getTvLabel() {
        return (TextView) this.f76606g.getValue();
    }

    private final TextView getTvRightDesc() {
        return (TextView) this.f76607p.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PercentLinearLayout l(CommonSwitchLayout commonSwitchLayout) {
        return (PercentLinearLayout) commonSwitchLayout.findViewById(R.id.bottomLine);
    }

    private final void m(AttributeSet attributeSet, int i2) {
        if (attributeSet != null) {
            r();
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.CommonSwitchLayout, i2, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.A = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CommonSwitchLayout_showRemindIcon, true);
        this.B = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CommonSwitchLayout_commonShowBtLine, true);
        this.G = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CommonSwitchLayout_commonShowRightDesc, false);
        this.H = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CommonSwitchLayout_showArrowReplaceSwitch, false);
        this.L = typedArrayObtainStyledAttributes.getResourceId(R.styleable.CommonSwitchLayout_remindMsgResId, com.govee.ui.R.string.h71xx_setting_vpd_hint);
        this.N = typedArrayObtainStyledAttributes.getInt(R.styleable.CommonSwitchLayout_remindDialogType, 0);
        this.P = typedArrayObtainStyledAttributes.getResourceId(R.styleable.CommonSwitchLayout_remindBtnResId, com.govee.ui.R.string.hint_done_got_it);
        int i3 = R.styleable.CommonSwitchLayout_commonLabelResId;
        int i5 = com.govee.ui.R.string.setting_label_switch_vpd;
        this.R = typedArrayObtainStyledAttributes.getResourceId(i3, i5);
        this.S = typedArrayObtainStyledAttributes.getResourceId(R.styleable.CommonSwitchLayout_remindLabelResId, i5);
        this.Q = typedArrayObtainStyledAttributes.getResourceId(R.styleable.CommonSwitchLayout_commonIconResId, com.govee.ui.R.mipmap.new_sensor_setting_icon_ludian_vpd);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void n() {
        ConstraintLayout itemContainer;
        ImageView ivIcon = getIvIcon();
        if (ivIcon != null) {
            ivIcon.setImageDrawable(ResUtil.getDrawable(this.Q));
        }
        TextView tvLabel = getTvLabel();
        if (tvLabel != null) {
            tvLabel.setText(getContext().getText(this.R));
        }
        ImageView ivRemind = getIvRemind();
        if (ivRemind != null) {
            Ext4ViewKt.visibleByBoolean(ivRemind, this.A);
        }
        ImageView ivRightArrow = getIvRightArrow();
        if (ivRightArrow != null) {
            Ext4ViewKt.visibleByBoolean(ivRightArrow, this.H);
        }
        ImageView ivSwitch = getIvSwitch();
        if (ivSwitch != null) {
            Ext4ViewKt.visibleByBoolean(ivSwitch, !this.H);
        }
        ImageView ivSwitch2 = getIvSwitch();
        if (ivSwitch2 != null) {
            Ext4ViewKt.clickWithTrigger$default(ivSwitch2, 0L, new Function1() { // from class: com.govee.base_h71xx.base.view.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CommonSwitchLayout.p(this.f76831c, (ImageView) obj);
                }
            }, 1, null);
        }
        PercentLinearLayout bottomLine = getBottomLine();
        if (bottomLine != null) {
            Ext4ViewKt.visibleByBoolean(bottomLine, this.B);
        }
        TextView tvRightDesc = getTvRightDesc();
        if (tvRightDesc != null) {
            Ext4ViewKt.visibleByBoolean(tvRightDesc, this.G);
        }
        if (this.H && (itemContainer = getItemContainer()) != null) {
            Ext4ViewKt.clickWithTrigger$default(itemContainer, 0L, new Function1() { // from class: com.govee.base_h71xx.base.view.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CommonSwitchLayout.q(this.f76834c, (ConstraintLayout) obj);
                }
            }, 1, null);
        }
        ImageView ivRemind2 = getIvRemind();
        if (ivRemind2 != null) {
            Ext4ViewKt.clickWithTrigger$default(ivRemind2, 0L, new Function1() { // from class: com.govee.base_h71xx.base.view.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CommonSwitchLayout.o(this.f76808c, (ImageView) obj);
                }
            }, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(CommonSwitchLayout commonSwitchLayout, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Function0<Unit> function0 = commonSwitchLayout.T;
        if (function0 != null) {
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.f141676a;
        }
        int i2 = commonSwitchLayout.N;
        if (i2 == 0) {
            if (commonSwitchLayout.M.length() > 0) {
                HintDialog1.showHintDialog1(commonSwitchLayout.getContext(), commonSwitchLayout.M, ResUtil.getString(commonSwitchLayout.P));
            } else {
                HintDialog1.showHintDialog1(commonSwitchLayout.getContext(), commonSwitchLayout.L, commonSwitchLayout.P);
            }
        } else if (i2 == 1) {
            ConfirmDialogV5.showConfirmDialog(commonSwitchLayout.getContext(), ResUtil.getString(commonSwitchLayout.S), commonSwitchLayout.M.length() > 0 ? commonSwitchLayout.M : ResUtil.getString(commonSwitchLayout.L), ResUtil.getString(commonSwitchLayout.P), null);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(CommonSwitchLayout commonSwitchLayout, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        updateSwitch$default(commonSwitchLayout, !commonSwitchLayout.f76611y, false, 2, null);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(CommonSwitchLayout commonSwitchLayout, ConstraintLayout it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Function1<? super Boolean, Unit> function1 = commonSwitchLayout.f76612z;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(commonSwitchLayout.f76611y));
        }
        return Unit.f141676a;
    }

    private final void r() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConstraintLayout s(CommonSwitchLayout commonSwitchLayout) {
        return (ConstraintLayout) commonSwitchLayout.findViewById(R.id.itemContainer);
    }

    public static /* synthetic */ void setClickAble$default(CommonSwitchLayout commonSwitchLayout, boolean z2, float f, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            f = 0.3f;
        }
        commonSwitchLayout.x(z2, f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView t(CommonSwitchLayout commonSwitchLayout) {
        return (ImageView) commonSwitchLayout.findViewById(R.id.ivIcon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView u(CommonSwitchLayout commonSwitchLayout) {
        return (ImageView) commonSwitchLayout.findViewById(R.id.ivRemind);
    }

    public static /* synthetic */ void updateSwitch$default(CommonSwitchLayout commonSwitchLayout, boolean z2, boolean z5, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z5 = true;
        }
        commonSwitchLayout.B(z2, z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView v(CommonSwitchLayout commonSwitchLayout) {
        return (ImageView) commonSwitchLayout.findViewById(R.id.ivRightArrow);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView w(CommonSwitchLayout commonSwitchLayout) {
        return (ImageView) commonSwitchLayout.findViewById(R.id.ivSwitch);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView y(CommonSwitchLayout commonSwitchLayout) {
        return (TextView) commonSwitchLayout.findViewById(R.id.tvLabel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView z(CommonSwitchLayout commonSwitchLayout) {
        return (TextView) commonSwitchLayout.findViewById(R.id.tvRightDesc);
    }

    public final void A(@NotNull String rightDesc) {
        Intrinsics.checkNotNullParameter(rightDesc, "rightDesc");
        TextView tvRightDesc = getTvRightDesc();
        if (tvRightDesc != null) {
            tvRightDesc.setText(rightDesc);
        }
    }

    public final void B(boolean z2, boolean z5) {
        Function1<? super Boolean, Unit> function1;
        this.f76611y = z2;
        ImageView ivSwitch = getIvSwitch();
        if (ivSwitch != null) {
            ivSwitch.setImageDrawable(ResUtil.getDrawable(this.f76611y ? com.govee.ui.R.mipmap.new_public_btn_switch_on : com.govee.ui.R.mipmap.new_public_btn_switch_off));
        }
        if (!z5 || (function1 = this.f76612z) == null) {
            return;
        }
        function1.invoke(Boolean.valueOf(this.f76611y));
    }

    public final boolean getCommonShowBtLine() {
        return this.B;
    }

    @Nullable
    public final Function1<Boolean, Unit> getContainerClickListener() {
        return this.f76612z;
    }

    public final int getMCommonIconResId() {
        return this.Q;
    }

    public final int getMCommonLabelResId() {
        return this.R;
    }

    public final int getMRemindBtnResId() {
        return this.P;
    }

    @Nullable
    public final Function0<Unit> getMRemindClick() {
        return this.T;
    }

    public final int getMRemindDialogType() {
        return this.N;
    }

    public final int getMRemindMsgResId() {
        return this.L;
    }

    public final int getRemindLabelResId() {
        return this.S;
    }

    public final boolean getShowArrowReplaceSwitch() {
        return this.H;
    }

    public final void setBottomLineVisible(boolean z2) {
        this.B = z2;
        PercentLinearLayout bottomLine = getBottomLine();
        if (bottomLine != null) {
            Ext4ViewKt.visibleByBoolean(bottomLine, z2);
        }
    }

    public final void setCommonShowBtLine(boolean z2) {
        this.B = z2;
    }

    public final void setContainerClickListener(@Nullable Function1<? super Boolean, Unit> function1) {
        this.f76612z = function1;
    }

    public final void setMCommonIconResId(int i2) {
        this.Q = i2;
    }

    public final void setMCommonLabelResId(int i2) {
        this.R = i2;
    }

    public final void setMRemindBtnResId(int i2) {
        this.P = i2;
    }

    public final void setMRemindClick(@Nullable Function0<Unit> function0) {
        this.T = function0;
    }

    public final void setMRemindDialogType(int i2) {
        this.N = i2;
    }

    public final void setMRemindMsgResId(int i2) {
        this.L = i2;
    }

    public final void setRemindClickCall(@NotNull Function0<Unit> remindClick) {
        Intrinsics.checkNotNullParameter(remindClick, "remindClick");
        this.T = remindClick;
    }

    public final void setRemindDialogMsg(@NotNull String remindMsg) {
        Intrinsics.checkNotNullParameter(remindMsg, "remindMsg");
        this.M = remindMsg;
    }

    public final void setRemindLabelResId(int i2) {
        this.S = i2;
    }

    public final void setShowArrowReplaceSwitch(boolean z2) {
        this.H = z2;
    }

    public final void x(boolean z2, float f) {
        Ext4ViewKt.setAlphaClickByBoolean((View) getItemContainer(), z2, f);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommonSwitchLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CommonSwitchLayout(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommonSwitchLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76604c = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CommonSwitchLayout.s(this.f76804c);
            }
        });
        this.f76605d = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CommonSwitchLayout.w(this.f76812c);
            }
        });
        this.f = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CommonSwitchLayout.t(this.f76815c);
            }
        });
        this.f76606g = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CommonSwitchLayout.y(this.f76818c);
            }
        });
        this.f76607p = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CommonSwitchLayout.z(this.f76820c);
            }
        });
        this.f76608v = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CommonSwitchLayout.u(this.f76822c);
            }
        });
        this.f76609w = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CommonSwitchLayout.v(this.f76825c);
            }
        });
        this.f76610x = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CommonSwitchLayout.l(this.f76828c);
            }
        });
        this.B = true;
        this.G = true;
        this.L = com.govee.ui.R.string.h71xx_setting_vpd_hint;
        this.M = "";
        this.P = com.govee.ui.R.string.hint_done_got_it;
        this.Q = com.govee.ui.R.mipmap.new_sensor_setting_icon_ludian_vpd;
        int i3 = com.govee.ui.R.string.setting_label_switch_vpd;
        this.R = i3;
        this.S = i3;
        LayoutInflater.from(context).inflate(R.layout.h71xx_component_base_switch_layout, (ViewGroup) this, true);
        m(attributeSet, i2);
        n();
    }
}