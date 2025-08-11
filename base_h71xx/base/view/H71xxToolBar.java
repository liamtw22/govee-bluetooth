package com.govee.base_h71xx.base.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.govee.base2home.ui.showguide.ShowGuideView;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.ui.R;
import com.ihoment.base2app.util.ResUtil;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class H71xxToolBar extends ConstraintLayout {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final Lazy f76741c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final Lazy f76742d;

    @NotNull
    private final Lazy f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private final Lazy f76743g;

    /* renamed from: p, reason: collision with root package name */
    @Nullable
    private IToolbarCallBack f76744p;

    public interface IToolbarCallBack {
        void leftViewClick(@NotNull View view);

        void rightViewClick(@NotNull View view);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public H71xxToolBar(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final ImageView getIvTitle() {
        return (ImageView) this.f76743g.getValue();
    }

    private final ImageView getLeftView() {
        return (ImageView) this.f76741c.getValue();
    }

    private final ImageView getRightView() {
        return (ImageView) this.f76742d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(H71xxToolBar h71xxToolBar) {
        IToolbarCallBack iToolbarCallBack = h71xxToolBar.f76744p;
        if (iToolbarCallBack != null) {
            iToolbarCallBack.leftViewClick(h71xxToolBar);
        }
        return Unit.f141676a;
    }

    private final void j() {
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(UtlisKt.getDpInt(6.0f), UtlisKt.getDpInt(6.0f));
        layoutParams.endToEnd = getRightView().getId();
        layoutParams.topToTop = getLeftView().getId();
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = UtlisKt.getDpInt(6.0f);
        layoutParams.setMarginEnd(UtlisKt.getDpInt(3.5f));
        getRightRedView().setLayoutParams(layoutParams);
        ResUtil.setBackground(getRightRedView(), R.drawable.component_bg_setting_flag);
        Ext4ViewKt.visibleByBoolean(getRightRedView(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(H71xxToolBar h71xxToolBar) {
        IToolbarCallBack iToolbarCallBack = h71xxToolBar.f76744p;
        if (iToolbarCallBack != null) {
            iToolbarCallBack.rightViewClick(h71xxToolBar);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView o(Context context) {
        return new ImageView(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView p(Context context) {
        return new ImageView(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View q(Context context) {
        return new View(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView r(Context context) {
        return new ImageView(context);
    }

    public final void g(@NotNull FragmentActivity activity, @NotNull String sku, @NotNull String device) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ShowGuideView showGuideView = new ShowGuideView(context, null, 0, 6, null);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams.setMarginEnd(UtlisKt.getDpInt(3.5f));
        layoutParams.topToTop = getLeftView().getId();
        layoutParams.endToStart = getRightView().getId();
        showGuideView.setLayoutParams(layoutParams);
        addView(showGuideView);
        showGuideView.e(activity, sku, device);
    }

    @NotNull
    public final View getRightRedView() {
        return (View) this.f.getValue();
    }

    @Nullable
    public final IToolbarCallBack getToolbarCallback() {
        return this.f76744p;
    }

    public final void h(@DrawableRes int i2, @DrawableRes int i3) {
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(UtlisKt.getDpInt(34.0f), UtlisKt.getDpInt(34.0f));
        layoutParams.startToStart = 0;
        layoutParams.setMarginStart(UtlisKt.getDpInt(12.0f));
        getLeftView().setLayoutParams(layoutParams);
        getLeftView().setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        getLeftView().setId(View.generateViewId());
        ResUtil.setImageResource(getLeftView(), i2);
        ResUtil.setBackground(getLeftView(), i3);
        Ext4ViewKt.clickDelay$default(getLeftView(), 0L, new Function0() { // from class: com.govee.base_h71xx.base.view.q1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return H71xxToolBar.i(this.f76836c);
            }
        }, 1, null);
    }

    public final void k(@DrawableRes int i2, @DrawableRes int i3) {
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(UtlisKt.getDpInt(34.0f), UtlisKt.getDpInt(34.0f));
        layoutParams.endToEnd = 0;
        layoutParams.setMarginEnd(UtlisKt.getDpInt(12.0f));
        getRightView().setLayoutParams(layoutParams);
        getRightView().setId(View.generateViewId());
        getRightView().setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ResUtil.setImageResource(getRightView(), i2);
        ResUtil.setBackground(getRightView(), i3);
        Ext4ViewKt.clickDelay$default(getRightView(), 0L, new Function0() { // from class: com.govee.base_h71xx.base.view.r1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return H71xxToolBar.l(this.f76839c);
            }
        }, 1, null);
    }

    public final void m(@DrawableRes int i2) {
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(UtlisKt.getDpInt(74.0f), UtlisKt.getDpInt(26.0f));
        layoutParams.topToTop = getLeftView().getId();
        layoutParams.bottomToBottom = getLeftView().getId();
        layoutParams.startToStart = 0;
        layoutParams.endToEnd = 0;
        getIvTitle().setLayoutParams(layoutParams);
        ResUtil.setImageResource(getIvTitle(), i2);
    }

    public final void n() {
        int i2 = R.mipmap.new_home_icon_top_corner_back;
        int i3 = R.drawable.component_bg_public_top_corner;
        h(i2, i3);
        k(R.mipmap.new_home_icon_top_corner_setting, i3);
        m(R.mipmap.new_control_pics_logo_goveelife);
        addView(getIvTitle());
        addView(getLeftView());
        addView(getRightView());
        j();
        addView(getRightRedView());
    }

    public final void setToolbarCallback(@Nullable IToolbarCallBack iToolbarCallBack) {
        this.f76744p = iToolbarCallBack;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public H71xxToolBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ H71xxToolBar(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public H71xxToolBar(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76741c = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.m1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return H71xxToolBar.p(context);
            }
        });
        this.f76742d = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.n1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return H71xxToolBar.r(context);
            }
        });
        this.f = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.o1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return H71xxToolBar.q(context);
            }
        });
        this.f76743g = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.p1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return H71xxToolBar.o(context);
            }
        });
        n();
    }
}