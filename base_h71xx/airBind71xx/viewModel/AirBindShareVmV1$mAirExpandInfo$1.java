package com.govee.base_h71xx.airBind71xx.viewModel;

import com.govee.base_h71xx.airBind71xx.model.AirExpandInfo;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nAirBindShareVmV1.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AirBindShareVmV1.kt\ncom/govee/base_h71xx/airBind71xx/viewModel/AirBindShareVmV1$mAirExpandInfo$1\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,497:1\n70#2,4:498\n*S KotlinDebug\n*F\n+ 1 AirBindShareVmV1.kt\ncom/govee/base_h71xx/airBind71xx/viewModel/AirBindShareVmV1$mAirExpandInfo$1\n*L\n93#1:498,4\n*E\n"})
/* loaded from: classes8.dex */
public final class AirBindShareVmV1$mAirExpandInfo$1 extends AirExpandInfo {
    AirBindShareVmV1$mAirExpandInfo$1() {
    }

    @Override // com.govee.base_h71xx.airBind71xx.model.AirExpandInfo, com.govee.base_h71xx.airBind71xx.model.IAirExpend
    public void onSensorChange(boolean z2) {
        super.onSensorChange(z2);
        if (z2 && I()) {
            SafeLog.Companion companion = SafeLog.Companion;
            String strH = H();
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.e(strH, "如果是绑定切换到未绑定，可能是另一个手机解绑的");
            }
            this.f76111n.V();
        }
    }
}