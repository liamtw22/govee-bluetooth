package com.govee.base_h71xx.sku_base.adjust.component.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.IdRes;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.view.AbsComponentSwitch;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ComponentLock extends AbsComponentSwitch {

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private Function0<Unit> f78302g;

    /* renamed from: h, reason: collision with root package name */
    @Nullable
    private ImageView f78303h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComponentLock(@NotNull Context context, @Nullable View view) {
        super(view);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(ComponentLock componentLock) {
        Function0<Unit> function0 = componentLock.f78302g;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(ComponentLock componentLock) {
        Function0<Unit> function0 = componentLock.f78302g;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(ComponentLock componentLock) {
        Function1<Boolean, Unit> function1E = componentLock.e();
        if (function1E != null) {
            function1E.invoke(Boolean.valueOf(!componentLock.k()));
        }
        return Unit.f141676a;
    }

    public final void B(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f78302g = listener;
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentSwitch
    public int f() {
        return R.id.container_lock;
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentSwitch
    public int i() {
        return R.id.iv_lock_switch;
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentSwitch
    public void l() {
        super.l();
        View viewD = d();
        if (viewD != null) {
            ImageView imageView = (ImageView) viewD.findViewById(R.id.iv_lock_remind);
            this.f78303h = imageView;
            if (imageView != null) {
                Ext4ViewKt.clickDelay$default(imageView, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ComponentLock.x(this.f78343c);
                    }
                }, 1, null);
            }
        }
    }

    public final void y(@IdRes int i2, @IdRes int i3, @IdRes int i5) {
        View viewH = h();
        if (viewH != null) {
            n(viewH.findViewById(i2));
            q((ImageView) viewH.findViewById(i3));
            this.f78303h = (ImageView) viewH.findViewById(i5);
            ImageView imageViewG = g();
            if (imageViewG != null) {
                Ext4ViewKt.clickDelay$default(imageViewG, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ComponentLock.z(this.f78341c);
                    }
                }, 1, null);
            }
            ImageView imageView = this.f78303h;
            if (imageView != null) {
                Ext4ViewKt.clickDelay$default(imageView, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ComponentLock.A(this.f78342c);
                    }
                }, 1, null);
            }
        }
    }
}