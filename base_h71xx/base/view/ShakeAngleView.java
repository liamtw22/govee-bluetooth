package com.govee.base_h71xx.base.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingUtil;
import com.govee.base2home.util.NumberUtil;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.view.ProtractorView;
import com.govee.base_h71xx.base.view.ShakeAngleView;
import com.govee.base_h71xx.databinding.H71xxLayoutShakeAngleBinding;
import com.govee.base_h71xx.utils.UtlisKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nShakeAngleView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShakeAngleView.kt\ncom/govee/base_h71xx/base/view/ShakeAngleView\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,261:1\n32#2,4:262\n*S KotlinDebug\n*F\n+ 1 ShakeAngleView.kt\ncom/govee/base_h71xx/base/view/ShakeAngleView\n*L\n192#1:262,4\n*E\n"})
/* loaded from: classes9.dex */
public final class ShakeAngleView extends ConstraintLayout {

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public static final Companion f76761w = new Companion(null);

    /* renamed from: x, reason: collision with root package name */
    public static final float f76762x = 90.0f;

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    private H71xxLayoutShakeAngleBinding f76763c;

    /* renamed from: d, reason: collision with root package name */
    private int f76764d;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private float f76765g;

    /* renamed from: p, reason: collision with root package name */
    private int f76766p;

