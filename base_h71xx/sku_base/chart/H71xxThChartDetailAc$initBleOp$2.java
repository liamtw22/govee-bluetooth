package com.govee.base_h71xx.sku_base.chart;

import com.govee.base2home.ac.AbsBaseActivity;
import com.govee.base2newth.data.THMemoryUtil;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nH71xxThChartDetailAc.kt\nKotlin\n*S Kotlin\n*F\n+ 1 H71xxThChartDetailAc.kt\ncom/govee/base_h71xx/sku_base/chart/H71xxThChartDetailAc$initBleOp$2\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,1326:1\n18#2,4:1327\n18#2,4:1331\n*S KotlinDebug\n*F\n+ 1 H71xxThChartDetailAc.kt\ncom/govee/base_h71xx/sku_base/chart/H71xxThChartDetailAc$initBleOp$2\n*L\n342#1:1327,4\n351#1:1331,4\n*E\n"})
/* loaded from: classes9.dex */
public final class H71xxThChartDetailAc$initBleOp$2 implements IBleOpOver {
    H71xxThChartDetailAc$initBleOp$2() {
    }

    @Override // com.govee.base_h71xx.sku_base.chart.IBleOpOver
    public void bleOpOver() {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((AbsBaseActivity) this.f78813a).f26536c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-266835909(...)");
        H71xxThChartDetailAc h71xxThChartDetailAc = this.f78813a;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, "----蓝牙加载结束 fullFreshShow:" + h71xxThChartDetailAc.u1);
        }
        THMemoryUtil.getInstance().i(false);
        if (this.f78813a.u1) {
            this.f78813a.f78808v1.sendEmptyMessage(102);
        }
    }

    @Override // com.govee.base_h71xx.sku_base.chart.IBleOpOver
    public void ignoreBleReadData() {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((AbsBaseActivity) this.f78813a).f26536c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-266835909(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, "ignoreBleReadData");
        }
        THMemoryUtil.getInstance().i(false);
        this.f78813a.O2();
        this.f78813a.f78808v1.sendEmptyMessage(101);
    }
}