package com.govee.base_h71xx.sku_base.air_chart;

import java.util.List;

/* loaded from: classes9.dex */
public final /* synthetic */ class x implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f78534d;

    public /* synthetic */ x(List list) {
        list = list;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        AirChartsActivity$chartRunnable$1.e(airChartsActivity, list);
    }
}