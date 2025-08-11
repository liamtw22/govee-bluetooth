package com.govee.base_h71xx.network;

import com.govee.base_h71xx.network.ChartApiServiceKt;
import com.ihoment.base2app.networkV2.NetWork;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class ChartApiServiceKt {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private static final Lazy f77729a = LazyKt.lazy(new Function0() { // from class: e0.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ChartApiServiceKt.b();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChartApiService b() {
        return (ChartApiService) NetWork.INSTANCE.getService(ChartApiService.class);
    }

    @NotNull
    public static final ChartApiService getChartApiService() {
        return (ChartApiService) f77729a.getValue();
    }
}