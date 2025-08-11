package com.govee.base_h71xx.light71xx.viewModel;

import com.govee.base_h71xx.light71xx.model.AbsExpandInfo;
import com.govee.base_h71xx.light71xx.model.BrightnessOnOff;
import com.govee.base_h71xx.light71xx.model.LightModeInfo;
import com.govee.base_h71xx.light71xx.model.LightSubMode;
import com.govee.base_h71xx.light71xx.model.ModeDiy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class NlCtrShareVmNew$mExtInfo$2$1 extends AbsExpandInfo {
    NlCtrShareVmNew$mExtInfo$2$1() {
    }

    @Override // com.govee.base_h71xx.light71xx.model.NotifyChangePoint
    public void onBrightnessOnOffChange(BrightnessOnOff brightnessOnOff) {
        Intrinsics.checkNotNullParameter(brightnessOnOff, "brightnessOnOff");
        if (brightnessOnOff.e()) {
            this.f77705e.p0().k(this.f77705e.w().sku, brightnessOnOff.d());
        }
        this.f77705e.j0().postValue(brightnessOnOff.c());
    }

    @Override // com.govee.base_h71xx.light71xx.model.NotifyChangePoint
    public void onDiyParamsChange(ModeDiy modeDiy) {
        if (modeDiy != null) {
            this.f77705e.k0().postValue(modeDiy);
        }
    }

    @Override // com.govee.base_h71xx.light71xx.model.NotifyChangePoint
    public void onSubModeInfoChange(LightModeInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.f77705e.m0().postValue(info);
        if (info.k() == LightSubMode.COLOR) {
            this.f77705e.p0().l(this.f77705e.w().sku, info.i());
        } else if (info.k() == LightSubMode.SCENE) {
            this.f77705e.p0().m(this.f77705e.w().sku, info.j());
        }
        this.f77705e.p0().n(this.f77705e.w().sku, info.k().getByteValue());
    }
}