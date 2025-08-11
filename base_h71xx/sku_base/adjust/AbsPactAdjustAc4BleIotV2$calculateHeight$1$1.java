package com.govee.base_h71xx.sku_base.adjust;

import android.view.View;
import android.view.ViewGroup;
import com.ihoment.base2app.util.CaughtRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AbsPactAdjustAc4BleIotV2$calculateHeight$1$1 extends CaughtRunnable {

    /* renamed from: d */
    final /* synthetic */ AbsPactAdjustAc4BleIotV2 f78046d;

    AbsPactAdjustAc4BleIotV2$calculateHeight$1$1(AbsPactAdjustAc4BleIotV2 absPactAdjustAc4BleIotV2) {
        this = absPactAdjustAc4BleIotV2;
    }

    @Override // com.ihoment.base2app.util.CaughtRunnable
    protected void runSafe() {
        int height = nestedScrollView.getHeight();
        View fucView = this.G2().f136507d;
        Intrinsics.checkNotNullExpressionValue(fucView, "fucView");
        ViewGroup.LayoutParams layoutParams = fucView.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        layoutParams.height = height;
        fucView.setLayoutParams(layoutParams);
    }
}