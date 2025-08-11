package com.govee.base_h71xx.sku_base.chart;

import com.govee.base2newth.chart.IntervalType;
import com.govee.base_h71xx.sku_base.chart.ChartController4Mode;
import com.ihoment.base2app.util.CaughtRunnable;

/* loaded from: classes9.dex */
public final class ThChartDetailAc$initChart$1 implements ChartController4Mode.ChartListener {
    ThChartDetailAc$initChart$1() {
    }

    @Override // com.govee.base_h71xx.sku_base.chart.ChartController4Mode.ChartListener
    public void beScale() {
        this.f78840a.Z = null;
        this.f78840a.q3(-1);
    }

    @Override // com.govee.base_h71xx.sku_base.chart.ChartController4Mode.ChartListener
    public void timeChange(long j2, long j3, IntervalType intervalType) {
        ThChartDetailAc thChartDetailAc = this.f78840a;
        thChartDetailAc.runOnUiThread(new CaughtRunnable() { // from class: com.govee.base_h71xx.sku_base.chart.ThChartDetailAc$initChart$1$timeChange$1

            /* renamed from: d */
            final /* synthetic */ long f78842d;
            final /* synthetic */ long f;

            /* renamed from: g */
            final /* synthetic */ IntervalType f78843g;

            ThChartDetailAc$initChart$1$timeChange$1(long j22, long j32, IntervalType intervalType2) {
                j2 = j22;
                j3 = j32;
                intervalType = intervalType2;
            }

            @Override // com.ihoment.base2app.util.CaughtRunnable
            protected void runSafe() {
                thChartDetailAc.z3(j2, j3, intervalType);
            }
        });
    }
}