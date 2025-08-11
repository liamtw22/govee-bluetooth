package com.govee.base_h71xx.sku_base.chart.viewmodel;

import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.CaughtRunnable;
import java.io.IOException;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nServiceDataOpH7151.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServiceDataOpH7151.kt\ncom/govee/base_h71xx/sku_base/chart/viewmodel/ServiceDataOpH7151$uploadData$1$3\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,550:1\n32#2,4:551\n*S KotlinDebug\n*F\n+ 1 ServiceDataOpH7151.kt\ncom/govee/base_h71xx/sku_base/chart/viewmodel/ServiceDataOpH7151$uploadData$1$3\n*L\n400#1:551,4\n*E\n"})
/* loaded from: classes9.dex */
public final class ServiceDataOpH7151$uploadData$1$3 extends CaughtRunnable {
    ServiceDataOpH7151$uploadData$1$3() {
    }

    @Override // com.ihoment.base2app.util.CaughtRunnable
    protected void runSafe() throws IOException {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.f79000c.f78979d;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str, "-----uploadDataInThread  ");
        }
        ServiceDataOpH7151 serviceDataOpH7151 = this.f79000c;
        serviceDataOpH7151.y(serviceDataOpH7151.m(), this.f79000c.k());
    }
}