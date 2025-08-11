package com.govee.base_h71xx.sku_base.chart;

import com.govee.base2home.ac.AbsBaseActivity;
import com.govee.base2home.util.TimeFormatM;
import com.govee.base2newth.db.DbController;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.CaughtRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nThChartDetailAc.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThChartDetailAc.kt\ncom/govee/base_h71xx/sku_base/chart/ThChartDetailAc$loadDataFromService$1\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,878:1\n18#2,4:879\n*S KotlinDebug\n*F\n+ 1 ThChartDetailAc.kt\ncom/govee/base_h71xx/sku_base/chart/ThChartDetailAc$loadDataFromService$1\n*L\n625#1:879,4\n*E\n"})
/* loaded from: classes9.dex */
public final class ThChartDetailAc$loadDataFromService$1 extends CaughtRunnable {
    ThChartDetailAc$loadDataFromService$1() {
    }

    @Override // com.ihoment.base2app.util.CaughtRunnable
    protected void runSafe() {
        ThChartDetailAc thChartDetailAc = this.f78844c;
        String str = thChartDetailAc.G;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str = null;
        }
        String str3 = this.f78844c.H;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("device");
            str3 = null;
        }
        thChartDetailAc.l1 = DbController.queryValidDataLength(str, str3);
        ThChartDetailAc thChartDetailAc2 = this.f78844c;
        String str4 = thChartDetailAc2.G;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str4 = null;
        }
        String str5 = this.f78844c.H;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("device");
        } else {
            str2 = str5;
        }
        thChartDetailAc2.m1 = DbController.queryLastValidTime(str4, str2);
        SafeLog.Companion companion = SafeLog.Companion;
        String str6 = ((AbsBaseActivity) this.f78844c).f26536c;
        Intrinsics.checkNotNullExpressionValue(str6, "access$getTAG$p$s1863107613(...)");
        ThChartDetailAc thChartDetailAc3 = this.f78844c;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str6, "lastValidDataLength = " + thChartDetailAc3.l1 + " ; lastDataTime = " + TimeFormatM.getInstance().E(thChartDetailAc3.m1) + " ");
        }
    }
}