package com.govee.base_h71xx.light71xx.delegate.dialog;

import androidx.lifecycle.MutableLiveData;
import com.govee.base_h71xx.light71xx.delegate.DelegateColorMode;
import com.govee.base_h71xx.light71xx.delegate.bean.LightColor;
import com.govee.base_h71xx.light71xx.delegate.bean.LightState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class LightStateTabDialog$initDelegate$1 implements DelegateColorMode.IColorModeBehavior {

    /* renamed from: a */
    private final MutableLiveData<LightColor> f77488a;

    LightStateTabDialog$initDelegate$1() {
        LightState lightState = this.f77489b.W;
        if (lightState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curLightState");
            lightState = null;
        }
        this.f77488a = new MutableLiveData<>(lightState.getLightColor());
    }

    @Override // com.govee.base_h71xx.light71xx.delegate.DelegateColorMode.IColorModeBehavior
    public void changeLightColor(LightColor lightColor) {
        LightState lightState;
        Intrinsics.checkNotNullParameter(lightColor, "lightColor");
        LightStateTabDialog lightStateTabDialog = this.f77489b;
        LightState lightState2 = lightStateTabDialog.W;
        DelegateColorMode delegateColorMode = null;
        if (lightState2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curLightState");
            lightState = null;
        } else {
            lightState = lightState2;
        }
        LightState lightStateCopy$default = LightState.copy$default(lightState, 0, null, null, null, null, 31, null);
        lightStateCopy$default.setLightColor(lightColor);
        lightStateTabDialog.J(lightStateCopy$default);
        DelegateColorMode delegateColorMode2 = this.f77489b.P;
        if (delegateColorMode2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegateColor");
        } else {
            delegateColorMode = delegateColorMode2;
        }
        delegateColorMode.G(lightColor.getColor());
    }

    @Override // com.govee.base_h71xx.light71xx.delegate.DelegateColorMode.IColorModeBehavior
    public MutableLiveData<LightColor> getLightColorLiveData() {
        return this.f77488a;
    }
}