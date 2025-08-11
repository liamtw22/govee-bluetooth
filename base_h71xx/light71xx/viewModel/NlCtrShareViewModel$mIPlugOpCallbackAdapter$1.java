package com.govee.base_h71xx.light71xx.viewModel;

import com.govee.base2home.BaseViewModel;
import com.govee.base2home.iot.AbsCmd;
import com.govee.base2light.ble.AbsBle;
import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.pact.ble.AbsBleOp;
import com.govee.base_h71xx.light71xx.controller.BrightnessOnOffController;
import com.govee.base_h71xx.light71xx.controller.LightRgbController;
import com.govee.base_h71xx.light71xx.repository.IotCmdStatusParseV1;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter;
import com.govee.base_h71xx.sku_base.iot.CmdMultiSync;
import com.govee.base_h71xx.sku_base.iot.CmdPtReal;
import com.govee.base_h71xx.utils.UtlisKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.util.JsonUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nNlCtrShareViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NlCtrShareViewModel.kt\ncom/govee/base_h71xx/light71xx/viewModel/NlCtrShareViewModel$mIPlugOpCallbackAdapter$1\n+ 2 utlis.kt\ncom/govee/base_h71xx/utils/UtlisKt\n*L\n1#1,773:1\n40#2,4:774\n40#2,4:778\n40#2,4:782\n*S KotlinDebug\n*F\n+ 1 NlCtrShareViewModel.kt\ncom/govee/base_h71xx/light71xx/viewModel/NlCtrShareViewModel$mIPlugOpCallbackAdapter$1\n*L\n176#1:774,4\n185#1:778,4\n202#1:782,4\n*E\n"})
/* loaded from: classes9.dex */
public final class NlCtrShareViewModel$mIPlugOpCallbackAdapter$1 implements IPlugOpCallbackAdapter {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ NlCtrShareViewModel f77701a;

