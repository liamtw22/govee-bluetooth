package com.govee.base_h71xx.airBind71xx.viewModel;

import com.govee.base_h71xx.airBind71xx.config.IAirBindConfig;
import com.govee.base_h71xx.airBind71xx.viewModel.AirBindHelper;
import com.govee.base_h71xx.sku_base.adjust.BaseCommandOp;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.utils.UtlisKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nAirBindShareVmV1.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AirBindShareVmV1.kt\ncom/govee/base_h71xx/airBind71xx/viewModel/AirBindShareVmV1$registerSubRepo$2\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,497:1\n32#2,4:498\n*S KotlinDebug\n*F\n+ 1 AirBindShareVmV1.kt\ncom/govee/base_h71xx/airBind71xx/viewModel/AirBindShareVmV1$registerSubRepo$2\n*L\n246#1:498,4\n*E\n"})
/* loaded from: classes8.dex */
public final class AirBindShareVmV1$registerSubRepo$2 implements AirBindHelper.AirBindCheckCallback {
    AirBindShareVmV1$registerSubRepo$2() {
    }

    @Override // com.govee.base_h71xx.airBind71xx.viewModel.AirBindHelper.AirBindCheckCallback
    public void onCurBindDevice(ResponseSupportDevice.Device device) {
        if (device != null) {
            AirBindShareVmV1 airBindShareVmV1 = this.f76112a;
            SafeLog.Companion companion = SafeLog.Companion;
            String strG = airBindShareVmV1.g();
            Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(strG, "air mac校验成功 checkBindThDevice：" + device.getBleAddress());
            }
            airBindShareVmV1.S().a0(device);
            airBindShareVmV1.Q().l();
            if (!airBindShareVmV1.u().hasIotConnected() || airBindShareVmV1.u().hasBleConnected()) {
                return;
            }
            IAirBindConfig iAirBindConfig = airBindShareVmV1.P;
            if (iAirBindConfig == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkuConfig");
                iAirBindConfig = null;
            }
            if (iAirBindConfig.supportSensorQueryTimer()) {
                airBindShareVmV1.e0();
            }
        }
    }

    @Override // com.govee.base_h71xx.airBind71xx.viewModel.AirBindHelper.AirBindCheckCallback
    public void onNeedUnbindTh(String bleAddress) {
        Intrinsics.checkNotNullParameter(bleAddress, "bleAddress");
        UtlisKt.logi(BaseCommandOp.f78049q, "需要通知设备解绑 bleAddress = " + bleAddress);
        AirBindShareVmV1 airBindShareVmV1 = this.f76112a;
        airBindShareVmV1.c0(airBindShareVmV1.H);
    }

    @Override // com.govee.base_h71xx.airBind71xx.viewModel.AirBindHelper.AirBindCheckCallback
    public void showUnbindDialog() {
        this.f76112a.S().E().postValue(Boolean.TRUE);
    }
}