    /* renamed from: v, reason: collision with root package name */
    @Nullable
    private IShakeAngleViewListener f76767v;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public interface IShakeAngleViewListener {
        void callBack(int i2, int i3, float f, int i5);

        boolean eventChangeUI();

        boolean isSupportSymmetry();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ShakeAngleView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void e() {
        H71xxLayoutShakeAngleBinding h71xxLayoutShakeAngleBinding = this.f76763c;
        if (h71xxLayoutShakeAngleBinding != null) {
            h71xxLayoutShakeAngleBinding.f77313w.setSelected(this.f76764d == 1);
            h71xxLayoutShakeAngleBinding.f77314x.setSelected(this.f76764d == 2);
            h71xxLayoutShakeAngleBinding.f77312v.setSelected(this.f76764d == 3);
        }
    }

    @SuppressLint({"SetTextI18n"})
    private final void g() {
        final H71xxLayoutShakeAngleBinding h71xxLayoutShakeAngleBinding = this.f76763c;
        if (h71xxLayoutShakeAngleBinding != null) {
            TextView tvLow = h71xxLayoutShakeAngleBinding.f77313w;
            Intrinsics.checkNotNullExpressionValue(tvLow, "tvLow");
            Ext4ViewKt.clickDelay$default(tvLow, 0L, new Function0() { // from class: com.govee.base_h71xx.base.view.s1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ShakeAngleView.h(this.f76842c);
                }
            }, 1, null);
            TextView tvMedium = h71xxLayoutShakeAngleBinding.f77314x;
            Intrinsics.checkNotNullExpressionValue(tvMedium, "tvMedium");
            Ext4ViewKt.clickDelay$default(tvMedium, 0L, new Function0() { // from class: com.govee.base_h71xx.base.view.t1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ShakeAngleView.i(this.f76845c);
                }
            }, 1, null);
            TextView tvHigh = h71xxLayoutShakeAngleBinding.f77312v;
            Intrinsics.checkNotNullExpressionValue(tvHigh, "tvHigh");
            Ext4ViewKt.clickDelay$default(tvHigh, 0L, new Function0() { // from class: com.govee.base_h71xx.base.view.u1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ShakeAngleView.j(this.f76848c);
                }
            }, 1, null);
            ImageView ivSymmetrySwitch = h71xxLayoutShakeAngleBinding.f77309d;
            Intrinsics.checkNotNullExpressionValue(ivSymmetrySwitch, "ivSymmetrySwitch");
            Ext4ViewKt.clickDelay$default(ivSymmetrySwitch, 0L, new Function0() { // from class: com.govee.base_h71xx.base.view.v1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ShakeAngleView.k(this.f76851c);
                }
            }, 1, null);
            h71xxLayoutShakeAngleBinding.f.setListener(new ProtractorView.OnProtractorViewChangeListener() { // from class: com.govee.base_h71xx.base.view.ShakeAngleView$initListener$1$5
                @Override // com.govee.base_h71xx.base.view.ProtractorView.OnProtractorViewChangeListener
                public void onProgressChanged(ProtractorView protractorView, int i2, int i3, int i5) {
                    Intrinsics.checkNotNullParameter(protractorView, "protractorView");
                    h71xxLayoutShakeAngleBinding.f77310g.setText(i5 + "°");
                }

                @Override // com.govee.base_h71xx.base.view.ProtractorView.OnProtractorViewChangeListener
                public void onStopTrackingTouch(ProtractorView protractorView, int i2, int i3, int i5) {
                    Intrinsics.checkNotNullParameter(protractorView, "protractorView");
                    h71xxLayoutShakeAngleBinding.f77310g.setText(i5 + "°");
                    ShakeAngleView.IShakeAngleViewListener iShakeAngleViewListener = this.f76767v;
                    if (iShakeAngleViewListener != null) {
                        iShakeAngleViewListener.callBack(this.getMSpeed(), i5, NumberUtil.divide(i3 + i2, 2, 1), this.getMISymmetry());
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(ShakeAngleView shakeAngleView) {
        IShakeAngleViewListener iShakeAngleViewListener = shakeAngleView.f76767v;
        if (iShakeAngleViewListener != null && iShakeAngleViewListener.eventChangeUI()) {
            shakeAngleView.f76764d = 1;
            shakeAngleView.e();
        }
        IShakeAngleViewListener iShakeAngleViewListener2 = shakeAngleView.f76767v;
        if (iShakeAngleViewListener2 != null) {
            iShakeAngleViewListener2.callBack(1, shakeAngleView.f, shakeAngleView.f76765g, shakeAngleView.f76766p);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(ShakeAngleView shakeAngleView) {
        IShakeAngleViewListener iShakeAngleViewListener = shakeAngleView.f76767v;
        if (iShakeAngleViewListener != null && iShakeAngleViewListener.eventChangeUI()) {
            shakeAngleView.f76764d = 2;
            shakeAngleView.e();
        }
        IShakeAngleViewListener iShakeAngleViewListener2 = shakeAngleView.f76767v;
        if (iShakeAngleViewListener2 != null) {
            iShakeAngleViewListener2.callBack(2, shakeAngleView.f, shakeAngleView.f76765g, shakeAngleView.f76766p);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(ShakeAngleView shakeAngleView) {
        IShakeAngleViewListener iShakeAngleViewListener = shakeAngleView.f76767v;
        if (iShakeAngleViewListener != null && iShakeAngleViewListener.eventChangeUI()) {
            shakeAngleView.f76764d = 3;
            shakeAngleView.e();
        }
        IShakeAngleViewListener iShakeAngleViewListener2 = shakeAngleView.f76767v;
        if (iShakeAngleViewListener2 != null) {
            iShakeAngleViewListener2.callBack(3, shakeAngleView.f, shakeAngleView.f76765g, shakeAngleView.f76766p);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(ShakeAngleView shakeAngleView) {
        int i2 = shakeAngleView.f76766p == 1 ? 0 : 1;
        int i3 = shakeAngleView.f;
        float f = shakeAngleView.f76765g;
        if (i2 == 0) {
            if (i3 % 10 != 0) {
                i3 = (i3 / 10) * 10;
            }
            f = 90.0f;
        }
        IShakeAngleViewListener iShakeAngleViewListener = shakeAngleView.f76767v;
        if (iShakeAngleViewListener != null && iShakeAngleViewListener.eventChangeUI()) {
            shakeAngleView.f(shakeAngleView.f76764d, i3, f, i2);
        }
        IShakeAngleViewListener iShakeAngleViewListener2 = shakeAngleView.f76767v;
        if (iShakeAngleViewListener2 != null) {
            iShakeAngleViewListener2.callBack(shakeAngleView.f76764d, i3, f, i2);
        }
        return Unit.f141676a;
    }

    private final void m() {
        H71xxLayoutShakeAngleBinding h71xxLayoutShakeAngleBinding = this.f76763c;
        if (h71xxLayoutShakeAngleBinding != null) {
            h71xxLayoutShakeAngleBinding.f77309d.setSelected(this.f76766p == 0);
            h71xxLayoutShakeAngleBinding.f.j(this.f76766p == 0);
        }
    }

    @SuppressLint({"SetTextI18n"})
    public final void f(int i2, int i3, float f, int i5) {
        H71xxLayoutShakeAngleBinding h71xxLayoutShakeAngleBinding = this.f76763c;
        if (h71xxLayoutShakeAngleBinding != null) {
            if (h71xxLayoutShakeAngleBinding.f.d()) {
                SafeLog.Companion companion = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(ProtractorView.f76748t1, "initData() 角度正在操作中，拦截刷新  speed = " + i2 + " ; angle = " + i3 + " ");
                    return;
                }
                return;
            }
            this.f76764d = i2;
            this.f = i3;
            this.f76765g = f;
            this.f76766p = i5;
            h71xxLayoutShakeAngleBinding.f77310g.setText(i3 + "°");
            m();
            e();
            h71xxLayoutShakeAngleBinding.f.i((int) (f - NumberUtil.divide(i3, 2, 1)), (int) (f + NumberUtil.divide(i3, 2, 1)));
        }
    }

    public final int getMISymmetry() {
        return this.f76766p;
    }

    public final int getMSpeed() {
        return this.f76764d;
    }

    public final void l(boolean z2) {
        H71xxLayoutShakeAngleBinding h71xxLayoutShakeAngleBinding = this.f76763c;
        if (h71xxLayoutShakeAngleBinding != null) {
            TextView tvMedium = h71xxLayoutShakeAngleBinding.f77314x;
            Intrinsics.checkNotNullExpressionValue(tvMedium, "tvMedium");
            Ext4ViewKt.visibleByBoolean(tvMedium, z2);
        }
    }

    public final void n(int i2, int i3) {
        H71xxLayoutShakeAngleBinding h71xxLayoutShakeAngleBinding = this.f76763c;
        if (h71xxLayoutShakeAngleBinding != null) {
            h71xxLayoutShakeAngleBinding.f.e(i2, i3);
        }
    }

    public final void setMISymmetry(int i2) {
        this.f76766p = i2;
    }

    public final void setMSpeed(int i2) {
        this.f76764d = i2;
    }

    public final void setShakeAngleViewListener(@NotNull IShakeAngleViewListener shakeAngleViewListener) {
        Intrinsics.checkNotNullParameter(shakeAngleViewListener, "shakeAngleViewListener");
        this.f76767v = shakeAngleViewListener;
        H71xxLayoutShakeAngleBinding h71xxLayoutShakeAngleBinding = this.f76763c;
        if (h71xxLayoutShakeAngleBinding != null) {
            Group groupSymmetry = h71xxLayoutShakeAngleBinding.f77308c;
            Intrinsics.checkNotNullExpressionValue(groupSymmetry, "groupSymmetry");
            Ext4ViewKt.visibleByBoolean(groupSymmetry, shakeAngleViewListener.isSupportSymmetry());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ShakeAngleView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ShakeAngleView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ShakeAngleView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = 30;
        this.f76765g = 90.0f;
        if (isInEditMode()) {
            View.inflate(context, R.layout.h71xx_layout_shake_angle, this);
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ShakeAngleView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShakeAngleView_start_offset, UtlisKt.getDp(49));
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShakeAngleView_end_offset, 17.0f);
        typedArrayObtainStyledAttributes.recycle();
        H71xxLayoutShakeAngleBinding h71xxLayoutShakeAngleBinding = (H71xxLayoutShakeAngleBinding) DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.h71xx_layout_shake_angle, this, true);
        this.f76763c = h71xxLayoutShakeAngleBinding;
        if (h71xxLayoutShakeAngleBinding != null) {
            if (h71xxLayoutShakeAngleBinding.f77311p.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                ViewGroup.LayoutParams layoutParams = h71xxLayoutShakeAngleBinding.f77311p.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ((ConstraintLayout.LayoutParams) layoutParams).setMarginStart((int) dimension);
            }
            if (h71xxLayoutShakeAngleBinding.A.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                ViewGroup.LayoutParams layoutParams2 = h71xxLayoutShakeAngleBinding.A.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ((ConstraintLayout.LayoutParams) layoutParams2).setMarginEnd((int) dimension2);
            }
        }
        f(this.f76764d, this.f, this.f76765g, this.f76766p);
        g();
    }
}