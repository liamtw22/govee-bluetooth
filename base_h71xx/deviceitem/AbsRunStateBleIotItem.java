package com.govee.base_h71xx.deviceitem;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import androidx.annotation.WorkerThread;
import com.govee.base2home.iot.protype.v0.IotMsg;
import com.govee.base2home.iot.protype.v1.IotMsgV1;
import com.govee.base2home.iot.protype.v2.IotMsgV2;
import com.govee.base2home.main.AbsDevice;
import com.govee.base2home.main.ble.BleBroadcastController;
import com.govee.base2home.main.ble.EventBleBroadcast;
import com.govee.base2home.main.choose.DeviceFilter;
import com.govee.base2home.pact.GoodsType;
import com.govee.base2home.pact.Protocol;
import com.govee.kt.ui.device.Event4ItemUi;
import com.govee.kt.ui.device.IBleItem;
import com.govee.kt.ui.device.IIotItem;
import com.govee.kt.ui.device.IItem;
import com.govee.kt.ui.device.Item28;
import com.govee.kt.ui.device.base.BleExt;
import com.govee.kt.ui.device.base.IModel;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nRunStateItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunStateItem.kt\ncom/govee/base_h71xx/deviceitem/AbsRunStateBleIotItem\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,571:1\n70#2,4:572\n63#2,4:576\n63#2,4:580\n*S KotlinDebug\n*F\n+ 1 RunStateItem.kt\ncom/govee/base_h71xx/deviceitem/AbsRunStateBleIotItem\n*L\n355#1:572,4\n366#1:576,4\n406#1:580,4\n*E\n"})
/* loaded from: classes9.dex */
public abstract class AbsRunStateBleIotItem extends AbsRunStateItem implements IIotItem, IBleItem {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsRunStateBleIotItem(@NotNull AbsDevice device) {
        super(device);
        Intrinsics.checkNotNullParameter(device, "device");
        R(device);
    }

    @WorkerThread
    private final void P(boolean z2) {
        IItem iItemL = l();
        Item28 item28 = iItemL instanceof Item28 ? (Item28) iItemL : null;
        if (item28 == null) {
            return;
        }
        IModel iModelL = L();
        AbsModel4RunState absModel4RunState = iModelL instanceof AbsModel4RunState ? (AbsModel4RunState) iModelL : null;
        if (absModel4RunState == null) {
            return;
        }
        boolean zCheckBleVis = item28.checkBleVis(absModel4RunState.b());
        if (item28.q(absModel4RunState.g())) {
            zCheckBleVis = true;
        }
        if (item28.checkSwitchOn(absModel4RunState.o())) {
            zCheckBleVis = true;
        }
        if (item28.checkWifiStatus(absModel4RunState.d0().invoke().intValue())) {
            zCheckBleVis = true;
        }
        if (item28.r(absModel4RunState.b0().invoke().booleanValue())) {
            zCheckBleVis = true;
        }
        boolean z5 = item28.s(absModel4RunState.j0()) ? true : zCheckBleVis;
        if (z2 || !z5) {
            return;
        }
        Event4ItemUi.Companion companion = Event4ItemUi.f119189c;
        String key = j().getKey();
        Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
        Event4ItemUi.Companion.sendEvent$default(companion, key, false, 2, null);
    }

    private final boolean Q(String str, BluetoothDevice bluetoothDevice) {
        BleExt bleExtW;
        if (!Intrinsics.areEqual(j().getSku(), str)) {
            return false;
        }
        IModel iModelL = L();
        AbsModel4RunState absModel4RunState = iModelL instanceof AbsModel4RunState ? (AbsModel4RunState) iModelL : null;
        if (absModel4RunState == null || (bleExtW = absModel4RunState.W()) == null) {
            return false;
        }
        return bleExtW.isSame(bluetoothDevice);
    }

    private final void R(AbsDevice absDevice) {
        BleExt bleExtW;
        IModel iModelL = L();
        AbsModel4RunState absModel4RunState = iModelL instanceof AbsModel4RunState ? (AbsModel4RunState) iModelL : null;
        if (absModel4RunState == null || (bleExtW = absModel4RunState.W()) == null) {
            return;
        }
        String address = bleExtW.getAddress();
        if (address == null || address.length() == 0) {
            BleBroadcastController.getInstance().O(absDevice.getSku(), bleExtW.getBleName());
        } else {
            BleBroadcastController.getInstance().M(absDevice.getSku(), bleExtW.getAddress(), false);
        }
        DeviceFilter.f33271e.b(absDevice.getSku(), bleExtW.getAddress(), bleExtW.getBleName());
    }

