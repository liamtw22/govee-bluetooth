package com.govee.base_h71xx.airBind71xx.viewModel;

import com.govee.base2home.BaseViewModel;
import com.govee.base2home.iot.AbsCmd;
import com.govee.base2light.ble.BleUtil;
import com.govee.base_h71xx.light71xx.repository.IotCmdStatusParseV1;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.sku_base.adjust.BaseCommandOp;
import com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter;
import com.govee.base_h71xx.sku_base.iot.CmdMultiSync;
import com.govee.base_h71xx.sku_base.iot.CmdPtReal;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.utils.UtlisKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nAirBindCtrShareVm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AirBindCtrShareVm.kt\ncom/govee/base_h71xx/airBind71xx/viewModel/AirBindCtrShareVm$mIPlugOpCallbackAdapter$1\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,762:1\n70#2,4:763\n70#2,4:767\n18#2,4:771\n32#2,4:775\n32#2,4:779\n70#2,4:783\n*S KotlinDebug\n*F\n+ 1 AirBindCtrShareVm.kt\ncom/govee/base_h71xx/airBind71xx/viewModel/AirBindCtrShareVm$mIPlugOpCallbackAdapter$1\n*L\n204#1:763,4\n232#1:767,4\n273#1:771,4\n278#1:775,4\n283#1:779,4\n207#1:783,4\n*E\n"})
/* loaded from: classes8.dex */
public final class AirBindCtrShareVm$mIPlugOpCallbackAdapter$1 implements IPlugOpCallbackAdapter {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ AirBindCtrShareVm f76099a;

