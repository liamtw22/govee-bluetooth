package com.govee.base_h71xx.base.view;

import com.govee.base2home.util.NumberUtil;
import com.govee.base_h71xx.base.view.ProtractorView;
import com.govee.base_h71xx.base.view.ShakeAngleView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ShakeAngleView$initListener$1$5 implements ProtractorView.OnProtractorViewChangeListener {

    /* renamed from: b */
    final /* synthetic */ ShakeAngleView f76769b;

    ShakeAngleView$initListener$1$5(ShakeAngleView shakeAngleView) {
        this = shakeAngleView;
    }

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
}