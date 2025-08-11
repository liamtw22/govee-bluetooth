package com.govee.base_h71xx.temp71xx.viewModel;

import com.govee.base2home.BaseViewModel;
import com.govee.base2light.pact.iot.AbsIotOpV1;
import com.govee.base_h71xx.base.vm.PluginOpViewModel;
import com.govee.base_h71xx.sku_base.adjust.BaseCommandOp;
import com.govee.base_h71xx.sku_base.adjust.notify_event.ThermometerEvent;
import com.govee.base_h71xx.sku_base.ble.controller.TempHumCaliCtler;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.temp71xx.model.BindStatus;
import com.govee.base_h71xx.temp71xx.viewModel.ThermBindHelper;
import com.govee.base_h71xx.utils.UtlisKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nTempCtrShareVm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TempCtrShareVm.kt\ncom/govee/base_h71xx/temp71xx/viewModel/TempCtrShareVm$initOpWapper$2$1\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,953:1\n32#2,4:954\n32#2,4:958\n32#2,4:962\n32#2,4:966\n*S KotlinDebug\n*F\n+ 1 TempCtrShareVm.kt\ncom/govee/base_h71xx/temp71xx/viewModel/TempCtrShareVm$initOpWapper$2$1\n*L\n188#1:954,4\n200#1:958,4\n214#1:962,4\n230#1:966,4\n*E\n"})
/* loaded from: classes9.dex */
public final class TempCtrShareVm$initOpWapper$2$1 implements ThermBindHelper.ThermometerCheckCallback {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ TempCtrShareVm f79239a;

    TempCtrShareVm$initOpWapper$2$1(TempCtrShareVm tempCtrShareVm) {
        this.f79239a = tempCtrShareVm;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(TempCtrShareVm tempCtrShareVm) {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((BaseViewModel) tempCtrShareVm).f25844c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-548163415(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str, "校准温度计-发送失败");
        }
        tempCtrShareVm.M.set(!tempCtrShareVm.P);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(TempCtrShareVm tempCtrShareVm) {
        tempCtrShareVm.M.set(false);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(TempCtrShareVm tempCtrShareVm) {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((BaseViewModel) tempCtrShareVm).f25844c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-548163415(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(str, "校准温度计-湿度-发送失败");
        }
        return Unit.f141676a;
    }

    @Override // com.govee.base_h71xx.temp71xx.viewModel.ThermBindHelper.ThermometerCheckCallback
    public void onCurThermometer(ResponseSupportDevice.Device device) {
        ResponseSupportDevice.Device deviceO;
        if (device != null) {
            final TempCtrShareVm tempCtrShareVm = this.f79239a;
            SafeLog.Companion companion = SafeLog.Companion;
            String str = ((BaseViewModel) tempCtrShareVm).f25844c;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-548163415(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                int humCali = device.getHumCali();
                int temCali = device.getTemCali();
                String bleAddress = device.getBleAddress();
                AbsIotOpV1 absIotOpV1Q = tempCtrShareVm.q();
                LogInfra.Log.w(str, "温度计mac校验成功 humCali: " + humCali + " >> temCali: " + temCali + " checkBindThDevice：" + bleAddress + "  isOpCommEnable: " + (absIotOpV1Q != null ? Boolean.valueOf(absIotOpV1Q.isOpCommEnable()) : null));
            }
            ThermometerEvent.f78368a.d();
            AbsIotOpV1 absIotOpV1Q2 = tempCtrShareVm.q();
            if (absIotOpV1Q2 != null && absIotOpV1Q2.isOpCommEnable()) {
                tempCtrShareVm.t0();
            }
            if (tempCtrShareVm.d0().g() && tempCtrShareVm.d0().s().getValue() == BindStatus.BIND_CONNECTED && (deviceO = tempCtrShareVm.d0().o()) != null && deviceO.check4SameSetting(device)) {
                String str2 = ((BaseViewModel) tempCtrShareVm).f25844c;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p$s-548163415(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(str2, "----已绑定状态,不需要校准和修改状态");
                    return;
                }
                return;
            }
            tempCtrShareVm.d0().Y(device);
            if (tempCtrShareVm.c0().support4SensorTemp()) {
                PluginOpViewModel.excuSingle$default(tempCtrShareVm, new TempHumCaliCtler(false, device.getTemCali(), true, tempCtrShareVm.c0().supportTempCaliProtocol(), true), false, new Function0() { // from class: com.govee.base_h71xx.temp71xx.viewModel.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TempCtrShareVm$initOpWapper$2$1.d(tempCtrShareVm);
                    }
                }, new Function0() { // from class: com.govee.base_h71xx.temp71xx.viewModel.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TempCtrShareVm$initOpWapper$2$1.e(tempCtrShareVm);
                    }
                }, 2, null);
            }
            if (tempCtrShareVm.c0().support4SensorHum()) {
                PluginOpViewModel.excuSingle$default(tempCtrShareVm, new TempHumCaliCtler(false, device.getHumCali(), false, tempCtrShareVm.c0().supportTempCaliProtocol(), true), false, new Function0() { // from class: com.govee.base_h71xx.temp71xx.viewModel.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TempCtrShareVm$initOpWapper$2$1.f(tempCtrShareVm);
                    }
                }, null, 10, null);
            }
        }
    }

    @Override // com.govee.base_h71xx.temp71xx.viewModel.ThermBindHelper.ThermometerCheckCallback
    public void onNeedUnbindTh(String bleAddress) {
        Intrinsics.checkNotNullParameter(bleAddress, "bleAddress");
        UtlisKt.logi(BaseCommandOp.f78049q, "需要通知设备解绑 bleAddress = " + bleAddress);
        TempCtrShareVm tempCtrShareVm = this.f79239a;
        tempCtrShareVm.X(tempCtrShareVm.P);
    }

    @Override // com.govee.base_h71xx.temp71xx.viewModel.ThermBindHelper.ThermometerCheckCallback
    public void showUnbindDialog() {
        this.f79239a.d0().x().postValue(Boolean.TRUE);
    }
}