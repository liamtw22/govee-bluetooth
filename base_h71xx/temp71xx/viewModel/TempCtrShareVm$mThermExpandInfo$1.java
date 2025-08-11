package com.govee.base_h71xx.temp71xx.viewModel;

import com.govee.base2light.pact.BleIotInfo;
import com.govee.base_h71xx.base.vm.PluginOpViewModel;
import com.govee.base_h71xx.sku_base.ble.controller.BindTemperatureController;
import com.govee.base_h71xx.temp71xx.model.ThermExpandInfo;
import com.govee.base_h71xx.temp71xx.repository.TempKVImpl;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nTempCtrShareVm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TempCtrShareVm.kt\ncom/govee/base_h71xx/temp71xx/viewModel/TempCtrShareVm$mThermExpandInfo$1\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,953:1\n70#2,4:954\n70#2,4:958\n*S KotlinDebug\n*F\n+ 1 TempCtrShareVm.kt\ncom/govee/base_h71xx/temp71xx/viewModel/TempCtrShareVm$mThermExpandInfo$1\n*L\n104#1:954,4\n107#1:958,4\n*E\n"})
/* loaded from: classes9.dex */
public final class TempCtrShareVm$mThermExpandInfo$1 extends ThermExpandInfo {
    TempCtrShareVm$mThermExpandInfo$1() {
    }

    @Override // com.govee.base_h71xx.temp71xx.model.ThermExpandInfo, com.govee.base_h71xx.temp71xx.model.IThermExpand
    public void onSensorChange(boolean z2) {
        super.onSensorChange(z2);
        if (z2 && E()) {
            SafeLog.Companion companion = SafeLog.Companion;
            String strC = C();
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.e(strC, "如果是绑定切换到未绑定，可能是另一个手机解绑的");
            }
            PluginOpViewModel.excuSingle$default(this.f79241k, new BindTemperatureController(null, 1, null), false, null, null, 14, null);
            return;
        }
        if (!this.f79241k.c0().supportDynamicCheckBindByHeart() || z2 || E()) {
            return;
        }
        SafeLog.Companion companion2 = SafeLog.Companion;
        String strC2 = C();
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.e(strC2, "已经切换为绑定温度计了，但是任显示未绑定设备");
        }
        PluginOpViewModel.excuSingle$default(this.f79241k, new BindTemperatureController(null, 1, null), false, null, null, 14, null);
    }

    @Override // com.govee.base_h71xx.temp71xx.model.ThermExpandInfo, com.govee.base_h71xx.temp71xx.model.IThermExpand
    public void onSensorUnitChange(boolean z2) {
        String str;
        String str2;
        super.onSensorUnitChange(z2);
        if (this.f79241k.c0().needUnificationSensorUnit()) {
            TempKVImpl tempKVImplA = TempKVImpl.Companion.a();
            BleIotInfo bleIotInfoP = this.f79241k.p();
            String str3 = "";
            if (bleIotInfoP == null || (str = bleIotInfoP.sku) == null) {
                str = "";
            }
            BleIotInfo bleIotInfoP2 = this.f79241k.p();
            if (bleIotInfoP2 != null && (str2 = bleIotInfoP2.device) != null) {
                str3 = str2;
            }
            tempKVImplA.saveIsFaq(str, str3, z2);
            y().postValue(Boolean.valueOf(z2));
        }
    }
}