package com.govee.base_h71xx.sku_base.chart;

import com.govee.base2home.ac.AbsBaseActivity;
import com.govee.base2newth.data.IBleOp4DetailResult;
import com.govee.base2newth.data.THMemoryUtil;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nH71xxThChartDetailAc.kt\nKotlin\n*S Kotlin\n*F\n+ 1 H71xxThChartDetailAc.kt\ncom/govee/base_h71xx/sku_base/chart/H71xxThChartDetailAc$initBleOp$1\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,1326:1\n32#2,4:1327\n32#2,4:1331\n32#2,4:1335\n32#2,4:1339\n18#2,4:1343\n18#2,4:1347\n*S KotlinDebug\n*F\n+ 1 H71xxThChartDetailAc.kt\ncom/govee/base_h71xx/sku_base/chart/H71xxThChartDetailAc$initBleOp$1\n*L\n306#1:1327,4\n313#1:1331,4\n319#1:1335,4\n324#1:1339,4\n329#1:1343,4\n337#1:1347,4\n*E\n"})
/* loaded from: classes9.dex */
public final class H71xxThChartDetailAc$initBleOp$1 implements IBleOp4DetailResult {
    H71xxThChartDetailAc$initBleOp$1() {
    }

    @Override // com.govee.base2newth.data.IBleOp4DetailResult
    public void bleDisconnect() {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((AbsBaseActivity) this.f78812a).f26536c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-266835909(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str, "-------------bleDisconnect");
        }
        THMemoryUtil.getInstance().i(false);
        this.f78812a.O2();
    }

    @Override // com.govee.base2newth.data.IBleOp4DetailResult
    public void bleUnable() {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((AbsBaseActivity) this.f78812a).f26536c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-266835909(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str, "-------------bleUnable");
        }
        THMemoryUtil.getInstance().i(false);
        this.f78812a.E3();
        this.f78812a.O2();
    }

    @Override // com.govee.base2newth.data.IBleOp4DetailResult
    public void dataLoading() {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((AbsBaseActivity) this.f78812a).f26536c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-266835909(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str, "-------------dataLoading");
        }
        this.f78812a.f78808v1.sendEmptyMessage(101);
    }

    @Override // com.govee.base2newth.data.IBleOp4DetailResult
    public void inBleComming() {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((AbsBaseActivity) this.f78812a).f26536c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-266835909(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str, "-------------inBleComming");
        }
        this.f78812a.E3();
    }

    @Override // com.govee.base2newth.data.IBleOp4DetailResult
    public void infoOver() {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((AbsBaseActivity) this.f78812a).f26536c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-266835909(...)");
        H71xxThChartDetailAc h71xxThChartDetailAc = this.f78812a;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, "infoOver() fullFreshShow = " + h71xxThChartDetailAc.u1);
        }
        if (this.f78812a.u1) {
            this.f78812a.f78808v1.sendEmptyMessage(102);
        }
    }

    @Override // com.govee.base2newth.data.IBleOp4DetailResult
    public void showChart() {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((AbsBaseActivity) this.f78812a).f26536c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-266835909(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, " bleOp showChart");
        }
        this.f78812a.M2(false, false);
    }
}