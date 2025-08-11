package com.govee.base_h71xx.sku_base.chart.viewmodel;

import com.govee.base2newth.net.ModeData;
import com.govee.base2newth.net.RequestSubmitDataTask;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final /* synthetic */ class g implements Function1 {

    /* renamed from: d */
    public final /* synthetic */ RequestSubmitDataTask.TimeRange f79051d;

    public /* synthetic */ g(RequestSubmitDataTask.TimeRange timeRange) {
        timeRange = timeRange;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(ServiceDataOpH7151.q(this.f79050c, timeRange, (ModeData) obj));
    }
}