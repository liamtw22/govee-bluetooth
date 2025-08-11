package com.govee.base_h71xx.sku_base.adjust;

import com.govee.base2home.iot.AbsCmd;
import com.govee.base2light.pact.iot.IIotOpResultV1;
import com.govee.base_h71xx.sku_base.constant.BusKey;
import com.govee.base_h71xx.sku_base.iot.CmdMultiSync;
import com.govee.base_h71xx.sku_base.iot.CmdPtReal;
import com.liveeventbus.LiveEventBus;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nBaseCommandOp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCommandOp.kt\ncom/govee/base_h71xx/sku_base/adjust/BaseCommandOp$iotOpResult$1\n+ 2 LiveEventBusUtils.kt\ncom/govee/base_h71xx/utils/LiveEventBusUtilsKt\n*L\n1#1,626:1\n12#2,2:627\n12#2,2:629\n*S KotlinDebug\n*F\n+ 1 BaseCommandOp.kt\ncom/govee/base_h71xx/sku_base/adjust/BaseCommandOp$iotOpResult$1\n*L\n127#1:627,2\n141#1:629,2\n*E\n"})
/* loaded from: classes9.dex */
public final class BaseCommandOp$iotOpResult$1 implements IIotOpResultV1 {
    BaseCommandOp$iotOpResult$1() {
    }

    @Override // com.govee.base2light.pact.iot.IIotOpResult
    public void cmdMultiSync(AbsCmd absCmd, String cmdJsonStr) {
        Intrinsics.checkNotNullParameter(absCmd, "absCmd");
        Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
        if (absCmd instanceof CmdMultiSync) {
            CmdMultiSync cmdMultiSync = (CmdMultiSync) absCmd;
            this.f78070a.y().iotOpMultiSyncWriteSuc(cmdMultiSync, cmdJsonStr);
            PlugOpCallbackManager plugOpCallbackManagerB = this.f78070a.B();
            if (plugOpCallbackManagerB != null) {
                plugOpCallbackManagerB.iotOpMultiSyncWriteSuc(cmdMultiSync, cmdJsonStr);
            }
        }
        BaseCommandOp.m(this.f78070a, false, 1, null);
    }

    @Override // com.govee.base2light.pact.iot.IIotOpResult
    public void cmdOnline(String softVersion, String cmdJsonStr, String wifiSoftVersion) {
        Intrinsics.checkNotNullParameter(softVersion, "softVersion");
        Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
        Intrinsics.checkNotNullParameter(wifiSoftVersion, "wifiSoftVersion");
        if (this.f78070a.v() == 1) {
            return;
        }
        this.f78070a.y().iotOpOnline(softVersion, cmdJsonStr, wifiSoftVersion);
        PlugOpCallbackManager plugOpCallbackManagerB = this.f78070a.B();
        if (plugOpCallbackManagerB != null) {
            plugOpCallbackManagerB.iotOpOnline(softVersion, cmdJsonStr, wifiSoftVersion);
        }
        BaseCommandOp.m(this.f78070a, false, 1, null);
    }

    @Override // com.govee.base2light.pact.iot.IIotOpResult
    public void cmdRead(String cmd, String cmdJsonStr) {
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
        if (this.f78070a.v() == 1) {
            return;
        }
        this.f78070a.y().iotOpPtRead(cmdJsonStr);
        PlugOpCallbackManager plugOpCallbackManagerB = this.f78070a.B();
        if (plugOpCallbackManagerB != null) {
            plugOpCallbackManagerB.iotOpPtRead(cmdJsonStr);
        }
        BaseCommandOp.m(this.f78070a, false, 1, null);
    }

    @Override // com.govee.base2light.pact.iot.IIotOpResult
    public void cmdWriteFail(boolean z2, AbsCmd absCmd) {
        Intrinsics.checkNotNullParameter(absCmd, "absCmd");
        if (Intrinsics.areEqual("ptReal", absCmd.getCmd()) || Intrinsics.areEqual("multiSync", absCmd.getCmd())) {
            this.f78070a.y().iotOpPtFail(absCmd);
            PlugOpCallbackManager plugOpCallbackManagerB = this.f78070a.B();
            if (plugOpCallbackManagerB != null) {
                plugOpCallbackManagerB.iotOpPtFail(absCmd);
            }
        }
        if (z2) {
            this.f78070a.V(2);
            LiveEventBus.get(BusKey.f79073e, Boolean.class).g(Boolean.FALSE);
            this.f78070a.M();
        }
        BaseCommandOp.m(this.f78070a, false, 1, null);
    }

    @Override // com.govee.base2light.pact.iot.IIotOpResult
    public void cmdWriteSuc(AbsCmd absCmd) {
        BaseCommandOp.m(this.f78070a, false, 1, null);
    }

    @Override // com.govee.base2light.pact.iot.IIotOpResultV1
    public void cmdWriteSuc4Pt(AbsCmd absCmd, String cmdJsonStr) {
        Intrinsics.checkNotNullParameter(absCmd, "absCmd");
        Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
        if (absCmd instanceof CmdPtReal) {
            CmdPtReal cmdPtReal = (CmdPtReal) absCmd;
            this.f78070a.y().iotOpPtWriteSuc(cmdPtReal, cmdJsonStr);
            PlugOpCallbackManager plugOpCallbackManagerB = this.f78070a.B();
            if (plugOpCallbackManagerB != null) {
                plugOpCallbackManagerB.iotOpPtWriteSuc(cmdPtReal, cmdJsonStr);
            }
        }
        BaseCommandOp.m(this.f78070a, false, 1, null);
    }

    @Override // com.govee.base2light.pact.iot.IIotOpResult
    public void noConnectIot() {
        this.f78070a.V(2);
        LiveEventBus.get(BusKey.f79073e, Boolean.class).g(Boolean.FALSE);
        this.f78070a.M();
        BaseCommandOp.m(this.f78070a, false, 1, null);
    }
}