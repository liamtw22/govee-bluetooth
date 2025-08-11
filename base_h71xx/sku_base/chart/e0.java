package com.govee.base_h71xx.sku_base.chart;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final /* synthetic */ class e0 implements Function0 {

    /* renamed from: d */
    public final /* synthetic */ List f78875d;

    public /* synthetic */ e0(List list) {
        listQueryAllData = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return ThChartDetailAc$chartRunnable$1.e(thChartDetailAc2, listQueryAllData);
    }
}