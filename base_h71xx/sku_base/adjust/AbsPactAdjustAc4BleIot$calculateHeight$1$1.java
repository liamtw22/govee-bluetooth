package com.govee.base_h71xx.sku_base.adjust;

import android.view.View;
import android.view.ViewGroup;
import com.ihoment.base2app.util.CaughtRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AbsPactAdjustAc4BleIot$calculateHeight$1$1 extends CaughtRunnable {

    /* renamed from: d */
    final /* synthetic */ AbsPactAdjustAc4BleIot f78043d;

    AbsPactAdjustAc4BleIot$calculateHeight$1$1(AbsPactAdjustAc4BleIot absPactAdjustAc4BleIot) {
        this = absPactAdjustAc4BleIot;
    }

    @Override // com.ihoment.base2app.util.CaughtRunnable
    protected void runSafe() {
        int height = nestedScrollViewW2.getHeight();
        View fucView = this.L2().f136507d;
        Intrinsics.checkNotNullExpressionValue(fucView, "fucView");
        ViewGroup.LayoutParams layoutParams = fucView.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        layoutParams.height = height;
        fucView.setLayoutParams(layoutParams);
    }
}