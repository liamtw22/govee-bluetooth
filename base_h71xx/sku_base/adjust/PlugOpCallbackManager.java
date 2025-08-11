package com.govee.base_h71xx.sku_base.adjust;

import com.govee.base2home.iot.AbsCmd;
import com.govee.base_h71xx.sku_base.iot.CmdMultiSync;
import com.govee.base_h71xx.sku_base.iot.CmdPtReal;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nPlugOpCallbackManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlugOpCallbackManager.kt\ncom/govee/base_h71xx/sku_base/adjust/PlugOpCallbackManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,138:1\n1869#2,2:139\n1869#2,2:141\n1869#2,2:143\n1869#2,2:145\n1869#2,2:147\n1869#2,2:149\n1869#2,2:151\n1869#2,2:153\n*S KotlinDebug\n*F\n+ 1 PlugOpCallbackManager.kt\ncom/govee/base_h71xx/sku_base/adjust/PlugOpCallbackManager\n*L\n38#1:139,2\n49#1:141,2\n60#1:143,2\n71#1:145,2\n79#1:147,2\n87#1:149,2\n95#1:151,2\n103#1:153,2\n*E\n"})
/* loaded from: classes9.dex */
public final class PlugOpCallbackManager implements IPlugOpCallbackAdapter {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private final HashSet<IPlugOpCallbackAdapter> f78072a = new HashSet<>();

    public final void a(@NotNull IPlugOpCallbackAdapter callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f78072a.add(callback);
    }

    public final void b(@NotNull IPlugOpCallbackAdapter callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f78072a.clear();
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.BleOpCallback
    public void bleWrite(byte b3, boolean z2) {
        if (this.f78072a.isEmpty()) {
            return;
        }
        Iterator<T> it2 = this.f78072a.iterator();
        while (it2.hasNext()) {
            ((IPlugOpCallbackAdapter) it2.next()).bleWrite(b3, z2);
        }
    }

    public final void c(@Nullable IPlugOpCallbackAdapter iPlugOpCallbackAdapter) {
        if (iPlugOpCallbackAdapter != null) {
            this.f78072a.remove(iPlugOpCallbackAdapter);
        }
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    public void iotOpMultiSyncWriteSuc(@NotNull CmdMultiSync cmdMultiSync, @NotNull String cmdJsonStr) {
        Intrinsics.checkNotNullParameter(cmdMultiSync, "cmdMultiSync");
        Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
        if (this.f78072a.isEmpty()) {
            return;
        }
        Iterator<T> it2 = this.f78072a.iterator();
        while (it2.hasNext()) {
            ((IPlugOpCallbackAdapter) it2.next()).iotOpMultiSyncWriteSuc(cmdMultiSync, cmdJsonStr);
        }
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    public void iotOpOnline(@NotNull String softVersion, @NotNull String cmdJsonStr, @NotNull String wifiSoftVersion) {
        Intrinsics.checkNotNullParameter(softVersion, "softVersion");
        Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
        Intrinsics.checkNotNullParameter(wifiSoftVersion, "wifiSoftVersion");
        if (this.f78072a.isEmpty()) {
            return;
        }
        Iterator<T> it2 = this.f78072a.iterator();
        while (it2.hasNext()) {
            ((IPlugOpCallbackAdapter) it2.next()).iotOpOnline(softVersion, cmdJsonStr, wifiSoftVersion);
        }
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    public void iotOpPtFail(@NotNull AbsCmd absCmd) {
        Intrinsics.checkNotNullParameter(absCmd, "absCmd");
        if (this.f78072a.isEmpty()) {
            return;
        }
        Iterator<T> it2 = this.f78072a.iterator();
        while (it2.hasNext()) {
            ((IPlugOpCallbackAdapter) it2.next()).iotOpPtFail(absCmd);
        }
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    public void iotOpPtRead(@NotNull String cmdJsonStr) {
        Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
        if (this.f78072a.isEmpty()) {
            return;
        }
        Iterator<T> it2 = this.f78072a.iterator();
        while (it2.hasNext()) {
            ((IPlugOpCallbackAdapter) it2.next()).iotOpPtRead(cmdJsonStr);
        }
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.IotOpCallback
    public void iotOpPtWriteSuc(@NotNull CmdPtReal cmdPtReal, @NotNull String cmdJsonStr) {
        Intrinsics.checkNotNullParameter(cmdPtReal, "cmdPtReal");
        Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
        if (this.f78072a.isEmpty()) {
            return;
        }
        Iterator<T> it2 = this.f78072a.iterator();
        while (it2.hasNext()) {
            ((IPlugOpCallbackAdapter) it2.next()).iotOpPtWriteSuc(cmdPtReal, cmdJsonStr);
        }
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base2light.pact.ble.AbsBleOp.OnStatusChangeByHeartListener
    public void onActiveReporting(byte b3, @NotNull byte[] validBytes) {
        Intrinsics.checkNotNullParameter(validBytes, "validBytes");
        if (this.f78072a.isEmpty()) {
            return;
        }
        Iterator<T> it2 = this.f78072a.iterator();
        while (it2.hasNext()) {
            ((IPlugOpCallbackAdapter) it2.next()).onActiveReporting(b3, validBytes);
        }
    }

    @Override // com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter, com.govee.base2light.pact.ble.AbsBleOp.OnStatusChangeByHeartListener
    public void onStatusChange(int i2) {
        if (this.f78072a.isEmpty()) {
            return;
        }
        Iterator<T> it2 = this.f78072a.iterator();
        while (it2.hasNext()) {
            ((IPlugOpCallbackAdapter) it2.next()).onStatusChange(i2);
        }
    }
}