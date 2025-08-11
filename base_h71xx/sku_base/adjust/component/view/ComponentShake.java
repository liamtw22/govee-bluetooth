package com.govee.base_h71xx.sku_base.adjust.component.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.view.AbsComponentSwitch;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ComponentShake extends AbsComponentSwitch {

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private Function0<Unit> f78320g;

    /* renamed from: h, reason: collision with root package name */
    @Nullable
    private ImageView f78321h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComponentShake(@NotNull Context context, @Nullable View view) {
        super(view);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(ComponentShake componentShake) {
        Function0<Unit> function0 = componentShake.f78320g;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f141676a;
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentSwitch
    public int f() {
        return R.id.container_shake;
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentSwitch
    public int i() {
        return R.id.iv_shake_switch;
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentSwitch
    public void l() {
        super.l();
        View viewD = d();
        if (viewD != null) {
            ImageView imageView = (ImageView) viewD.findViewById(R.id.iv_shake_remind);
            this.f78321h = imageView;
            if (imageView != null) {
                Ext4ViewKt.clickDelay$default(imageView, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ComponentShake.v(this.f78347c);
                    }
                }, 1, null);
            }
        }
    }

    public final void w(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f78320g = listener;
    }
}