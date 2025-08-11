package com.govee.base_h71xx.sku_base.air_chart;

import com.ihoment.base2app.util.CaughtRunnable;

/* loaded from: classes9.dex */
public final class AirChartsActivity$initChart$1$timeChange$1 extends CaughtRunnable {

    /* renamed from: d */
    final /* synthetic */ long f78432d;
    final /* synthetic */ long f;

    AirChartsActivity$initChart$1$timeChange$1(long j22, long j32) {
        j2 = j22;
        j3 = j32;
    }

    @Override // com.ihoment.base2app.util.CaughtRunnable
    protected void runSafe() {
        airChartsActivity.i4(j2, j3);
    }
}