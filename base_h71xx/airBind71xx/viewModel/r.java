package com.govee.base_h71xx.airBind71xx.viewModel;

import com.govee.ctlchannel.resp.ApiResponse;
import kotlin.jvm.functions.Function2;

/* loaded from: classes8.dex */
public final /* synthetic */ class r implements Function2 {

    /* renamed from: c */
    public final /* synthetic */ boolean f76133c;

    /* renamed from: d */
    public final /* synthetic */ AirBindShareVmV1 f76134d;

    public /* synthetic */ r(boolean z2, AirBindShareVmV1 airBindShareVmV1) {
        z2 = z2;
        this = airBindShareVmV1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return AirBindShareVmV1.d0(z2, this, ((Boolean) obj).booleanValue(), (ApiResponse) obj2);
    }
}