package com.govee.base_h71xx.light71xx.viewModel;

import com.govee.base_h71xx.light71xx.model.BrightnessOnOff;
import com.govee.ctlchannel.resp.ApiResponse;
import kotlin.jvm.functions.Function2;

/* loaded from: classes9.dex */
public final /* synthetic */ class n implements Function2 {

    /* renamed from: d */
    public final /* synthetic */ BrightnessOnOff f77717d;

    public /* synthetic */ n(BrightnessOnOff brightnessOnOff) {
        brightnessOnOffC = brightnessOnOff;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return NlCtrShareVmNew.Y(this.f77716c, brightnessOnOffC, ((Boolean) obj).booleanValue(), (ApiResponse) obj2);
    }
}