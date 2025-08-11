package com.govee.base_h71xx.sku_base.air_chart;

import com.govee.base2newth.chart.IntervalType;
import com.govee.base_h71xx.sku_base.air_chart.ChartController4PmMode;
import com.ihoment.base2app.util.CaughtRunnable;

/* loaded from: classes9.dex */
public final class AirChartsActivity$initChart$1 implements ChartController4PmMode.ChartListener {
    AirChartsActivity$initChart$1() {
    }

    @Override // com.govee.base_h71xx.sku_base.air_chart.ChartController4PmMode.ChartListener
    public void beScale() {
        this.f78430a.Y = null;
        this.f78430a.c4(-1);
    }

    @Override // com.govee.base_h71xx.sku_base.air_chart.ChartController4PmMode.ChartListener
    public void timeChange(long j2, long j3, IntervalType intervalType) {
        AirChartsActivity airChartsActivity = this.f78430a;
        airChartsActivity.runOnUiThread(new CaughtRunnable() { // from class: com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity$initChart$1$timeChange$1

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
        });
    }
}