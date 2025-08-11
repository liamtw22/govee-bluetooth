package com.govee.base_h71xx.airBind71xx.viewModel;

import com.govee.base_h71xx.airBind71xx.model.AirSensorInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class AirBindShareVmV1$initObserver$5 implements Function1<AirSensorInfo, Unit> {
    AirBindShareVmV1$initObserver$5() {
    }

    public void a(AirSensorInfo airSensorInfo) {
        if (airSensorInfo != null) {
            this.f76109c.W(airSensorInfo);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AirSensorInfo airSensorInfo) {
        a(airSensorInfo);
        return Unit.f141676a;
    }
}