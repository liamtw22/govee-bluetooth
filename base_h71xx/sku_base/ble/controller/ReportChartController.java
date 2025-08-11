package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsOnlyWriteSingleController;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nReportChartController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReportChartController.kt\ncom/govee/base_h71xx/sku_base/ble/controller/ReportChartController\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,54:1\n18#2,4:55\n18#2,4:59\n*S KotlinDebug\n*F\n+ 1 ReportChartController.kt\ncom/govee/base_h71xx/sku_base/ble/controller/ReportChartController\n*L\n21#1:55,4\n26#1:59,4\n*E\n"})
/* loaded from: classes9.dex */
public final class ReportChartController extends AbsOnlyWriteSingleController {
    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f45814a;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "发送图表上报指令失败!");
        }
        ReportChartEvent.f78583h.a(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return (byte) 48;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        return new byte[]{1};
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f45814a;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "发送图表上报指令成功:" + z2);
        }
        if (z2) {
            ReportChartEvent.f78583h.b(isWrite(), getCommandType(), getProType());
            return true;
        }
        ReportChartEvent.f78583h.a(isWrite(), getCommandType(), getProType());
        return true;
    }
}