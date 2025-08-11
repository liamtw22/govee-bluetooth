package com.govee.base_h71xx.temp71xx.viewModel;

import com.govee.base2home.BaseViewModel;
import com.govee.base2home.iot.AbsCmd;
import com.govee.base2light.ble.BleUtil;
import com.govee.base_h71xx.light71xx.repository.IotCmdStatusParseV1;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.sku_base.adjust.BaseCommandOp;
import com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter;
import com.govee.base_h71xx.sku_base.adjust.component.bean.ThermometerSensorInfo;
import com.govee.base_h71xx.sku_base.iot.CmdMultiSync;
import com.govee.base_h71xx.sku_base.iot.CmdPtReal;
import com.govee.base_h71xx.utils.UtlisKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nTempCtrShareVm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TempCtrShareVm.kt\ncom/govee/base_h71xx/temp71xx/viewModel/TempCtrShareVm$mIPlugOpCallbackAdapter$1\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,953:1\n70#2,4:954\n46#2,4:958\n70#2,4:962\n70#2,4:966\n32#2,4:970\n18#2,4:974\n*S KotlinDebug\n*F\n+ 1 TempCtrShareVm.kt\ncom/govee/base_h71xx/temp71xx/viewModel/TempCtrShareVm$mIPlugOpCallbackAdapter$1\n*L\n269#1:954,4\n282#1:958,4\n305#1:962,4\n272#1:966,4\n292#1:970,4\n330#1:974,4\n*E\n"})
/* loaded from: classes9.dex */
public final class TempCtrShareVm$mIPlugOpCallbackAdapter$1 implements IPlugOpCallbackAdapter {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ TempCtrShareVm f79240a;

