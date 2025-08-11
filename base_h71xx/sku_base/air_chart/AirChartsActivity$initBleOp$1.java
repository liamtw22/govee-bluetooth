package com.govee.base_h71xx.sku_base.air_chart;

import com.govee.base2newth.data.IBleOp4DetailResult;
import com.govee.base2newth.data.THMemoryUtil;
import com.govee.base_h71xx.sku_base.chart.H71xxChartCons;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nAirChartsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AirChartsActivity.kt\ncom/govee/base_h71xx/sku_base/air_chart/AirChartsActivity$initBleOp$1\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,1196:1\n32#2,4:1197\n32#2,4:1201\n32#2,4:1205\n32#2,4:1209\n18#2,4:1213\n18#2,4:1217\n*S KotlinDebug\n*F\n+ 1 AirChartsActivity.kt\ncom/govee/base_h71xx/sku_base/air_chart/AirChartsActivity$initBleOp$1\n*L\n535#1:1197,4\n542#1:1201,4\n548#1:1205,4\n553#1:1209,4\n558#1:1213,4\n566#1:1217,4\n*E\n"})
/* loaded from: classes9.dex */
public final class AirChartsActivity$initBleOp$1 implements IBleOp4DetailResult {
    AirChartsActivity$initBleOp$1() {
    }

    @Override // com.govee.base2newth.data.IBleOp4DetailResult
    public void bleDisconnect() {
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(H71xxChartCons.f78778b, "-------------bleDisconnect");
        }
        THMemoryUtil.getInstance().i(false);
        this.f78428a.c3();
    }

    @Override // com.govee.base2newth.data.IBleOp4DetailResult
    public void bleUnable() {
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(H71xxChartCons.f78778b, "-------------bleUnable");
        }
        THMemoryUtil.getInstance().i(false);
        this.f78428a.e4();
        this.f78428a.c3();
    }

    @Override // com.govee.base2newth.data.IBleOp4DetailResult
    public void dataLoading() {
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(H71xxChartCons.f78778b, "-------------dataLoading");
        }
        this.f78428a.A1.sendEmptyMessage(101);
    }

    @Override // com.govee.base2newth.data.IBleOp4DetailResult
    public void inBleComming() {
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(H71xxChartCons.f78778b, "-------------inBleComming");
        }
        this.f78428a.e4();
    }

    @Override // com.govee.base2newth.data.IBleOp4DetailResult
    public void infoOver() {
        SafeLog.Companion companion = SafeLog.Companion;
        AirChartsActivity airChartsActivity = this.f78428a;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, "infoOver() fullFreshShow = " + airChartsActivity.f78421r1);
        }
        if (this.f78428a.f78421r1) {
            this.f78428a.A1.sendEmptyMessage(102);
        }
    }

    @Override // com.govee.base2newth.data.IBleOp4DetailResult
    public void showChart() {
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(H71xxChartCons.f78778b, " bleOp showChart");
        }
        this.f78428a.Y2(false, false);
    }
}