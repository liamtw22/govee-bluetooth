package com.govee.base_h71xx.sku_base.chart.viewmodel;

import com.ihoment.base2app.networkV2.NetWork;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class H71xxChartApiKt {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private static final Lazy f78969a = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return H71xxChartApiKt.b();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final H71xxChartApi b() {
        return (H71xxChartApi) NetWork.INSTANCE.getService(H71xxChartApi.class);
    }

    @NotNull
    public static final H71xxChartApi getH71xxChartApi() {
        return (H71xxChartApi) f78969a.getValue();
    }
}