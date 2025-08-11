package com.govee.base_h71xx.sku_base.chart;

import com.govee.base2newth.chart.DataGroup;
import com.govee.base_h71xx.sku_base.chart.ChartControllerOnlyHum4Mode;

/* loaded from: classes9.dex */
public final class H71xxThChartDetailAc$initChart$4 implements ChartControllerOnlyHum4Mode.UpdateDataListener {

    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f78825a;

        static {
            int[] iArr = new int[DataGroup.values().length];
            try {
                iArr[DataGroup.hour.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DataGroup.week.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f78825a = iArr;
        }
    }

    H71xxThChartDetailAc$initChart$4() {
    }

    @Override // com.govee.base_h71xx.sku_base.chart.ChartControllerOnlyHum4Mode.UpdateDataListener
    public void update() {
        DataGroup dataGroup = this.f78824a.f78803k0;
        int i2 = dataGroup == null ? -1 : WhenMappings.f78825a[dataGroup.ordinal()];
        if (i2 == 1) {
            this.f78824a.A3();
        } else if (i2 != 2) {
            this.f78824a.y3();
        } else {
            this.f78824a.w3();
        }
    }
}