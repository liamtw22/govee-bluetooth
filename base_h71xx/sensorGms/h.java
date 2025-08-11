package com.govee.base_h71xx.sensorGms;

import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final /* synthetic */ class h implements Function1 {
    public /* synthetic */ h() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return SensorHelper.g(sensorViewUpdate, (ResponseSupportDevice.Device) obj);
    }
}