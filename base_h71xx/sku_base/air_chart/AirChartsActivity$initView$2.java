package com.govee.base_h71xx.sku_base.air_chart;

import android.util.Log;
import com.govee.base_h71xx.sku_base.chart.H71xxChartCons;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AirChartsActivity$initView$2 implements OnRefreshListener {
    AirChartsActivity$initView$2() {
    }

    @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
    public void q(RefreshLayout refreshLayout) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        Log.e(H71xxChartCons.f78778b, "--------->onRefresh hasLoadComplete=" + this.f78433c.f78425w1);
        if (this.f78433c.f78425w1) {
            this.f78433c.X2();
        }
    }
}