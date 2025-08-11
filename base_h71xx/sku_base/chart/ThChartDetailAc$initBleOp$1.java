package com.govee.base_h71xx.sku_base.chart;

import com.govee.base2home.ac.AbsBaseActivity;
import com.govee.base2newth.data.IBleOp4DetailResult;
import com.govee.base2newth.data.THMemoryUtil;
import com.govee.ble.BleController;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nThChartDetailAc.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThChartDetailAc.kt\ncom/govee/base_h71xx/sku_base/chart/ThChartDetailAc$initBleOp$1\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,878:1\n32#2,4:879\n32#2,4:883\n32#2,4:887\n32#2,4:891\n18#2,4:895\n18#2,4:899\n*S KotlinDebug\n*F\n+ 1 ThChartDetailAc.kt\ncom/govee/base_h71xx/sku_base/chart/ThChartDetailAc$initBleOp$1\n*L\n230#1:879,4\n237#1:883,4\n243#1:887,4\n248#1:891,4\n253#1:895,4\n261#1:899,4\n*E\n"})
/* loaded from: classes9.dex */
public final class ThChartDetailAc$initBleOp$1 implements IBleOp4DetailResult {
    ThChartDetailAc$initBleOp$1() {
    }

    @Override // com.govee.base2newth.data.IBleOp4DetailResult
    public void bleDisconnect() {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((AbsBaseActivity) this.f78838a).f26536c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s1863107613(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str, "-------------bleDisconnect");
        }
        THMemoryUtil.getInstance().i(false);
        this.f78838a.N2();
    }

    @Override // com.govee.base2newth.data.IBleOp4DetailResult
    public void bleUnable() {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((AbsBaseActivity) this.f78838a).f26536c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s1863107613(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str, "-------------bleUnable");
        }
        THMemoryUtil.getInstance().i(false);
        this.f78838a.r3(false);
        this.f78838a.N2();
    }

    @Override // com.govee.base2newth.data.IBleOp4DetailResult
    public void dataLoading() {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((AbsBaseActivity) this.f78838a).f26536c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s1863107613(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str, "-------------dataLoading");
        }
        this.f78838a.f78833s1.sendEmptyMessage(101);
    }

    @Override // com.govee.base2newth.data.IBleOp4DetailResult
    public void inBleComming() {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((AbsBaseActivity) this.f78838a).f26536c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s1863107613(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str, "-------------inBleComming");
        }
        this.f78838a.r3(BleController.getInstance().v());
    }

    @Override // com.govee.base2newth.data.IBleOp4DetailResult
    public void infoOver() {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((AbsBaseActivity) this.f78838a).f26536c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s1863107613(...)");
        ThChartDetailAc thChartDetailAc = this.f78838a;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, "infoOver() fullFreshShow = " + thChartDetailAc.f78831q1);
        }
        if (this.f78838a.f78831q1) {
            this.f78838a.f78833s1.sendEmptyMessage(102);
        }
    }

    @Override // com.govee.base2newth.data.IBleOp4DetailResult
    public void showChart() {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((AbsBaseActivity) this.f78838a).f26536c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s1863107613(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, " bleOp showChart");
        }
        this.f78838a.L2(false, false);
    }
}