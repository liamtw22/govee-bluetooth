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
import com.govee.kt.ui.device.Item26;
import com.govee.kt.ui.device.base.AbsKitchenWasteItem;
import com.govee.kt.ui.device.base.BleExt;
import com.govee.kt.ui.device.base.IModel;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nCookerItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CookerItem.kt\ncom/govee/base_h71xx/deviceitem/AbsKitchenWasteBleIotItem\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,1055:1\n70#2,4:1056\n63#2,4:1060\n63#2,4:1064\n*S KotlinDebug\n*F\n+ 1 CookerItem.kt\ncom/govee/base_h71xx/deviceitem/AbsKitchenWasteBleIotItem\n*L\n880#1:1056,4\n891#1:1060,4\n931#1:1064,4\n*E\n"})
/* loaded from: classes9.dex */
public abstract class AbsKitchenWasteBleIotItem extends AbsKitchenWasteItem implements IIotItem, IBleItem {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsKitchenWasteBleIotItem(@NotNull AbsDevice device) {
        super(device);
        Intrinsics.checkNotNullParameter(device, "device");
        R(device);
    }

    @WorkerThread
    private final void P(boolean z2) {
        IItem iItemL = l();
        Item26 item26 = iItemL instanceof Item26 ? (Item26) iItemL : null;
        if (item26 == null) {
            return;
        }
        IModel iModelL = L();
        AbsModelKitchenWaste absModelKitchenWaste = iModelL instanceof AbsModelKitchenWaste ? (AbsModelKitchenWaste) iModelL : null;
        if (absModelKitchenWaste == null) {
            return;
        }
        item26.K(absModelKitchenWaste.W());
        boolean zCheckBleVis = item26.checkBleVis(absModelKitchenWaste.b());
        if (item26.q(absModelKitchenWaste.g())) {
            zCheckBleVis = true;
        }
        if (item26.checkSwitchOn(absModelKitchenWaste.o())) {
            zCheckBleVis = true;
        }
        if (item26.checkWifiStatus(absModelKitchenWaste.e0().invoke().intValue())) {
            zCheckBleVis = true;
        }
        if (item26.s(absModelKitchenWaste.c0().invoke().booleanValue())) {
            zCheckBleVis = true;
        }
        if (item26.checkHintResId(absModelKitchenWaste.hintResId())) {
            zCheckBleVis = true;
        }
        if (item26.t(absModelKitchenWaste.s0())) {
            zCheckBleVis = true;
        }
        if (item26.r(absModelKitchenWaste.j0())) {
            zCheckBleVis = true;
        }
        boolean z5 = item26.u(absModelKitchenWaste.y0()) ? true : zCheckBleVis;
        if (z2 || !z5) {
            return;
        }
        Event4ItemUi.Companion companion = Event4ItemUi.f119189c;
        String key = j().getKey();
        Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
        Event4ItemUi.Companion.sendEvent$default(companion, key, false, 2, null);
    }

    private final boolean Q(String str, BluetoothDevice bluetoothDevice) {
        BleExt bleExtX;
        if (!Intrinsics.areEqual(j().getSku(), str)) {
            return false;
        }
        IModel iModelL = L();
        AbsModelKitchenWaste absModelKitchenWaste = iModelL instanceof AbsModelKitchenWaste ? (AbsModelKitchenWaste) iModelL : null;
        if (absModelKitchenWaste == null || (bleExtX = absModelKitchenWaste.X()) == null) {
            return false;
        }
        return bleExtX.isSame(bluetoothDevice);
    }

    private final void R(AbsDevice absDevice) {
        BleExt bleExtX;
        IModel iModelL = L();
        AbsModelKitchenWaste absModelKitchenWaste = iModelL instanceof AbsModelKitchenWaste ? (AbsModelKitchenWaste) iModelL : null;
        if (absModelKitchenWaste == null || (bleExtX = absModelKitchenWaste.X()) == null) {
            return;
        }
        String address = bleExtX.getAddress();
        if (address == null || address.length() == 0) {
            BleBroadcastController.getInstance().O(absDevice.getSku(), bleExtX.getBleName());
        } else {
            BleBroadcastController.getInstance().M(absDevice.getSku(), bleExtX.getAddress(), false);
        }
        DeviceFilter.f33271e.b(absDevice.getSku(), bleExtX.getAddress(), bleExtX.getBleName());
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
        AbsModelKitchenWaste absModelKitchenWaste = iModelL instanceof AbsModelKitchenWaste ? (AbsModelKitchenWaste) iModelL : null;
        if (absModelKitchenWaste == null) {
            return false;
        }
        byte[] bArrC = event.c();
        if (bArrC != null) {
            absModelKitchenWaste.y(bArrC);
            absModelKitchenWaste.z(bArrC);
            absModelKitchenWaste.x(bArrC);
        }
        absModelKitchenWaste.H(bluetoothDeviceA);
        absModelKitchenWaste.F(System.currentTimeMillis());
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
        AbsModelKitchenWaste absModelKitchenWaste = iModelL instanceof AbsModelKitchenWaste ? (AbsModelKitchenWaste) iModelL : null;
        if (absModelKitchenWaste != null) {
            BleExt bleExtX = absModelKitchenWaste.X();
            String address = bleExtX != null ? bleExtX.getAddress() : null;
            BleExt bleExtX2 = absModelKitchenWaste.X();
            String bleName = bleExtX2 != null ? bleExtX2.getBleName() : null;
            BleBroadcastController.getInstance().W(address);
            BleBroadcastController.getInstance().X(bleName);
            DeviceFilter.f33271e.f(absModelKitchenWaste.i().getSku(), address, bleName);
        }
    }

