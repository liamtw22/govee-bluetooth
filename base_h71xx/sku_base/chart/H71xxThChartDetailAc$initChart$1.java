package com.govee.base_h71xx.sku_base.chart;

import com.govee.base2newth.chart.IntervalType;
import com.govee.base_h71xx.sku_base.chart.ChartController4Mode;
import com.ihoment.base2app.util.CaughtRunnable;

/* loaded from: classes9.dex */
public final class H71xxThChartDetailAc$initChart$1 implements ChartController4Mode.ChartListener {
    H71xxThChartDetailAc$initChart$1() {
    }

    @Override // com.govee.base_h71xx.sku_base.chart.ChartController4Mode.ChartListener
    public void beScale() {
        this.f78814a.f78803k0 = null;
        this.f78814a.D3(-1);
    }

    @Override // com.govee.base_h71xx.sku_base.chart.ChartController4Mode.ChartListener
    public void timeChange(long j2, long j3, IntervalType intervalType) {
        H71xxThChartDetailAc h71xxThChartDetailAc = this.f78814a;
        h71xxThChartDetailAc.runOnUiThread(new CaughtRunnable() { // from class: com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc$initChart$1$timeChange$1

            /* renamed from: d */
            final /* synthetic */ long f78816d;
            final /* synthetic */ long f;

            /* renamed from: g */
            final /* synthetic */ IntervalType f78817g;

            H71xxThChartDetailAc$initChart$1$timeChange$1(long j22, long j32, IntervalType intervalType2) {
                j2 = j22;
                j3 = j32;
                intervalType = intervalType2;
            }

            @Override // com.ihoment.base2app.util.CaughtRunnable
            protected void runSafe() {
                h71xxThChartDetailAc.M3(j2, j3, intervalType);
            }
        });
    }
}