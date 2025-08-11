package com.govee.base_h71xx.airBind71xx.viewModel;

import com.govee.base2home.BaseViewModel;
import com.govee.base2light.pact.iot.AbsIotOpV1;
import com.govee.base_h71xx.airBind71xx.config.AirBindEventMgr;
import com.govee.base_h71xx.airBind71xx.viewModel.AirBindHelper;
import com.govee.base_h71xx.sku_base.adjust.BaseCommandOp;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.utils.UtlisKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nAirBindCtrShareVm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AirBindCtrShareVm.kt\ncom/govee/base_h71xx/airBind71xx/viewModel/AirBindCtrShareVm$initOpWapper$1$2\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,762:1\n32#2,4:763\n*S KotlinDebug\n*F\n+ 1 AirBindCtrShareVm.kt\ncom/govee/base_h71xx/airBind71xx/viewModel/AirBindCtrShareVm$initOpWapper$1$2\n*L\n162#1:763,4\n*E\n"})
/* loaded from: classes8.dex */
public final class AirBindCtrShareVm$initOpWapper$1$2 implements AirBindHelper.AirBindCheckCallback {
    AirBindCtrShareVm$initOpWapper$1$2() {
    }

    @Override // com.govee.base_h71xx.airBind71xx.viewModel.AirBindHelper.AirBindCheckCallback
    public void onCurBindDevice(ResponseSupportDevice.Device device) {
        if (device != null) {
            AirBindCtrShareVm airBindCtrShareVm = this.f76097a;
            SafeLog.Companion companion = SafeLog.Companion;
            String str = ((BaseViewModel) airBindCtrShareVm).f25844c;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-932474500(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(str, "air mac校验成功 checkBindThDevice：" + device.getBleAddress());
            }
            airBindCtrShareVm.g0().a0(device);
            AirBindEventMgr airBindEventMgrE0 = airBindCtrShareVm.e0();
            if (airBindEventMgrE0 != null) {
                airBindEventMgrE0.l();
            }
            AbsIotOpV1 absIotOpV1Q = airBindCtrShareVm.q();
            if (absIotOpV1Q == null || !absIotOpV1Q.isOpCommEnable()) {
                return;
            }
            airBindCtrShareVm.C0();
        }
    }

    @Override // com.govee.base_h71xx.airBind71xx.viewModel.AirBindHelper.AirBindCheckCallback
    public void onNeedUnbindTh(String bleAddress) {
        Intrinsics.checkNotNullParameter(bleAddress, "bleAddress");
        UtlisKt.logi(BaseCommandOp.f78049q, "需要通知设备解绑 bleAddress = " + bleAddress);
        AirBindCtrShareVm airBindCtrShareVm = this.f76097a;
        airBindCtrShareVm.b0(airBindCtrShareVm.k0());
    }

    @Override // com.govee.base_h71xx.airBind71xx.viewModel.AirBindHelper.AirBindCheckCallback
    public void showUnbindDialog() {
        this.f76097a.g0().E().postValue(Boolean.TRUE);
    }
}