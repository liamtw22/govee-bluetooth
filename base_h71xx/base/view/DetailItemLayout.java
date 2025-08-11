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
import com.govee.base_h71xx.utils.UtlisKt;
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

@SourceDebugExtension({"SMAP\nDetailItemLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailItemLayout.kt\ncom/govee/base_h71xx/base/view/DetailItemLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,176:1\n1#2:177\n*E\n"})
/* loaded from: classes9.dex */
public final class DetailItemLayout extends ConstraintLayout {

    @NotNull
    private final Lazy A;
    private boolean B;

    @Nullable
    private Function1<? super Boolean, Unit> G;

    @Nullable
    private Function0<Unit> H;
    private boolean L;
    private boolean M;
    private boolean N;
    private boolean P;
    private boolean Q;
    private int R;
    private int S;
    private int T;
    private int V;

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    private Function0<Unit> f76667c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final String f76668d;

    @NotNull
    private final Lazy f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private final Lazy f76669g;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    private final Lazy f76670p;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private final Lazy f76671v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private final Lazy f76672w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private final Lazy f76673x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    private final Lazy f76674y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    private final Lazy f76675z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DetailItemLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView B(DetailItemLayout detailItemLayout) {
        return (TextView) detailItemLayout.findViewById(R.id.tvArrowhint);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView C(DetailItemLayout detailItemLayout) {
        return (TextView) detailItemLayout.findViewById(R.id.tvLabel);
    }

    private final PercentLinearLayout getBottomLine() {
        return (PercentLinearLayout) this.A.getValue();
    }

    private final View getExtralClickView() {
        return (View) this.f76675z.getValue();
    }

    private final ConstraintLayout getItemContainer() {
        return (ConstraintLayout) this.f.getValue();
    }

    private final ImageView getIvIcon() {
        return (ImageView) this.f76671v.getValue();
    }

    private final ImageView getIvRemind() {
        return (ImageView) this.f76674y.getValue();
    }

    private final ImageView getIvRightArrow() {
        return (ImageView) this.f76670p.getValue();
    }

    private final ImageView getIvSwitch() {
        return (ImageView) this.f76669g.getValue();
    }

    private final TextView getTvArrowhint() {
        return (TextView) this.f76673x.getValue();
    }

    private final TextView getTvLabel() {
        return (TextView) this.f76672w.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PercentLinearLayout m(DetailItemLayout detailItemLayout) {
        return (PercentLinearLayout) detailItemLayout.findViewById(R.id.bottomLine);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View n(DetailItemLayout detailItemLayout) {
        return detailItemLayout.findViewById(R.id.extralClickView);
    }

    private final void o(AttributeSet attributeSet, int i2) {
        if (attributeSet != null) {
            t();
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.DetailItemLayout, i2, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.L = typedArrayObtainStyledAttributes.getBoolean(R.styleable.DetailItemLayout_showRemind, false);
        this.M = typedArrayObtainStyledAttributes.getBoolean(R.styleable.DetailItemLayout_showBtLine, true);
        this.N = typedArrayObtainStyledAttributes.getBoolean(R.styleable.DetailItemLayout_showSwitch, false);
        this.Q = typedArrayObtainStyledAttributes.getBoolean(R.styleable.DetailItemLayout_showArrowHint, false);
        this.P = typedArrayObtainStyledAttributes.getBoolean(R.styleable.DetailItemLayout_showRightArrow, false);
        this.R = typedArrayObtainStyledAttributes.getResourceId(R.styleable.DetailItemLayout_remindResId, com.govee.ui.R.string.h71xx_setting_vpd_hint);
        this.S = typedArrayObtainStyledAttributes.getResourceId(R.styleable.DetailItemLayout_remindConfirmResId, com.govee.ui.R.string.hint_done_got_it);
        this.T = typedArrayObtainStyledAttributes.getResourceId(R.styleable.DetailItemLayout_labelResId, com.govee.ui.R.string.h7121_lock_title);
        this.V = typedArrayObtainStyledAttributes.getResourceId(R.styleable.DetailItemLayout_iconResId, com.govee.ui.R.mipmap.new_control_icon_mini_suo);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void p() {
        PercentLinearLayout bottomLine = getBottomLine();
        if (bottomLine != null) {
            Ext4ViewKt.visibleByBoolean(bottomLine, this.M);
        }
        ImageView ivIcon = getIvIcon();
        if (ivIcon != null) {
            ivIcon.setImageDrawable(ResUtil.getDrawable(this.V));
        }
        TextView tvLabel = getTvLabel();
        if (tvLabel != null) {
            tvLabel.setText(ResUtil.getText(this.T));
        }
        ImageView ivRemind = getIvRemind();
        if (ivRemind != null) {
            Ext4ViewKt.visibleByBoolean(ivRemind, this.L);
        }
        ImageView ivSwitch = getIvSwitch();
        if (ivSwitch != null) {
            Ext4ViewKt.visibleByBoolean(ivSwitch, this.N);
        }
        ImageView ivRightArrow = getIvRightArrow();
        if (ivRightArrow != null) {
            Ext4ViewKt.visibleByBoolean(ivRightArrow, this.P);
        }
        TextView tvArrowhint = getTvArrowhint();
        if (tvArrowhint != null) {
            Ext4ViewKt.visibleByBoolean(tvArrowhint, this.Q);
        }
        ImageView ivSwitch2 = getIvSwitch();
        if (ivSwitch2 != null) {
            Ext4ViewKt.clickWithTrigger$default(ivSwitch2, 0L, new Function1() { // from class: com.govee.base_h71xx.base.view.q0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DetailItemLayout.s(this.f76835c, (ImageView) obj);
                }
            }, 1, null);
        }
        ImageView ivRemind2 = getIvRemind();
        if (ivRemind2 != null) {
            Ext4ViewKt.clickWithTrigger$default(ivRemind2, 0L, new Function1() { // from class: com.govee.base_h71xx.base.view.t0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DetailItemLayout.q(this.f76844c, (ImageView) obj);
                }
            }, 1, null);
        }
        if (this.P) {
            if (this.N) {
                UtlisKt.loge(this.f76668d, "暂不支持switch 与 arrow 图标同时存在，点击事件未生效");
                return;
            }
            ConstraintLayout itemContainer = getItemContainer();
            if (itemContainer != null) {
                Ext4ViewKt.clickWithTrigger$default(itemContainer, 0L, new Function1() { // from class: com.govee.base_h71xx.base.view.u0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DetailItemLayout.r(this.f76847c, (ConstraintLayout) obj);
                    }
                }, 1, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(DetailItemLayout detailItemLayout, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        HintDialog1.showHintDialog1(detailItemLayout.getContext(), detailItemLayout.R, detailItemLayout.S);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(DetailItemLayout detailItemLayout, ConstraintLayout it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Function0<Unit> function0 = detailItemLayout.H;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(DetailItemLayout detailItemLayout, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        updateSwitch$default(detailItemLayout, !detailItemLayout.B, false, 2, null);
        return Unit.f141676a;
    }

    public static /* synthetic */ void setClickAble$default(DetailItemLayout detailItemLayout, boolean z2, float f, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            f = 0.3f;
        }
        detailItemLayout.A(z2, f);
    }

    private final void t() {
    }

    public static /* synthetic */ void updateSwitch$default(DetailItemLayout detailItemLayout, boolean z2, boolean z5, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z5 = true;
        }
        detailItemLayout.D(z2, z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConstraintLayout v(DetailItemLayout detailItemLayout) {
        return (ConstraintLayout) detailItemLayout.findViewById(R.id.itemContainer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView w(DetailItemLayout detailItemLayout) {
        return (ImageView) detailItemLayout.findViewById(R.id.ivIcon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView x(DetailItemLayout detailItemLayout) {
        return (ImageView) detailItemLayout.findViewById(R.id.ivRemind);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView y(DetailItemLayout detailItemLayout) {
        return (ImageView) detailItemLayout.findViewById(R.id.ivRightArrow);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView z(DetailItemLayout detailItemLayout) {
        return (ImageView) detailItemLayout.findViewById(R.id.ivSwitch);
    }

    public final void A(boolean z2, float f) {
        Ext4ViewKt.setAlphaClickByBoolean((View) getItemContainer(), z2, f);
    }

    public final void D(boolean z2, boolean z5) {
        Function1<? super Boolean, Unit> function1;
        this.B = z2;
        ImageView ivSwitch = getIvSwitch();
        if (ivSwitch != null) {
            ivSwitch.setImageDrawable(ResUtil.getDrawable(this.B ? com.govee.ui.R.mipmap.new_public_btn_switch_on : com.govee.ui.R.mipmap.new_public_btn_switch_off));
        }
        if (!z5 || (function1 = this.G) == null) {
            return;
        }
        function1.invoke(Boolean.valueOf(this.B));
    }

    public final boolean getCommonShowBtLine() {
        return this.M;
    }

    public final int getMIconResId() {
        return this.V;
    }

    public final int getMLabelResId() {
        return this.T;
    }

    public final int getMRemindBtnResId() {
        return this.S;
    }

    public final int getMRemindMsgResId() {
        return this.R;
    }

    public final boolean getMShowArrowHint() {
        return this.Q;
    }

    public final boolean getMShowRemindIcon() {
        return this.L;
    }

    public final boolean getMShowRightArrow() {
        return this.P;
    }

    public final boolean getMShowSwitch() {
        return this.N;
    }

    @Nullable
    public final Function0<Unit> getOnRightArrowInvoke() {
        return this.H;
    }

    @Nullable
    public final Function1<Boolean, Unit> getOnSwitchChangeListener() {
        return this.G;
    }

    public final void setCommonShowBtLine(boolean z2) {
        this.M = z2;
    }

    public final void setExtralClick(@NotNull Function0<Unit> clickAction) {
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        this.f76667c = clickAction;
        View extralClickView = getExtralClickView();
        if (extralClickView != null) {
            Ext4ViewKt.clickDelayV3(extralClickView, clickAction);
        }
    }

    public final void setExtralClickView(boolean z2) {
        View extralClickView;
        View extralClickView2 = getExtralClickView();
        if (extralClickView2 != null) {
            extralClickView2.setEnabled(z2);
        }
        View extralClickView3 = getExtralClickView();
        if (extralClickView3 != null) {
            Ext4ViewKt.visibleByBoolean(extralClickView3, z2);
        }
        Function0<Unit> function0 = this.f76667c;
        if (function0 == null || (extralClickView = getExtralClickView()) == null) {
            return;
        }
        Ext4ViewKt.clickDelayV3(extralClickView, function0);
    }

    public final void setMIconResId(int i2) {
        this.V = i2;
    }

    public final void setMLabelResId(int i2) {
        this.T = i2;
    }

    public final void setMRemindBtnResId(int i2) {
        this.S = i2;
    }

    public final void setMRemindMsgResId(int i2) {
        this.R = i2;
    }

    public final void setMShowArrowHint(boolean z2) {
        this.Q = z2;
    }

    public final void setMShowRemindIcon(boolean z2) {
        this.L = z2;
    }

    public final void setMShowRightArrow(boolean z2) {
        this.P = z2;
    }

    public final void setMShowSwitch(boolean z2) {
        this.N = z2;
    }

    public final void setOnRightArrowInvoke(@Nullable Function0<Unit> function0) {
        this.H = function0;
    }

    public final void setOnSwitchChangeListener(@Nullable Function1<? super Boolean, Unit> function1) {
        this.G = function1;
    }

    public final void setSwitchOpen(boolean z2) {
        this.B = z2;
    }

    public final boolean u() {
        return this.B;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DetailItemLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ DetailItemLayout(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DetailItemLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76668d = "DetailItemLayout";
        this.f = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.v0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DetailItemLayout.v(this.f76850c);
            }
        });
        this.f76669g = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.w0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DetailItemLayout.z(this.f76856c);
            }
        });
        this.f76670p = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.x0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DetailItemLayout.y(this.f76859c);
            }
        });
        this.f76671v = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.y0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DetailItemLayout.w(this.f76862c);
            }
        });
        this.f76672w = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.z0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DetailItemLayout.C(this.f76866c);
            }
        });
        this.f76673x = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.a1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DetailItemLayout.B(this.f76783c);
            }
        });
        this.f76674y = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.b1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DetailItemLayout.x(this.f76787c);
            }
        });
        this.f76675z = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.r0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DetailItemLayout.n(this.f76838c);
            }
        });
        this.A = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.s0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DetailItemLayout.m(this.f76841c);
            }
        });
        this.M = true;
        this.R = com.govee.ui.R.string.h71xx_setting_vpd_hint;
        this.S = com.govee.ui.R.string.hint_done_got_it;
        this.T = com.govee.ui.R.string.h7121_lock_title;
        this.V = com.govee.ui.R.mipmap.new_control_icon_mini_suo;
        LayoutInflater.from(context).inflate(R.layout.h71xx_layout_cpt_detail_item, (ViewGroup) this, true);
        o(attributeSet, i2);
        p();
    }
}