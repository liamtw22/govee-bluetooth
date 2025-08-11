package com.govee.base_h71xx.sku_base.chart;

import com.govee.base2newth.chart.IntervalType;
import com.ihoment.base2app.util.CaughtRunnable;

/* loaded from: classes9.dex */
public final class H71xxThChartDetailAc$initChart$2$timeChange$1 extends CaughtRunnable {

    /* renamed from: d */
    final /* synthetic */ long f78820d;
    final /* synthetic */ long f;

    /* renamed from: g */
    final /* synthetic */ IntervalType f78821g;

    H71xxThChartDetailAc$initChart$2$timeChange$1(long j22, long j32, IntervalType intervalType2) {
        j2 = j22;
        j3 = j32;
        intervalType = intervalType2;
    }

    @Override // com.ihoment.base2app.util.CaughtRunnable
    protected void runSafe() {
        h71xxThChartDetailAc.M3(j2, j3, intervalType);
    }
}