    NlCtrShareViewModel$mIPlugOpCallbackAdapter$1(NlCtrShareViewModel nlCtrShareViewModel) {
        this.f77701a = nlCtrShareViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(CmdMultiSync cmdMultiSync, NlCtrShareViewModel nlCtrShareViewModel, boolean z2, byte[] bArr) {
        if (!z2) {
            byte[] opCommandBytes = cmdMultiSync.getOpCommandBytes();
            if (LogInfra.openLog()) {
                String str = ((BaseViewModel) nlCtrShareViewModel).f25844c;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-1079256920(...)");
                UtlisKt.loge(str, "MultiSync failed:" + BleUtil.bytesToHexString(opCommandBytes));
            }
            nlCtrShareViewModel.W(opCommandBytes);
        }
        if (bArr != null) {
            if (LogInfra.openLog()) {
                String str2 = ((BaseViewModel) nlCtrShareViewModel).f25844c;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p$s-1079256920(...)");
                UtlisKt.logd(str2, "iotOpMultiSyncWriteSuc:" + BleUtil.bytesToHexString(bArr));
            }
            nlCtrShareViewModel.u0(true, bArr);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(NlCtrShareViewModel nlCtrShareViewModel, boolean z2, byte[] bArr) {
        if (bArr != null) {
            nlCtrShareViewModel.u0(false, bArr);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(NlCtrShareViewModel nlCtrShareViewModel, byte[] it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        nlCtrShareViewModel.u0(false, it2);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(CmdPtReal cmdPtReal, NlCtrShareViewModel nlCtrShareViewModel, boolean z2, byte[] bArr) {
        if (!z2) {
            nlCtrShareViewModel.W(cmdPtReal.getOpCommandBytes());
        }
        if (bArr != null) {
            if (LogInfra.openLog()) {
                String str = ((BaseViewModel) nlCtrShareViewModel).f25844c;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-1079256920(...)");
                UtlisKt.loge(str, "iotOpPtWriteSuc:" + BleUtil.bytesToHexString(bArr));
            }
            nlCtrShareViewModel.u0(true, bArr);
        }
        return Unit.f141676a;
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.BleOpCallback
    public void bleWrite(byte b3, boolean z2) {
        IPlugOpCallbackAdapter.DefaultImpls.bleWrite(this, b3, z2);
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    public void iotOpMultiSyncWriteSuc(final CmdMultiSync cmdMultiSync, String cmdJsonStr) {
        Intrinsics.checkNotNullParameter(cmdMultiSync, "cmdMultiSync");
        Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
        IotCmdStatusParseV1.Companion companion = IotCmdStatusParseV1.f77608a;
        final NlCtrShareViewModel nlCtrShareViewModel = this.f77701a;
        companion.a(cmdJsonStr, new Function2() { // from class: com.govee.base_h71xx.light71xx.viewModel.j
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return NlCtrShareViewModel$mIPlugOpCallbackAdapter$1.e(cmdMultiSync, nlCtrShareViewModel, ((Boolean) obj).booleanValue(), (byte[]) obj2);
            }
        });
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    public void iotOpOnline(String softVersion, String cmdJsonStr, String wifiSoftVersion) {
        Intrinsics.checkNotNullParameter(softVersion, "softVersion");
        Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
        Intrinsics.checkNotNullParameter(wifiSoftVersion, "wifiSoftVersion");
        this.f77701a.b0().h(softVersion);
        IotCmdStatusParseV1.State state = (IotCmdStatusParseV1.State) JsonUtil.fromJson(cmdJsonStr, IotCmdStatusParseV1.State.class);
        if (state != null) {
            NlCtrShareViewModel nlCtrShareViewModel = this.f77701a;
            nlCtrShareViewModel.m().setValue(Boolean.valueOf(state.getOnOff() == 1));
            String str = ((BaseViewModel) nlCtrShareViewModel).f25844c;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-1079256920(...)");
            UtlisKt.logi(str, "mDeviceOnOff status = " + nlCtrShareViewModel.m().getValue());
        }
        IotCmdStatusParseV1.Companion companion = IotCmdStatusParseV1.f77608a;
        final NlCtrShareViewModel nlCtrShareViewModel2 = this.f77701a;
        companion.a(cmdJsonStr, new Function2() { // from class: com.govee.base_h71xx.light71xx.viewModel.h
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return NlCtrShareViewModel$mIPlugOpCallbackAdapter$1.f(nlCtrShareViewModel2, ((Boolean) obj).booleanValue(), (byte[]) obj2);
            }
        });
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    public void iotOpPtFail(AbsCmd absCmd) {
        Intrinsics.checkNotNullParameter(absCmd, "absCmd");
        String str = ((BaseViewModel) this.f77701a).f25844c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-1079256920(...)");
        UtlisKt.loge(str, "功能描述：透传写失败");
        this.f77701a.W(absCmd instanceof CmdPtReal ? ((CmdPtReal) absCmd).getOpCommandBytes() : absCmd instanceof CmdMultiSync ? ((CmdMultiSync) absCmd).getOpCommandBytes() : null);
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    public void iotOpPtRead(String cmdJsonStr) {
        Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
        IotCmdStatusParseV1.Companion companion = IotCmdStatusParseV1.f77608a;
        final NlCtrShareViewModel nlCtrShareViewModel = this.f77701a;
        companion.b(cmdJsonStr, new Function1() { // from class: com.govee.base_h71xx.light71xx.viewModel.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NlCtrShareViewModel$mIPlugOpCallbackAdapter$1.g(nlCtrShareViewModel, (byte[]) obj);
            }
        });
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    public void iotOpPtWriteSuc(final CmdPtReal cmdPtReal, String cmdJsonStr) {
        Intrinsics.checkNotNullParameter(cmdPtReal, "cmdPtReal");
        Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
        String str = ((BaseViewModel) this.f77701a).f25844c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-1079256920(...)");
        UtlisKt.logd(str, "功能描述：透传写成功");
        IotCmdStatusParseV1.Companion companion = IotCmdStatusParseV1.f77608a;
        final NlCtrShareViewModel nlCtrShareViewModel = this.f77701a;
        companion.a(cmdJsonStr, new Function2() { // from class: com.govee.base_h71xx.light71xx.viewModel.i
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return NlCtrShareViewModel$mIPlugOpCallbackAdapter$1.h(cmdPtReal, nlCtrShareViewModel, ((Boolean) obj).booleanValue(), (byte[]) obj2);
            }
        });
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base2light.pact.ble.AbsBleOp.OnStatusChangeByHeartListener
    public void onActiveReporting(byte b3, byte[] bArr) {
        IPlugOpCallbackAdapter.DefaultImpls.onActiveReporting(this, b3, bArr);
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base2light.pact.ble.AbsBleOp.OnStatusChangeByHeartListener
    public void onStatusChange(int i2) {
        AbsBleOp absBleOpL;
        AbsBle ble;
        if (i2 == 1 || i2 == BleProtocolConstants.f77953a.b0()) {
            String str = ((BaseViewModel) this.f77701a).f25844c;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-1079256920(...)");
            AbsBleOp absBleOpL2 = this.f77701a.l();
            AbsBle ble2 = absBleOpL2 != null ? absBleOpL2.getBle() : null;
            UtlisKt.logd(str, "onStatusChange: " + i2 + "  " + ble2 + " ; isIntercept = " + this.f77701a.j0());
            if (this.f77701a.j0() || (absBleOpL = this.f77701a.l()) == null || (ble = absBleOpL.getBle()) == null) {
                return;
            }
            ble.i(new BrightnessOnOffController(null, 1, null), new LightRgbController(null, 1, null));
        }
    }
}