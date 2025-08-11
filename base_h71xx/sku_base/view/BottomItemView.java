package com.govee.base_h71xx.sku_base.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import com.govee.base2home.util.TimeFormatM;
import com.govee.base2kt.ext.Ext4NumberKt;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.databinding.H71xxLayoutBottomItemBinding;
import com.govee.ui.dialog.ConfirmDialogV5;
import com.govee.ui.dialog.HintDialog1;
import com.ihoment.base2app.Con4FontSize;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.ResUtil;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class BottomItemView extends ConstraintLayout {
    private int A;
    private int B;

    @Nullable
    private Function1<? super Boolean, Unit> G;

    @Nullable
    private Function0<Unit> H;
    private boolean L;
    private boolean M;
    private boolean N;
    private boolean P;
    private boolean Q;

    @Nullable
    private Drawable R;

    @Nullable
    private Function1<? super View, Unit> S;
    private int T;
    private int V;
    private int W;

    /* renamed from: c, reason: collision with root package name */
    public H71xxLayoutBottomItemBinding f79128c;

    /* renamed from: d, reason: collision with root package name */
    private int f79129d;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private int f79130g;

    /* renamed from: k0, reason: collision with root package name */
    private int f79131k0;

    /* renamed from: p, reason: collision with root package name */
    private int f79132p;

    /* renamed from: v, reason: collision with root package name */
    private int f79133v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private String f79134w;

    /* renamed from: x, reason: collision with root package name */
    private int f79135x;

    /* renamed from: y, reason: collision with root package name */
    private int f79136y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    private String f79137z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BottomItemView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String e() {
        return "inflate";
    }

    private final void f(AttributeSet attributeSet, int i2) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.BottomItemView, i2, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f79129d = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.BottomItemView_root_paddingLeft, this.f79129d);
        this.f = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.BottomItemView_root_paddingTop, this.f);
        this.f79130g = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.BottomItemView_root_paddingBottom, this.f79130g);
        this.f79132p = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.BottomItemView_root_paddingRight, this.f79132p);
        this.f79133v = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.BottomItemView_titleMarginStart, this.f79133v);
        this.R = typedArrayObtainStyledAttributes.getDrawable(R.styleable.BottomItemView_startIcon);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.BottomItemView_titleText);
        if (string == null) {
            string = "";
        }
        this.f79134w = string;
        this.f79135x = typedArrayObtainStyledAttributes.getColor(R.styleable.BottomItemView_titleColor, -1);
        Con4FontSize.Companion companion = Con4FontSize.Companion;
        this.f79136y = (int) companion.calculateFontSizeSpDimension(typedArrayObtainStyledAttributes.getDimension(R.styleable.BottomItemView_titleSize, this.f79136y));
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.BottomItemView_hintText);
        this.f79137z = string2 != null ? string2 : "";
        this.A = typedArrayObtainStyledAttributes.getColor(R.styleable.BottomItemView_hintColor, -1);
        this.B = (int) companion.calculateFontSizeSpDimension(typedArrayObtainStyledAttributes.getDimension(R.styleable.BottomItemView_hintSize, this.f79136y));
        this.M = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BottomItemView_showBivArrow, false);
        this.N = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BottomItemView_showBivSwitch, false);
        this.P = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BottomItemView_showCslIndicatorTime, false);
        this.Q = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BottomItemView_showExplain, false);
        this.T = typedArrayObtainStyledAttributes.getInt(R.styleable.BottomItemView_explainDialogType, 0);
        this.V = typedArrayObtainStyledAttributes.getResourceId(R.styleable.BottomItemView_explainLabelResId, com.govee.ui.R.string.setting_label_switch_vpd);
        this.W = typedArrayObtainStyledAttributes.getResourceId(R.styleable.BottomItemView_explainMsgResId, com.govee.ui.R.string.h71xx_setting_vpd_hint);
        this.f79131k0 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.BottomItemView_explainBtnResId, com.govee.ui.R.string.hint_done_got_it);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void g() {
        final H71xxLayoutBottomItemBinding binding = getBinding();
        binding.f77242y.setText(this.f79134w);
        binding.f77242y.setTextSize(2, this.f79136y);
        binding.f77242y.setTextColor(this.f79135x);
        Drawable drawable = this.R;
        if (drawable != null) {
            binding.f.setImageDrawable(drawable);
        }
        binding.f77241x.setText(this.f79137z);
        binding.f77241x.setTextSize(2, this.B);
        binding.f77241x.setTextColor(this.A);
        ImageView ivRightArrow = binding.f77238p;
        Intrinsics.checkNotNullExpressionValue(ivRightArrow, "ivRightArrow");
        Ext4ViewKt.visibleByBoolean(ivRightArrow, this.M);
        ImageView ivSwitch = binding.f77239v;
        Intrinsics.checkNotNullExpressionValue(ivSwitch, "ivSwitch");
        Ext4ViewKt.visibleByBoolean(ivSwitch, this.N);
        ConstraintLayout cslIndicatorTime = binding.f77235c;
        Intrinsics.checkNotNullExpressionValue(cslIndicatorTime, "cslIndicatorTime");
        Ext4ViewKt.visibleByBoolean(cslIndicatorTime, this.P);
        TextView tvNormalHint = binding.f77241x;
        Intrinsics.checkNotNullExpressionValue(tvNormalHint, "tvNormalHint");
        Ext4ViewKt.visibleByBoolean(tvNormalHint, !this.P);
        ImageView ivRemind = binding.f77237g;
        Intrinsics.checkNotNullExpressionValue(ivRemind, "ivRemind");
        Ext4ViewKt.visibleByBoolean(ivRemind, this.Q);
        Ext4ViewKt.clickWithTrigger$default(binding.f77239v, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.view.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BottomItemView.h(this.f79140c, (ImageView) obj);
            }
        }, 1, null);
        Ext4ViewKt.clickWithTrigger$default(binding.f77237g, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.view.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BottomItemView.i(this.f79141c, binding, (ImageView) obj);
            }
        }, 1, null);
        Ext4ViewKt.clickWithTrigger$default(binding.f77235c, 0L, new Function1() { // from class: com.govee.base_h71xx.sku_base.view.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BottomItemView.j(this.f79143c, (ConstraintLayout) obj);
            }
        }, 1, null);
        binding.f77236d.setPadding(this.f79129d, this.f, this.f79132p, this.f79130g);
        ViewGroup.LayoutParams layoutParams = binding.f77242y.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(this.f79133v);
            binding.f77242y.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(BottomItemView bottomItemView, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        bottomItemView.m(!bottomItemView.L, true);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(BottomItemView bottomItemView, H71xxLayoutBottomItemBinding h71xxLayoutBottomItemBinding, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Function1<? super View, Unit> function1 = bottomItemView.S;
        if (function1 == null) {
            int i2 = bottomItemView.T;
            if (i2 == 0) {
                HintDialog1.showHintDialog1(bottomItemView.getContext(), bottomItemView.W, bottomItemView.f79131k0);
            } else if (i2 == 1) {
                ConfirmDialogV5.showConfirmDialog(bottomItemView.getContext(), ResUtil.getString(bottomItemView.V), ResUtil.getString(bottomItemView.W), ResUtil.getString(bottomItemView.f79131k0), null);
            }
        } else if (function1 != null) {
            ImageView ivRemind = h71xxLayoutBottomItemBinding.f77237g;
            Intrinsics.checkNotNullExpressionValue(ivRemind, "ivRemind");
            function1.invoke(ivRemind);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(BottomItemView bottomItemView, ConstraintLayout it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Function0<Unit> function0 = bottomItemView.H;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f141676a;
    }

    public static /* synthetic */ void setClickAble$default(BottomItemView bottomItemView, boolean z2, float f, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            f = 0.3f;
        }
        bottomItemView.k(z2, f);
    }

    public static /* synthetic */ void updateSwitch$default(BottomItemView bottomItemView, boolean z2, boolean z5, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z5 = false;
        }
        bottomItemView.m(z2, z5);
    }

    @NotNull
    public final H71xxLayoutBottomItemBinding getBinding() {
        H71xxLayoutBottomItemBinding h71xxLayoutBottomItemBinding = this.f79128c;
        if (h71xxLayoutBottomItemBinding != null) {
            return h71xxLayoutBottomItemBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    @Nullable
    public final Function0<Unit> getIndicatorTimeCall() {
        return this.H;
    }

    public final int getMRemindBtnResId() {
        return this.f79131k0;
    }

    public final int getMRemindDialogType() {
        return this.T;
    }

    public final int getMRemindMsgResId() {
        return this.W;
    }

    @Nullable
    public final Function1<View, Unit> getRemindClickListener() {
        return this.S;
    }

    public final int getRemindLabelResId() {
        return this.V;
    }

    @Nullable
    public final Function1<Boolean, Unit> getSwitchOnOffCall() {
        return this.G;
    }

    public final void k(boolean z2, float f) {
        Ext4ViewKt.setAlphaClickByBoolean(getBinding().getRoot(), z2, f);
    }

    public final void l(boolean z2, boolean z5, int i2, int i3, int i5, int i6) {
        H71xxLayoutBottomItemBinding binding = getBinding();
        if (!z2) {
            binding.f77240w.setText("");
            ConstraintLayout cslIndicatorTime = binding.f77235c;
            Intrinsics.checkNotNullExpressionValue(cslIndicatorTime, "cslIndicatorTime");
            Ext4ViewKt.gone(cslIndicatorTime);
            return;
        }
        ConstraintLayout cslIndicatorTime2 = binding.f77235c;
        Intrinsics.checkNotNullExpressionValue(cslIndicatorTime2, "cslIndicatorTime");
        Ext4ViewKt.visible(cslIndicatorTime2);
        if (z5) {
            binding.f77240w.setText(getContext().getString(com.govee.ui.R.string.air_clear_4_h7122_forever_open_hint));
            return;
        }
        binding.f77240w.setText(TimeFormatM.getInstance().w(i2, i3) + " - " + TimeFormatM.getInstance().w(i5, i6));
    }

    public final void m(boolean z2, boolean z5) {
        Function1<? super Boolean, Unit> function1;
        this.L = z2;
        getBinding().f77239v.setImageDrawable(ResUtil.getDrawable(z2 ? com.govee.ui.R.mipmap.new_public_btn_switch_on : com.govee.ui.R.mipmap.new_public_btn_switch_off));
        if (!z5 || (function1 = this.G) == null) {
            return;
        }
        function1.invoke(Boolean.valueOf(this.L));
    }

    public final void setBinding(@NotNull H71xxLayoutBottomItemBinding h71xxLayoutBottomItemBinding) {
        Intrinsics.checkNotNullParameter(h71xxLayoutBottomItemBinding, "<set-?>");
        this.f79128c = h71xxLayoutBottomItemBinding;
    }

    public final void setContainerClick(@NotNull Function1<? super ConstraintLayout, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ConstraintLayout itemContainer = getBinding().f77236d;
        Intrinsics.checkNotNullExpressionValue(itemContainer, "itemContainer");
        Ext4ViewKt.clickWithTrigger$default(itemContainer, 0L, block, 1, null);
    }

    public final void setHint(@NotNull String hint) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        getBinding().f77241x.setText(hint);
    }

    public final void setHintTextColor(int i2) {
        getBinding().f77241x.setTextColor(i2);
    }

    public final void setIndicatorTimeCall(@Nullable Function0<Unit> function0) {
        this.H = function0;
    }

    public final void setItemIconDrawable(@Nullable Drawable drawable) {
        getBinding().f.setImageDrawable(drawable);
    }

    public final void setMRemindBtnResId(int i2) {
        this.f79131k0 = i2;
    }

    public final void setMRemindDialogType(int i2) {
        this.T = i2;
    }

    public final void setMRemindMsgResId(int i2) {
        this.W = i2;
    }

    public final void setRemindClickListener(@Nullable Function1<? super View, Unit> function1) {
        this.S = function1;
    }

    public final void setRemindLabelResId(int i2) {
        this.V = i2;
    }

    public final void setSwitchOnOffCall(@Nullable Function1<? super Boolean, Unit> function1) {
        this.G = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BottomItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ BottomItemView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BottomItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        int color;
        int color2;
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f79129d = isInEditMode() ? 8 : (int) Ext4NumberKt.getDp(8.0f);
        this.f = isInEditMode() ? 5 : (int) Ext4NumberKt.getDp(5.0f);
        this.f79130g = isInEditMode() ? 0 : (int) Ext4NumberKt.getDp(0.0f);
        this.f79132p = isInEditMode() ? 17 : (int) Ext4NumberKt.getDp(17.0f);
        this.f79133v = isInEditMode() ? 2 : (int) Ext4NumberKt.getDp(2.0f);
        this.f79134w = "";
        if (isInEditMode()) {
            color = Color.parseColor("#FF323232");
        } else {
            color = ResUtil.getColor(com.govee.ui.R.color.font_style_24_1_textColor);
        }
        this.f79135x = color;
        this.f79136y = isInEditMode() ? 12 : (int) Con4FontSize.Companion.calculateFontSizeSp(com.govee.ui.R.dimen.font_style_24_1_textSize);
        this.f79137z = "";
        if (isInEditMode()) {
            color2 = Color.parseColor("#FF323232");
        } else {
            color2 = ResUtil.getColor(com.govee.ui.R.color.font_style_24_1_textColor);
        }
        this.A = color2;
        this.B = isInEditMode() ? 12 : (int) Con4FontSize.Companion.calculateFontSizeSp(com.govee.ui.R.dimen.font_style_63_3_textSize);
        this.M = true;
        this.V = com.govee.ui.R.string.h7121_lock_title;
        this.W = com.govee.ui.R.string.h7122_child_lock_dialog_content;
        this.f79131k0 = com.govee.ui.R.string.hint_done_got_it;
        try {
            if (isInEditMode()) {
                View.inflate(context, R.layout.h71xx_layout_bottom_item, this);
            } else {
                setBinding((H71xxLayoutBottomItemBinding) DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.h71xx_layout_bottom_item, this, true));
            }
            f(attributeSet, i2);
            g();
        } catch (Exception e2) {
            SafeLog.Companion companion = SafeLog.Companion;
            String simpleName = BottomItemView.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            companion.eThrowble(simpleName, new Function0() { // from class: com.govee.base_h71xx.sku_base.view.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BottomItemView.e();
                }
            }, e2);
        }
    }
}