    @Override // com.govee.kt.ui.device.base.AbsKitchenWasteItem, com.govee.kt.ui.device.IDeviceItem
    protected void J() {
        super.J();
        P(true);
    }

    @Override // com.govee.kt.ui.device.base.AbsKitchenWasteItem
    protected final void O(@NotNull Context context, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        IModel iModelL = L();
        AbsModelKitchenWaste absModelKitchenWaste = iModelL instanceof AbsModelKitchenWaste ? (AbsModelKitchenWaste) iModelL : null;
        if (absModelKitchenWaste != null) {
            absModelKitchenWaste.u0(context, z2);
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
        AbsModelKitchenWaste absModelKitchenWaste = iModelL instanceof AbsModelKitchenWaste ? (AbsModelKitchenWaste) iModelL : null;
        if (absModelKitchenWaste == null) {
            return;
        }
        absModelKitchenWaste.I(z2);
        P(false);
    }

    @Override // com.govee.kt.ui.device.IBleItem
    public void btInRange() {
        IModel iModelL = L();
        AbsModelKitchenWaste absModelKitchenWaste = iModelL instanceof AbsModelKitchenWaste ? (AbsModelKitchenWaste) iModelL : null;
        if (absModelKitchenWaste != null) {
            absModelKitchenWaste.F(System.currentTimeMillis());
            P(false);
        }
    }

    @Override // com.govee.kt.ui.device.IBleItem
    public void btUnable() {
        IModel iModelL = L();
        AbsModelKitchenWaste absModelKitchenWaste = iModelL instanceof AbsModelKitchenWaste ? (AbsModelKitchenWaste) iModelL : null;
        if (absModelKitchenWaste != null) {
            absModelKitchenWaste.F(0L);
        }
    }

    @Override // com.govee.kt.ui.device.IIotOnline
    public final void checkIotOnline() {
        IModel iModelL = L();
        AbsModelKitchenWaste absModelKitchenWaste = iModelL instanceof AbsModelKitchenWaste ? (AbsModelKitchenWaste) iModelL : null;
        if (absModelKitchenWaste != null) {
            absModelKitchenWaste.checkIotOnline();
        }
    }

    @Override // com.govee.kt.ui.device.IDeviceItem
    public final int f() {
        return 3;
    }

    @Override // com.govee.kt.ui.device.IIotItem
    public void netUnable() {
        IModel iModelL = L();
        AbsModelKitchenWaste absModelKitchenWaste = iModelL instanceof AbsModelKitchenWaste ? (AbsModelKitchenWaste) iModelL : null;
        if (absModelKitchenWaste != null) {
            absModelKitchenWaste.r0(0L);
            absModelKitchenWaste.q0(0L);
        }
    }

    @Override // com.govee.kt.ui.device.IIotItem
    public boolean parseIotMsgV0(@NotNull IotMsg msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        IModel iModelL = L();
        AbsModelKitchenWaste absModelKitchenWaste = iModelL instanceof AbsModelKitchenWaste ? (AbsModelKitchenWaste) iModelL : null;
        if (absModelKitchenWaste == null) {
            return false;
        }
        if (!Intrinsics.areEqual(j().getKey(), msg.sku + "_" + msg.device)) {
            return false;
        }
        absModelKitchenWaste.r0(System.currentTimeMillis());
        absModelKitchenWaste.g0(msg);
        P(false);
        return true;
    }

    @Override // com.govee.kt.ui.device.IIotItem
    public boolean parseIotMsgV1(@NotNull IotMsgV1 msg, @NotNull String jsonStr) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        IModel iModelL = L();
        AbsModelKitchenWaste absModelKitchenWaste = iModelL instanceof AbsModelKitchenWaste ? (AbsModelKitchenWaste) iModelL : null;
        if (absModelKitchenWaste == null) {
            return false;
        }
        if (!Intrinsics.areEqual(j().getKey(), msg.sku + "_" + msg.device)) {
            return false;
        }
        absModelKitchenWaste.r0(System.currentTimeMillis());
        absModelKitchenWaste.h0(msg, jsonStr);
        P(false);
        return true;
    }

    @Override // com.govee.kt.ui.device.IIotItem
    public boolean parseIotMsgV2(@NotNull IotMsgV2 msg, @NotNull String jsonStr) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        IModel iModelL = L();
        AbsModelKitchenWaste absModelKitchenWaste = iModelL instanceof AbsModelKitchenWaste ? (AbsModelKitchenWaste) iModelL : null;
        if (absModelKitchenWaste == null) {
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
            absModelKitchenWaste.G(protocolBeProtocol);
        }
        absModelKitchenWaste.r0(System.currentTimeMillis());
        absModelKitchenWaste.i0(msg, jsonStr);
        P(false);
        return true;
    }

    @Override // com.govee.kt.ui.device.IIotOnline
    public final void quickIotOnlineCheck() {
        IModel iModelL = L();
        AbsModelKitchenWaste absModelKitchenWaste = iModelL instanceof AbsModelKitchenWaste ? (AbsModelKitchenWaste) iModelL : null;
        if (absModelKitchenWaste != null) {
            absModelKitchenWaste.quickIotOnlineCheck();
        }
    }

    @Override // com.govee.kt.ui.device.IIotOnline
    public final void stopIotTimer4Status() {
        IModel iModelL = L();
        AbsModelKitchenWaste absModelKitchenWaste = iModelL instanceof AbsModelKitchenWaste ? (AbsModelKitchenWaste) iModelL : null;
        if (absModelKitchenWaste != null) {
            absModelKitchenWaste.stopIotTimer4Status();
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