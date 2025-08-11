package com.govee.base_h71xx.sku_base.air_chart;

import com.govee.base2newth.data.THMemoryUtil;
import com.govee.base_h71xx.sku_base.chart.H71xxChartCons;
import com.govee.base_h71xx.sku_base.chart.IBleOpOver;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nAirChartsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AirChartsActivity.kt\ncom/govee/base_h71xx/sku_base/air_chart/AirChartsActivity$initBleOp$2\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,1196:1\n18#2,4:1197\n18#2,4:1201\n*S KotlinDebug\n*F\n+ 1 AirChartsActivity.kt\ncom/govee/base_h71xx/sku_base/air_chart/AirChartsActivity$initBleOp$2\n*L\n571#1:1197,4\n580#1:1201,4\n*E\n"})
/* loaded from: classes9.dex */
public final class AirChartsActivity$initBleOp$2 implements IBleOpOver {
    AirChartsActivity$initBleOp$2() {
    }

    @Override // com.govee.base_h71xx.sku_base.chart.IBleOpOver
    public void bleOpOver() {
        SafeLog.Companion companion = SafeLog.Companion;
        AirChartsActivity airChartsActivity = this.f78429a;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, "----蓝牙加载结束 fullFreshShow:" + airChartsActivity.f78421r1);
        }
        THMemoryUtil.getInstance().i(false);
        if (this.f78429a.f78421r1) {
            this.f78429a.A1.sendEmptyMessage(102);
        }
    }

    @Override // com.govee.base_h71xx.sku_base.chart.IBleOpOver
    public void ignoreBleReadData() {
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, "ignoreBleReadData");
        }
        THMemoryUtil.getInstance().i(false);
        this.f78429a.c3();
        this.f78429a.A1.sendEmptyMessage(101);
        this.f78429a.p3().W();
    }
}