    AirBindCtrShareVm$mIPlugOpCallbackAdapter$1(AirBindCtrShareVm airBindCtrShareVm) {
        this.f76099a = airBindCtrShareVm;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(AirBindCtrShareVm airBindCtrShareVm, String str, boolean z2, byte[] bArr) {
        if (!z2) {
            SafeLog.Companion companion = SafeLog.Companion;
            String str2 = ((BaseViewModel) airBindCtrShareVm).f25844c;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p$s-932474500(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.e(str2, "----iotOpMultiSyncWriteSuc 解析数据失败");
            }
        }
        if (bArr != null) {
            airBindCtrShareVm.n0(bArr, str, true);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(AirBindCtrShareVm airBindCtrShareVm, boolean z2, byte[] bArr) {
        if (bArr != null) {
            airBindCtrShareVm.m0(bArr);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(AirBindCtrShareVm airBindCtrShareVm, byte[] it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        airBindCtrShareVm.m0(it2);
        return Unit.f141676a;
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.BleOpCallback
    public void bleWrite(byte b3, boolean z2) {
        IPlugOpCallbackAdapter.DefaultImpls.bleWrite(this, b3, z2);
        this.f76099a.W(b3, z2);
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    public void iotOpMultiSyncWriteSuc(CmdMultiSync cmdMultiSync, final String cmdJsonStr) {
        Intrinsics.checkNotNullParameter(cmdMultiSync, "cmdMultiSync");
        Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((BaseViewModel) this.f76099a).f25844c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-932474500(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.e(str, "----------iotOpMultiSyncWriteSuc---------- cmdJsonStr = " + cmdJsonStr);
        }
        IotCmdStatusParseV1.Companion companion2 = IotCmdStatusParseV1.f77608a;
        final AirBindCtrShareVm airBindCtrShareVm = this.f76099a;
        companion2.a(cmdJsonStr, new Function2() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.n
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AirBindCtrShareVm$mIPlugOpCallbackAdapter$1.d(airBindCtrShareVm, cmdJsonStr, ((Boolean) obj).booleanValue(), (byte[]) obj2);
            }
        });
        this.f76099a.v();
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    public void iotOpOnline(String softVersion, String cmdJsonStr, String wifiSoftVersion) {
        Intrinsics.checkNotNullParameter(softVersion, "softVersion");
        Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
        Intrinsics.checkNotNullParameter(wifiSoftVersion, "wifiSoftVersion");
        IotCmdStatusParseV1.Companion companion = IotCmdStatusParseV1.f77608a;
        final AirBindCtrShareVm airBindCtrShareVm = this.f76099a;
        companion.a(cmdJsonStr, new Function2() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.m
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AirBindCtrShareVm$mIPlugOpCallbackAdapter$1.e(airBindCtrShareVm, ((Boolean) obj).booleanValue(), (byte[]) obj2);
            }
        });
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    public void iotOpPtFail(AbsCmd absCmd) {
        Intrinsics.checkNotNullParameter(absCmd, "absCmd");
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((BaseViewModel) this.f76099a).f25844c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-932474500(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.e(str, "-------------iotOpPtFail------------");
        }
        this.f76099a.v();
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    public void iotOpPtRead(String cmdJsonStr) {
        Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
        IotCmdStatusParseV1.Companion companion = IotCmdStatusParseV1.f77608a;
        final AirBindCtrShareVm airBindCtrShareVm = this.f76099a;
        companion.b(cmdJsonStr, new Function1() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AirBindCtrShareVm$mIPlugOpCallbackAdapter$1.f(airBindCtrShareVm, (byte[]) obj);
            }
        });
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    public void iotOpPtWriteSuc(CmdPtReal cmdPtReal, String cmdJsonStr) {
        Intrinsics.checkNotNullParameter(cmdPtReal, "cmdPtReal");
        Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
        byte[] opCommandBytes = cmdPtReal.getOpCommandBytes();
        if (opCommandBytes == null || opCommandBytes.length != 20) {
            UtlisKt.loge(BaseCommandOp.f78049q, "parseWritePt() ble协议不完整");
            this.f76099a.v();
        } else {
            this.f76099a.n0(opCommandBytes, cmdJsonStr, false);
            this.f76099a.v();
        }
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base2light.pact.ble.AbsBleOp.OnStatusChangeByHeartListener
    public void onActiveReporting(byte b3, byte[] validBytes) {
        Intrinsics.checkNotNullParameter(validBytes, "validBytes");
        IPlugOpCallbackAdapter.DefaultImpls.onActiveReporting(this, b3, validBytes);
        if (b3 != BleProtocolConstants.f77953a.A()) {
            if (b3 == this.f76099a.j0().getIotAirQualityReadCmd()) {
                AirBindCtrShareVm airBindCtrShareVm = this.f76099a;
                airBindCtrShareVm.q0(airBindCtrShareVm.j0().parseIotAirQualityBytes(validBytes));
                return;
            }
            return;
        }
        byte[] bArrCopyOfRange = ArraysKt.copyOfRange(validBytes, 0, 6);
        boolean z2 = BleUtil.getSignedInt(bArrCopyOfRange, false) != 0;
        this.f76099a.g0().w().postValue(Boolean.valueOf(z2));
        if (!z2) {
            SafeLog.Companion companion = SafeLog.Companion;
            String str = ((BaseViewModel) this.f76099a).f25844c;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-932474500(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(str, "iot read-------当前无绑定空气净化器");
            }
            this.f76099a.g0().Z();
            return;
        }
        String addressBytes = BleUtil.toAddressBytes(bArrCopyOfRange, false);
        SafeLog.Companion companion2 = SafeLog.Companion;
        String str2 = ((BaseViewModel) this.f76099a).f25844c;
        Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p$s-932474500(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(str2, "iot read-------读绑定空气净化器回调 mac:" + addressBytes);
        }
        this.f76099a.g0().O();
        if (this.f76099a.g0().l()) {
            ResponseSupportDevice.Device deviceT = this.f76099a.g0().t();
            if (Intrinsics.areEqual(deviceT != null ? deviceT.getBleAddress() : null, addressBytes)) {
                String str3 = ((BaseViewModel) this.f76099a).f25844c;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p$s-932474500(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(str3, "iot read-------当前设备已在连接中");
                    return;
                }
                return;
            }
        }
        AirBindCtrShareVm airBindCtrShareVm2 = this.f76099a;
        Intrinsics.checkNotNull(addressBytes);
        airBindCtrShareVm2.V(addressBytes);
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base2light.pact.ble.AbsBleOp.OnStatusChangeByHeartListener
    public void onStatusChange(int i2) {
        IPlugOpCallbackAdapter.DefaultImpls.onStatusChange(this, i2);
        this.f76099a.onModelBack(Integer.valueOf(i2));
    }
}