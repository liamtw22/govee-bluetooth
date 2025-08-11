package com.govee.base_h71xx.light71xx.viewModel;

import com.govee.base_h71xx.light71xx.model.LightModeInfo;
import com.govee.ctlchannel.resp.ApiResponse;
import kotlin.jvm.functions.Function2;

/* loaded from: classes9.dex */
public final /* synthetic */ class o implements Function2 {

    /* renamed from: d */
    public final /* synthetic */ LightModeInfo f77719d;

    public /* synthetic */ o(LightModeInfo lightModeInfo) {
        lightModeInfo = lightModeInfo;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return NlCtrShareVmNew.f0(this.f77718c, lightModeInfo, ((Boolean) obj).booleanValue(), (ApiResponse) obj2);
    }
}