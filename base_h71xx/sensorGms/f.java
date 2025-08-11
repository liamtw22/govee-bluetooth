package com.govee.base_h71xx.sensorGms;

import com.govee.base_h71xx.temp71xx.model.BindStatus;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final /* synthetic */ class f implements Function1 {
    public /* synthetic */ f() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return SensorHelper.e(sensorViewUpdate, (BindStatus) obj);
    }
}