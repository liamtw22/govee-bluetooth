package com.govee.base_h71xx.airBind71xx.viewModel;

import com.govee.base_h71xx.airBind71xx.model.AirExpandInfo;
import com.govee.base_h71xx.base.vm.PluginOpViewModel;
import com.govee.base_h71xx.sku_base.ble.controller.BindTemperatureController;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nAirBindCtrShareVm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AirBindCtrShareVm.kt\ncom/govee/base_h71xx/airBind71xx/viewModel/AirBindCtrShareVm$mAirExpandInfo$1\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,762:1\n70#2,4:763\n*S KotlinDebug\n*F\n+ 1 AirBindCtrShareVm.kt\ncom/govee/base_h71xx/airBind71xx/viewModel/AirBindCtrShareVm$mAirExpandInfo$1\n*L\n95#1:763,4\n*E\n"})
/* loaded from: classes8.dex */
public final class AirBindCtrShareVm$mAirExpandInfo$1 extends AirExpandInfo {
    AirBindCtrShareVm$mAirExpandInfo$1() {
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
            PluginOpViewModel.excuSingle$default(this.f76098n, new BindTemperatureController(null, 1, null), false, null, null, 14, null);
        }
    }
}