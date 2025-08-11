package com.govee.base_h71xx.base.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.govee.base2home.util.NumberUtil;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.view.ComponentSeekbarLayout;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.ui.component.LinearProgressSeekBarV1;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.util.ResUtil;
import com.zhy.android.percent.support.PercentLayoutHelper;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nComponentSeekbarLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComponentSeekbarLayout.kt\ncom/govee/base_h71xx/base/view/ComponentSeekbarLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,218:1\n1#2:219\n*E\n"})
/* loaded from: classes9.dex */
public final class ComponentSeekbarLayout extends ConstraintLayout {
    private int A;
    private boolean B;
    private boolean G;

    @Nullable
    private Function1<? super Integer, Unit> H;

    @Nullable
    private CanClickListener L;

    /* renamed from: c, reason: collision with root package name */
    private int f76655c;

    /* renamed from: d, reason: collision with root package name */
    private int f76656d;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private String f76657g;

    /* renamed from: p, reason: collision with root package name */
    @Nullable
    private Integer f76658p;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private final Lazy f76659v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private final Lazy f76660w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private final Lazy f76661x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    private final Lazy f76662y;

    /* renamed from: z, reason: collision with root package name */
    private int f76663z;

    public interface CanClickListener {
        boolean canClick();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ComponentSeekbarLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final ImageView getIvIcon() {
        return (ImageView) this.f76661x.getValue();
    }