    @Override // com.govee.kt.ui.device.IDeviceItem
    @WorkerThread
    public boolean A(@NotNull EventBleBroadcast event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String strD = event.d();
        BluetoothDevice bluetoothDeviceA = event.a();
        Intrinsics.checkNotNull(strD);
        Intrinsics.checkNotNull(bluetoothDeviceA);
        if (!Q(strD, bluetoothDeviceA)) {
            return false;
        }
        IModel iModelL = L();
        AbsModel4RunState absModel4RunState = iModelL instanceof AbsModel4RunState ? (AbsModel4RunState) iModelL : null;
        if (absModel4RunState == null) {
            return false;
        }
        byte[] bArrC = event.c();
        if (bArrC != null) {
            absModel4RunState.y(bArrC);
            absModel4RunState.z(bArrC);
            absModel4RunState.x(bArrC);
        }
        absModel4RunState.H(bluetoothDeviceA);
        absModel4RunState.F(System.currentTimeMillis());
        P(false);
        return true;
    }

    @Override // com.govee.kt.ui.device.IDeviceItem
    public void B(boolean z2) {
        SafeLog.Companion companion = SafeLog.Companion;
        String strM = M();
        Intrinsics.checkNotNullExpressionValue(strM, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strM, "removed() sku = " + j().getSku() + " ; device = " + j().getDevice());
        }
        IModel iModelL = L();
        AbsModel4RunState absModel4RunState = iModelL instanceof AbsModel4RunState ? (AbsModel4RunState) iModelL : null;
        if (absModel4RunState != null) {
            BleExt bleExtW = absModel4RunState.W();
            String address = bleExtW != null ? bleExtW.getAddress() : null;
            BleExt bleExtW2 = absModel4RunState.W();
            String bleName = bleExtW2 != null ? bleExtW2.getBleName() : null;
            BleBroadcastController.getInstance().W(address);
            BleBroadcastController.getInstance().X(bleName);
            DeviceFilter.f33271e.f(absModel4RunState.i().getSku(), address, bleName);
        }
    }

    @Override // com.govee.base_h71xx.deviceitem.AbsRunStateItem, com.govee.kt.ui.device.IDeviceItem
    protected void J() {
        super.J();
        P(true);
    }

    @Override // com.govee.base_h71xx.deviceitem.AbsRunStateItem
    protected final void O(@NotNull Context context, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        IModel iModelL = L();
        AbsModel4RunState absModel4RunState = iModelL instanceof AbsModel4RunState ? (AbsModel4RunState) iModelL : null;
        if (absModel4RunState != null) {
            absModel4RunState.t0(context, z2);
            return;
        }
        SafeLog.Companion companion = SafeLog.Companion;
        String strM = M();
        Intrinsics.checkNotNullExpressionValue(strM, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.e(strM, "switchOp() model is generate error!! iModel = " + L());
        }
    }

    @Override // com.govee.kt.ui.device.IDeviceItem
    public final void b(boolean z2) {
        IModel iModelL = L();
        AbsModel4RunState absModel4RunState = iModelL instanceof AbsModel4RunState ? (AbsModel4RunState) iModelL : null;
        if (absModel4RunState == null) {
            return;
        }
        absModel4RunState.I(z2);
        P(false);
    }

    @Override // com.govee.kt.ui.device.IBleItem
    public void btInRange() {
        IModel iModelL = L();
        AbsModel4RunState absModel4RunState = iModelL instanceof AbsModel4RunState ? (AbsModel4RunState) iModelL : null;
        if (absModel4RunState != null) {
            absModel4RunState.F(System.currentTimeMillis());
            P(false);
        }
    }

    @Override // com.govee.kt.ui.device.IBleItem
    public void btUnable() {
        IModel iModelL = L();
        AbsModel4RunState absModel4RunState = iModelL instanceof AbsModel4RunState ? (AbsModel4RunState) iModelL : null;
        if (absModel4RunState != null) {
            absModel4RunState.F(0L);
        }
    }

    @Override // com.govee.kt.ui.device.IIotOnline
    public final void checkIotOnline() {
        IModel iModelL = L();
        AbsModel4RunState absModel4RunState = iModelL instanceof AbsModel4RunState ? (AbsModel4RunState) iModelL : null;
        if (absModel4RunState != null) {
            absModel4RunState.checkIotOnline();
        }
    }

    @Override // com.govee.kt.ui.device.IDeviceItem
    public final int f() {
        return 3;
    }

    @Override // com.govee.kt.ui.device.IIotItem
    public void netUnable() {
        IModel iModelL = L();
        AbsModel4RunState absModel4RunState = iModelL instanceof AbsModel4RunState ? (AbsModel4RunState) iModelL : null;
        if (absModel4RunState != null) {
            absModel4RunState.r0(0L);
            absModel4RunState.q0(0L);
        }
    }

    @Override // com.govee.kt.ui.device.IIotItem
    public boolean parseIotMsgV0(@NotNull IotMsg msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        IModel iModelL = L();
        AbsModel4RunState absModel4RunState = iModelL instanceof AbsModel4RunState ? (AbsModel4RunState) iModelL : null;
        if (absModel4RunState == null) {
            return false;
        }
        if (!Intrinsics.areEqual(j().getKey(), msg.sku + "_" + msg.device)) {
            return false;
        }
        absModel4RunState.r0(System.currentTimeMillis());
        absModel4RunState.g0(msg);
        P(false);
        return true;
    }

    @Override // com.govee.kt.ui.device.IIotItem
    public boolean parseIotMsgV1(@NotNull IotMsgV1 msg, @NotNull String jsonStr) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        IModel iModelL = L();
        AbsModel4RunState absModel4RunState = iModelL instanceof AbsModel4RunState ? (AbsModel4RunState) iModelL : null;
        if (absModel4RunState == null) {
            return false;
        }
        if (!Intrinsics.areEqual(j().getKey(), msg.sku + "_" + msg.device)) {
            return false;
        }
        absModel4RunState.r0(System.currentTimeMillis());
        absModel4RunState.h0(msg, jsonStr);
        P(false);
        return true;
    }

    @Override // com.govee.kt.ui.device.IIotItem
    public boolean parseIotMsgV2(@NotNull IotMsgV2 msg, @NotNull String jsonStr) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        IModel iModelL = L();
        AbsModel4RunState absModel4RunState = iModelL instanceof AbsModel4RunState ? (AbsModel4RunState) iModelL : null;
        if (absModel4RunState == null) {
            return false;
        }
        String str = msg.sku + "_" + msg.device;
        if (!Intrinsics.areEqual(j().getKey(), str)) {
            return false;
        }
        if (j().getGoodsType() != 0) {
            Protocol protocolBeProtocol = GoodsType.beProtocol(msg.pactType, msg.pactCode);
            SafeLog.Companion companion = SafeLog.Companion;
            String strM = M();
            Intrinsics.checkNotNullExpressionValue(strM, "<get-TAG>(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.i(strM, "parseIotMsgV2() key = " + str + " ; protocol.key = " + protocolBeProtocol.d());
            }
            absModel4RunState.G(protocolBeProtocol);
        }
        absModel4RunState.r0(System.currentTimeMillis());
        absModel4RunState.i0(msg, jsonStr);
        P(false);
        return true;
    }

    @Override // com.govee.kt.ui.device.IIotOnline
    public final void quickIotOnlineCheck() {
        IModel iModelL = L();
        AbsModel4RunState absModel4RunState = iModelL instanceof AbsModel4RunState ? (AbsModel4RunState) iModelL : null;
        if (absModel4RunState != null) {
            absModel4RunState.quickIotOnlineCheck();
        }
    }

    @Override // com.govee.kt.ui.device.IIotOnline
    public final void stopIotTimer4Status() {
        IModel iModelL = L();
        AbsModel4RunState absModel4RunState = iModelL instanceof AbsModel4RunState ? (AbsModel4RunState) iModelL : null;
        if (absModel4RunState != null) {
            absModel4RunState.stopIotTimer4Status();
        }
    }

    @Override // com.govee.kt.ui.device.IDeviceItem
    public final boolean w() {
        return true;
    }

    @Override // com.govee.kt.ui.device.IDeviceItem
    public final boolean x() {
        return true;
    }
}