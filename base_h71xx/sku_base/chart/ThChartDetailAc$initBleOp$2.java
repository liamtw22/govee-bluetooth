package com.govee.base_h71xx.sku_base.chart;

import com.govee.base2home.ac.AbsBaseActivity;
import com.govee.base2newth.data.THMemoryUtil;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nThChartDetailAc.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThChartDetailAc.kt\ncom/govee/base_h71xx/sku_base/chart/ThChartDetailAc$initBleOp$2\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,878:1\n18#2,4:879\n18#2,4:883\n*S KotlinDebug\n*F\n+ 1 ThChartDetailAc.kt\ncom/govee/base_h71xx/sku_base/chart/ThChartDetailAc$initBleOp$2\n*L\n266#1:879,4\n275#1:883,4\n*E\n"})
/* loaded from: classes9.dex */
public final class ThChartDetailAc$initBleOp$2 implements IBleOpOver {
    ThChartDetailAc$initBleOp$2() {
    }

    @Override // com.govee.base_h71xx.sku_base.chart.IBleOpOver
    public void bleOpOver() {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((AbsBaseActivity) this.f78839a).f26536c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s1863107613(...)");
        ThChartDetailAc thChartDetailAc = this.f78839a;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, "----蓝牙加载结束 fullFreshShow:" + thChartDetailAc.f78831q1);
        }
        THMemoryUtil.getInstance().i(false);
        if (this.f78839a.f78831q1) {
            this.f78839a.f78833s1.sendEmptyMessage(102);
        }
    }

    @Override // com.govee.base_h71xx.sku_base.chart.IBleOpOver
    public void ignoreBleReadData() {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((AbsBaseActivity) this.f78839a).f26536c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s1863107613(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, "ignoreBleReadData");
        }
        THMemoryUtil.getInstance().i(false);
        this.f78839a.N2();
        this.f78839a.f78833s1.sendEmptyMessage(101);
    }
}