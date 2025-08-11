package com.govee.base_h71xx.sku_base.adjust;

import com.govee.base2home.iot.AbsCmd;
import com.govee.base2light.pact.ble.AbsBleOp;
import com.govee.base_h71xx.sku_base.adjust.BaseCommandOp;
import com.govee.base_h71xx.sku_base.iot.CmdMultiSync;
import com.govee.base_h71xx.sku_base.iot.CmdPtReal;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public interface IPlugOpCallbackAdapter extends BaseCommandOp.IotOpCallback, BaseCommandOp.BleOpCallback, AbsBleOp.OnStatusChangeByHeartListener {

    public static final class DefaultImpls {
        public static void bleWrite(@NotNull IPlugOpCallbackAdapter iPlugOpCallbackAdapter, byte b3, boolean z2) {
        }

        public static void iotOpMultiSyncWriteSuc(@NotNull IPlugOpCallbackAdapter iPlugOpCallbackAdapter, @NotNull CmdMultiSync cmdMultiSync, @NotNull String cmdJsonStr) {
            Intrinsics.checkNotNullParameter(cmdMultiSync, "cmdMultiSync");
            Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
        }

        public static void iotOpOnline(@NotNull IPlugOpCallbackAdapter iPlugOpCallbackAdapter, @NotNull String softVersion, @NotNull String cmdJsonStr, @NotNull String wifiSoftVersion) {
            Intrinsics.checkNotNullParameter(softVersion, "softVersion");
            Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
            Intrinsics.checkNotNullParameter(wifiSoftVersion, "wifiSoftVersion");
        }

        public static void iotOpPtFail(@NotNull IPlugOpCallbackAdapter iPlugOpCallbackAdapter, @NotNull AbsCmd absCmd) {
            Intrinsics.checkNotNullParameter(absCmd, "absCmd");
        }

        public static void iotOpPtRead(@NotNull IPlugOpCallbackAdapter iPlugOpCallbackAdapter, @NotNull String cmdJsonStr) {
            Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
        }

        public static void iotOpPtWriteSuc(@NotNull IPlugOpCallbackAdapter iPlugOpCallbackAdapter, @NotNull CmdPtReal cmdPtReal, @NotNull String cmdJsonStr) {
            Intrinsics.checkNotNullParameter(cmdPtReal, "cmdPtReal");
            Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
        }

        public static void onActiveReporting(@NotNull IPlugOpCallbackAdapter iPlugOpCallbackAdapter, byte b3, @NotNull byte[] validBytes) {
            Intrinsics.checkNotNullParameter(validBytes, "validBytes");
        }

        public static void onStatusChange(@NotNull IPlugOpCallbackAdapter iPlugOpCallbackAdapter, int i2) {
        }
    }

    void bleWrite(byte b3, boolean z2);

    @Override // com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    void iotOpMultiSyncWriteSuc(@NotNull CmdMultiSync cmdMultiSync, @NotNull String str);

    @Override // com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    void iotOpOnline(@NotNull String str, @NotNull String str2, @NotNull String str3);

    @Override // com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    void iotOpPtFail(@NotNull AbsCmd absCmd);

    @Override // com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    void iotOpPtRead(@NotNull String str);

    @Override // com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    void iotOpPtWriteSuc(@NotNull CmdPtReal cmdPtReal, @NotNull String str);

    void onActiveReporting(byte b3, @NotNull byte[] bArr);

    void onStatusChange(int i2);
}