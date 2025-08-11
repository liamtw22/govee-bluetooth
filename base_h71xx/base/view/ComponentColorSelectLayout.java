package com.govee.base_h71xx.base.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateOvershootInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.govee.ui.R;
import com.govee.ui.component.ColorSeekbarV1;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.CaughtRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ComponentColorSelectLayout extends ConstraintLayout {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private List<Integer> f76613c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f76614d;
    private boolean f;

    /* renamed from: g, reason: collision with root package name */
    private int f76615g;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    private final Lazy f76616p;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private final Lazy f76617v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private final Lazy f76618w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private final Lazy f76619x;

    /* renamed from: y, reason: collision with root package name */
    @Nullable
    private Function2<? super Integer, ? super Integer, Unit> f76620y;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ComponentColorSelectLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(final int i2, int i3, int i5) throws Resources.NotFoundException {
        TextView mAnimColorIndicator = getMAnimColorIndicator();
        if (mAnimColorIndicator != null) {
            Drawable background = mAnimColorIndicator.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) background).setColor(i2);
            ViewGroup.LayoutParams layoutParams = mAnimColorIndicator.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            int iCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast((AppUtil.getScreenWidth() * 27) / 750, i3 - (mAnimColorIndicator.getWidth() / 2)), (AppUtil.getScreenWidth() * 613) / 750);
            ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = iCoerceAtMost;
            layoutParams2.setMarginStart(iCoerceAtMost);
            mAnimColorIndicator.setLayoutParams(layoutParams2);
            if (i5 != 1) {
                mAnimColorIndicator.setVisibility(0);
            } else {
                g(mAnimColorIndicator, (AppUtil.getScreenWidth() * 164) / 750);
                getHandler().postDelayed(new CaughtRunnable() { // from class: com.govee.base_h71xx.base.view.ComponentColorSelectLayout$animColorIndicator$1$1
                    @Override // com.ihoment.base2app.util.CaughtRunnable
                    protected void runSafe() {
                        this.f76621c.o(2, i2);
                    }
                }, 300L);
            }
        }
    }

    private final void g(final View view, float f) throws Resources.NotFoundException {
        view.clearAnimation();
        AnimationSet animationSet = new AnimationSet(true);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, f);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.anim_palette_dialog_scale_indicator);
        animationSet.setDuration(300L);
        animationSet.setInterpolator(new AnticipateOvershootInterpolator());
        animationSet.addAnimation(animationLoadAnimation);
        animationSet.addAnimation(translateAnimation);
        animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: com.govee.base_h71xx.base.view.ComponentColorSelectLayout$doHideIndicatorAnim$1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (this.f76623a.getContext() != null) {
                    Context context = this.f76623a.getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    if (((Activity) context).isFinishing()) {
                        return;
                    }
                    view.setVisibility(4);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        });
        view.startAnimation(animationSet);
    }

    private final ComponentColorSelectLayout$mAdapter$2$1 getMAdapter() {
        return (ComponentColorSelectLayout$mAdapter$2$1) this.f76619x.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getMAnimColorIndicator() {
        return (TextView) this.f76618w.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ColorSeekbarV1 getMColorSeekbar() {
        return (ColorSeekbarV1) this.f76617v.getValue();
    }

    private final RecyclerView getMRecyclerView() {
        return (RecyclerView) this.f76616p.getValue();
    }

    private final void h(AttributeSet attributeSet, int i2) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.govee.base_h71xx.R.styleable.ComponentColorSelectLayout, i2, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f76614d = typedArrayObtainStyledAttributes.getBoolean(com.govee.base_h71xx.R.styleable.ComponentColorSelectLayout_showColorSeekbar, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static /* synthetic */ void initChooseColor$default(ComponentColorSelectLayout componentColorSelectLayout, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = 0;
        }
        componentColorSelectLayout.i(i2);
    }

    private final void j() {
        final Context context = getContext();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(context) { // from class: com.govee.base_h71xx.base.view.ComponentColorSelectLayout$initData$manager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollHorizontally() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        RecyclerView mRecyclerView = getMRecyclerView();
        if (mRecyclerView != null) {
            mRecyclerView.setLayoutManager(gridLayoutManager);
        }
        ColorSeekbarV1 mColorSeekbar = getMColorSeekbar();
        if (mColorSeekbar != null) {
            mColorSeekbar.setListener(new ColorSeekbarV1.ColorSeekBarListener() { // from class: com.govee.base_h71xx.base.view.v
                @Override // com.govee.ui.component.ColorSeekbarV1.ColorSeekBarListener
                public final void onColorChanging(int i2, int i3, int i5) throws Resources.NotFoundException {
                    this.f76849a.f(i2, i3, i5);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ComponentColorSelectLayout$mAdapter$2$1 k(ComponentColorSelectLayout componentColorSelectLayout) {
        return new ComponentColorSelectLayout$mAdapter$2$1(componentColorSelectLayout, com.govee.base_h71xx.R.layout.h71xx_item_color_select);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView l(ComponentColorSelectLayout componentColorSelectLayout) {
        return (TextView) componentColorSelectLayout.findViewById(com.govee.base_h71xx.R.id.animColorIndicator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ColorSeekbarV1 m(ComponentColorSelectLayout componentColorSelectLayout) {
        return (ColorSeekbarV1) componentColorSelectLayout.findViewById(com.govee.base_h71xx.R.id.colorSeekbar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecyclerView n(ComponentColorSelectLayout componentColorSelectLayout) {
        return (RecyclerView) componentColorSelectLayout.findViewById(com.govee.base_h71xx.R.id.recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(int i2, int i3) {
        Function2<? super Integer, ? super Integer, Unit> function2 = this.f76620y;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(i2), Integer.valueOf(i3));
        }
    }

    public static /* synthetic */ void setModeDatas$default(ComponentColorSelectLayout componentColorSelectLayout, List list, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = -1;
        }
        componentColorSelectLayout.p(list, i2);
    }

    @Nullable
    public final Function2<Integer, Integer, Unit> getOnColorChangeCallback() {
        return this.f76620y;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void i(int i2) {
        ColorSeekbarV1 mColorSeekbar;
        this.f76615g = i2;
        getMAdapter().notifyDataSetChanged();
        if (i2 >= 0 && (mColorSeekbar = getMColorSeekbar()) != null) {
            mColorSeekbar.setColor(this.f76613c.get(this.f76615g).intValue());
        }
        TextView mAnimColorIndicator = getMAnimColorIndicator();
        if (mAnimColorIndicator != null) {
            mAnimColorIndicator.setVisibility(4);
        }
    }

    public final void p(@NotNull List<Integer> list, int i2) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.f76613c = list;
        this.f76615g = i2;
        RecyclerView mRecyclerView = getMRecyclerView();
        if (mRecyclerView != null) {
            mRecyclerView.setAdapter(getMAdapter());
        }
        getMAdapter().setNewInstance(list);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void q(int i2) {
        this.f76615g = this.f76613c.indexOf(Integer.valueOf(i2));
        getMAdapter().notifyDataSetChanged();
        ColorSeekbarV1 mColorSeekbar = getMColorSeekbar();
        if (mColorSeekbar != null) {
            mColorSeekbar.setColor(i2);
        }
        TextView mAnimColorIndicator = getMAnimColorIndicator();
        if (mAnimColorIndicator != null) {
            mAnimColorIndicator.setVisibility(4);
        }
    }

    public final void setOnColorChangeCallback(@Nullable Function2<? super Integer, ? super Integer, Unit> function2) {
        this.f76620y = function2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ComponentColorSelectLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ComponentColorSelectLayout(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ComponentColorSelectLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76613c = new ArrayList();
        this.f76616p = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentColorSelectLayout.n(this.f76837c);
            }
        });
        this.f76617v = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentColorSelectLayout.m(this.f76840c);
            }
        });
        this.f76618w = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentColorSelectLayout.l(this.f76843c);
            }
        });
        LayoutInflater.from(context).inflate(com.govee.base_h71xx.R.layout.h71xx_component_color_select_layout, (ViewGroup) this, true);
        h(attributeSet, i2);
        j();
        this.f76619x = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentColorSelectLayout.k(this.f76846c);
            }
        });
    }
}