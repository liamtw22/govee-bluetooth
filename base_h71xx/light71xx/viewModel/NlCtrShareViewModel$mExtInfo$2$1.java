package com.govee.base_h71xx.light71xx.viewModel;

import com.govee.base_h71xx.light71xx.model.AbsExpandInfo;
import com.govee.base_h71xx.light71xx.model.BrightnessOnOff;
import com.govee.base_h71xx.light71xx.model.LightModeInfo;
import com.govee.base_h71xx.light71xx.model.LightSubMode;
import com.govee.base_h71xx.light71xx.model.ModeDiy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class NlCtrShareViewModel$mExtInfo$2$1 extends AbsExpandInfo {
    NlCtrShareViewModel$mExtInfo$2$1() {
    }

    @Override // com.govee.base_h71xx.light71xx.model.NotifyChangePoint
    public void onBrightnessOnOffChange(BrightnessOnOff brightnessOnOff) {
        Intrinsics.checkNotNullParameter(brightnessOnOff, "brightnessOnOff");
        if (brightnessOnOff.e()) {
            NlCtrShareViewModel.access$getMRepo(this.f77700e).k(this.f77700e.s(), brightnessOnOff.d());
        }
        this.f77700e.Z().postValue(brightnessOnOff.c());
    }

    @Override // com.govee.base_h71xx.light71xx.model.NotifyChangePoint
    public void onDiyParamsChange(ModeDiy modeDiy) {
        if (modeDiy != null) {
            this.f77700e.a0().postValue(modeDiy);
        }
    }

    @Override // com.govee.base_h71xx.light71xx.model.NotifyChangePoint
    public void onSubModeInfoChange(LightModeInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.f77700e.c0().postValue(info);
        if (info.k() == LightSubMode.COLOR) {
            NlCtrShareViewModel.access$getMRepo(this.f77700e).l(this.f77700e.s(), info.i());
        } else if (info.k() == LightSubMode.SCENE) {
            NlCtrShareViewModel.access$getMRepo(this.f77700e).m(this.f77700e.s(), info.j());
        }
        NlCtrShareViewModel.access$getMRepo(this.f77700e).n(this.f77700e.s(), info.k().getByteValue());
    }
}