    private final LinearProgressSeekBarV1 getMSeekbar() {
        return (LinearProgressSeekBarV1) this.f76660w.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getMTvPercent() {
        return (TextView) this.f76659v.getValue();
    }

    private final TextView getTvlLabelTitle() {
        return (TextView) this.f76662y.getValue();
    }

    @SuppressLint({"CustomViewStyleable"})
    private final void h(AttributeSet attributeSet, int i2) {
        if (attributeSet != null) {
            j(attributeSet);
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.AbsComponentSeekbar, i2, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f76663z = typedArrayObtainStyledAttributes.getInt(R.styleable.AbsComponentSeekbar_maxProgress, 0);
        this.A = typedArrayObtainStyledAttributes.getInt(R.styleable.AbsComponentSeekbar_minProgress, 0);
        this.B = typedArrayObtainStyledAttributes.getBoolean(R.styleable.AbsComponentSeekbar_needCalculate, false);
        this.G = typedArrayObtainStyledAttributes.getBoolean(R.styleable.AbsComponentSeekbar_showPencent, true);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.AbsComponentSeekbar_label_title);
        if (string == null) {
            string = "";
        }
        this.f76657g = string;
        this.f76658p = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R.styleable.AbsComponentSeekbar_label_icon, -1));
        this.f76655c = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.AbsComponentSeekbar_seekbar_with, (int) UtlisKt.getDp(175));
        this.f76656d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.AbsComponentSeekbar_layout_margin_end, (int) UtlisKt.getDp(26));
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.AbsComponentSeekbar_layout_margin_start, (int) UtlisKt.getDp(7));
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void i() {
        int iIntValue;
        ImageView ivIcon;
        n();
        TextView mTvPercent = getMTvPercent();
        if (mTvPercent != null) {
            Ext4ViewKt.visibleByBoolean(mTvPercent, this.G);
        }
        Integer num = this.f76658p;
        if (num != null && (iIntValue = num.intValue()) > 0 && (ivIcon = getIvIcon()) != null) {
            ivIcon.setImageDrawable(ResUtil.getDrawable(iIntValue));
        }
        TextView tvlLabelTitle = getTvlLabelTitle();
        if (tvlLabelTitle != null) {
            tvlLabelTitle.setText(this.f76657g);
        }
        LinearProgressSeekBarV1 mSeekbar = getMSeekbar();
        if (mSeekbar != null) {
            mSeekbar.setMax(RangesKt.coerceAtLeast(this.f76663z - this.A, 1));
        }
        LinearProgressSeekBarV1 mSeekbar2 = getMSeekbar();
        if (mSeekbar2 != null) {
            mSeekbar2.setSeekBarListenerWithCheckCanClick(new LinearProgressSeekBarV1.ISeekBarListenerWithCheckCanClick() { // from class: com.govee.base_h71xx.base.view.ComponentSeekbarLayout$initData$2
                @Override // com.govee.ui.component.LinearProgressSeekBarV1.ISeekBarListenerWithCheckCanClick
                public boolean canClick() {
                    ComponentSeekbarLayout.CanClickListener canClickListener = this.f76664a.getCanClickListener();
                    if (canClickListener != null) {
                        return canClickListener.canClick();
                    }
                    return true;
                }

                @Override // com.govee.ui.component.LinearProgressSeekBarV1.ISeekBarListenerWithCheckCanClick
                public void onProgressChangeEnd(int i2) {
                    int iE = this.f76664a.e(i2);
                    LogInfra.Log.d("ComponentSeekbarLayout", "destValue" + iE);
                    Function1<Integer, Unit> onSeekDestValueCallback = this.f76664a.getOnSeekDestValueCallback();
                    if (onSeekDestValueCallback != null) {
                        onSeekDestValueCallback.invoke(Integer.valueOf(iE));
                    }
                }

                @Override // com.govee.ui.component.LinearProgressSeekBarV1.ISeekBarListenerWithCheckCanClick
                public void onProgressUser(int i2) {
                    TextView mTvPercent2;
                    ComponentSeekbarLayout componentSeekbarLayout = this.f76664a;
                    String strG = componentSeekbarLayout.g(i2 + componentSeekbarLayout.A);
                    if (this.f76664a.getMTvPercent() == null || (mTvPercent2 = this.f76664a.getMTvPercent()) == null) {
                        return;
                    }
                    mTvPercent2.setText(strG);
                }
            });
        }
        TextView mTvPercent2 = getMTvPercent();
        if (mTvPercent2 != null) {
            mTvPercent2.setText(g(this.A));
        }
    }

    private final void j(AttributeSet attributeSet) {
        LinearProgressSeekBarV1 mSeekbar = getMSeekbar();
        if (mSeekbar != null) {
            mSeekbar.c(attributeSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView k(ComponentSeekbarLayout componentSeekbarLayout) {
        return (ImageView) componentSeekbarLayout.findViewById(R.id.ivIcon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinearProgressSeekBarV1 l(ComponentSeekbarLayout componentSeekbarLayout) {
        return (LinearProgressSeekBarV1) componentSeekbarLayout.findViewById(R.id.lpSeekbar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView m(ComponentSeekbarLayout componentSeekbarLayout) {
        return (TextView) componentSeekbarLayout.findViewById(R.id.tvPercent);
    }

    private final void n() {
        ImageView ivIcon;
        LinearProgressSeekBarV1 mSeekbar;
        LinearProgressSeekBarV1 mSeekbar2 = getMSeekbar();
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) (mSeekbar2 != null ? mSeekbar2.getLayoutParams() : null);
        if (layoutParams != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = this.f76655c;
        }
        if (layoutParams != null) {
            layoutParams.setMarginEnd(this.f76656d);
        }
        if (layoutParams != null && (mSeekbar = getMSeekbar()) != null) {
            mSeekbar.setLayoutParams(layoutParams);
        }
        ImageView ivIcon2 = getIvIcon();
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) (ivIcon2 != null ? ivIcon2.getLayoutParams() : null);
        if (layoutParams2 != null) {
            layoutParams2.setMarginStart(this.f);
        }
        if (layoutParams2 == null || (ivIcon = getIvIcon()) == null) {
            return;
        }
        ivIcon.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView o(ComponentSeekbarLayout componentSeekbarLayout) {
        return (TextView) componentSeekbarLayout.findViewById(R.id.tvLabel);
    }

    public static /* synthetic */ void updateProgress$default(ComponentSeekbarLayout componentSeekbarLayout, int i2, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        componentSeekbarLayout.q(i2, z2);
    }

    public final int e(int i2) {
        return i2 + this.A;
    }

    public final int f(int i2) {
        return RangesKt.coerceAtLeast(0, i2 - this.A);
    }

    @NotNull
    public final String g(int i2) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(i2, this.f76663z), this.A);
        if (!this.B) {
            return iCoerceAtLeast + PercentLayoutHelper.PercentLayoutInfo.BASEMODE.PERCENT;
        }
        return NumberUtil.calculatePercent(this.f76663z, this.A, iCoerceAtLeast) + PercentLayoutHelper.PercentLayoutInfo.BASEMODE.PERCENT;
    }

    @Nullable
    public final CanClickListener getCanClickListener() {
        return this.L;
    }

    @Nullable
    public final Function1<Integer, Unit> getOnSeekDestValueCallback() {
        return this.H;
    }

    public final int getSeekdestValue() {
        LinearProgressSeekBarV1 mSeekbar = getMSeekbar();
        return e(mSeekbar != null ? mSeekbar.getProgress() : 0);
    }

    public final void p(int i2, int i3, int i5) {
        this.f = i2;
        this.f76656d = i3;
        this.f76655c = i5;
        n();
    }

    public final void q(int i2, boolean z2) {
        String strG = g(i2);
        int iF = f(i2);
        LinearProgressSeekBarV1 mSeekbar = getMSeekbar();
        if (mSeekbar != null) {
            mSeekbar.setProgress(iF);
        }
        LinearProgressSeekBarV1 mSeekbar2 = getMSeekbar();
        if (mSeekbar2 != null) {
            mSeekbar2.setEnabled(z2);
        }
        TextView mTvPercent = getMTvPercent();
        if (mTvPercent != null) {
            mTvPercent.setText(strG);
        }
    }

    public final void setCanClickListener(@Nullable CanClickListener canClickListener) {
        this.L = canClickListener;
    }

    public final void setOnSeekDestValueCallback(@Nullable Function1<? super Integer, Unit> function1) {
        this.H = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ComponentSeekbarLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ComponentSeekbarLayout(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ComponentSeekbarLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76655c = (int) UtlisKt.getDp(175);
        this.f76656d = (int) UtlisKt.getDp(26);
        this.f = (int) UtlisKt.getDp(7);
        this.f76657g = "";
        this.f76659v = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.k0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentSeekbarLayout.m(this.f76819c);
            }
        });
        this.f76660w = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.l0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentSeekbarLayout.l(this.f76821c);
            }
        });
        this.f76661x = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.m0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentSeekbarLayout.k(this.f76823c);
            }
        });
        this.f76662y = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.n0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentSeekbarLayout.o(this.f76826c);
            }
        });
        this.f76663z = 100;
        this.A = 1;
        this.G = true;
        LayoutInflater.from(context).inflate(R.layout.h71xx_component_base_seekbar_layout, (ViewGroup) this, true);
        h(attributeSet, i2);
        i();
    }
}