    TempCtrShareVm$mIPlugOpCallbackAdapter$1(TempCtrShareVm tempCtrShareVm) {
        this.f79240a = tempCtrShareVm;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(TempCtrShareVm tempCtrShareVm, boolean z2, byte[] bArr) {
        if (!z2) {
            SafeLog.Companion companion = SafeLog.Companion;
            String str = ((BaseViewModel) tempCtrShareVm).f25844c;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-548163415(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.e(str, "----iotOpMultiSyncWriteSuc 解析数据失败");
            }
        }
        if (bArr != null) {
            tempCtrShareVm.m0(bArr, true);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(TempCtrShareVm tempCtrShareVm, boolean z2, byte[] bArr) {
        if (bArr != null) {
            tempCtrShareVm.l0(bArr);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(TempCtrShareVm tempCtrShareVm, byte[] it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((BaseViewModel) tempCtrShareVm).f25844c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-548163415(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str, "---------iotOpPtRead");
        }
        tempCtrShareVm.l0(it2);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(TempCtrShareVm tempCtrShareVm, byte[] ptBytes) {
        Intrinsics.checkNotNullParameter(ptBytes, "ptBytes");
        byte[] validBleBytes = BleUtil.parseValidBleBytes(ptBytes);
        if (ptBytes[1] == BleProtocolConstants.f77953a.P()) {
            SafeLog.Companion companion = SafeLog.Companion;
            String str = ((BaseViewModel) tempCtrShareVm).f25844c;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-548163415(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(str, "iot write------SINGLE_GET_THERMOMETER");
            }
            ThermometerSensorInfo.Companion companion2 = ThermometerSensorInfo.f78239g;
            Intrinsics.checkNotNull(validBleBytes);
            tempCtrShareVm.o0(companion2.d(validBleBytes));
        }
        return Unit.f141676a;
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.BleOpCallback
    public void bleWrite(byte b3, boolean z2) {
        IPlugOpCallbackAdapter.DefaultImpls.bleWrite(this, b3, z2);
        this.f79240a.T(b3, z2);
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    public void iotOpMultiSyncWriteSuc(CmdMultiSync cmdMultiSync, String cmdJsonStr) {
        Intrinsics.checkNotNullParameter(cmdMultiSync, "cmdMultiSync");
        Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((BaseViewModel) this.f79240a).f25844c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-548163415(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.e(str, "----------iotOpMultiSyncWriteSuc----------");
        }
        IotCmdStatusParseV1.Companion companion2 = IotCmdStatusParseV1.f77608a;
        final TempCtrShareVm tempCtrShareVm = this.f79240a;
        companion2.a(cmdJsonStr, new Function2() { // from class: com.govee.base_h71xx.temp71xx.viewModel.o
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TempCtrShareVm$mIPlugOpCallbackAdapter$1.e(tempCtrShareVm, ((Boolean) obj).booleanValue(), (byte[]) obj2);
            }
        });
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    public void iotOpOnline(String softVersion, String cmdJsonStr, String wifiSoftVersion) {
        Intrinsics.checkNotNullParameter(softVersion, "softVersion");
        Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
        Intrinsics.checkNotNullParameter(wifiSoftVersion, "wifiSoftVersion");
        IotCmdStatusParseV1.Companion companion = IotCmdStatusParseV1.f77608a;
        final TempCtrShareVm tempCtrShareVm = this.f79240a;
        companion.a(cmdJsonStr, new Function2() { // from class: com.govee.base_h71xx.temp71xx.viewModel.m
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TempCtrShareVm$mIPlugOpCallbackAdapter$1.f(tempCtrShareVm, ((Boolean) obj).booleanValue(), (byte[]) obj2);
            }
        });
        if (this.f79240a.c0().needGetIotByTimer()) {
            this.f79240a.t0();
        }
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    public void iotOpPtFail(AbsCmd absCmd) {
        Intrinsics.checkNotNullParameter(absCmd, "absCmd");
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((BaseViewModel) this.f79240a).f25844c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-548163415(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.e(str, "-------------iotOpPtFail------------");
        }
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    public void iotOpPtRead(String cmdJsonStr) {
        Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
        IotCmdStatusParseV1.Companion companion = IotCmdStatusParseV1.f77608a;
        final TempCtrShareVm tempCtrShareVm = this.f79240a;
        companion.b(cmdJsonStr, new Function1() { // from class: com.govee.base_h71xx.temp71xx.viewModel.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TempCtrShareVm$mIPlugOpCallbackAdapter$1.g(tempCtrShareVm, (byte[]) obj);
            }
        });
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    public void iotOpPtWriteSuc(CmdPtReal cmdPtReal, String cmdJsonStr) {
        Intrinsics.checkNotNullParameter(cmdPtReal, "cmdPtReal");
        Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((BaseViewModel) this.f79240a).f25844c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-548163415(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.v(str, "----------iotOpPtWriteSuc----------");
        }
        byte[] opCommandBytes = cmdPtReal.getOpCommandBytes();
        if (opCommandBytes == null || opCommandBytes.length != 20) {
            UtlisKt.loge(BaseCommandOp.f78049q, "parseWritePt() ble协议不完整");
        } else {
            if (opCommandBytes[1] != BleProtocolConstants.f77953a.P()) {
                this.f79240a.m0(opCommandBytes, false);
                return;
            }
            IotCmdStatusParseV1.Companion companion2 = IotCmdStatusParseV1.f77608a;
            final TempCtrShareVm tempCtrShareVm = this.f79240a;
            companion2.b(cmdJsonStr, new Function1() { // from class: com.govee.base_h71xx.temp71xx.viewModel.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TempCtrShareVm$mIPlugOpCallbackAdapter$1.h(tempCtrShareVm, (byte[]) obj);
                }
            });
        }
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base2light.pact.ble.AbsBleOp.OnStatusChangeByHeartListener
    public void onActiveReporting(byte b3, byte[] bArr) {
        IPlugOpCallbackAdapter.DefaultImpls.onActiveReporting(this, b3, bArr);
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base2light.pact.ble.AbsBleOp.OnStatusChangeByHeartListener
    public void onStatusChange(int i2) {
        IPlugOpCallbackAdapter.DefaultImpls.onStatusChange(this, i2);
        this.f79240a.onModelBack(Integer.valueOf(i2));
    }
}