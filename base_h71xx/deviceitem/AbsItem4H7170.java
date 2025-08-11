package com.govee.base_h71xx.deviceitem;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.view.View;
import androidx.annotation.WorkerThread;
import com.govee.base2home.R;
import com.govee.base2home.iot.protype.v0.IotMsg;
import com.govee.base2home.iot.protype.v1.IotMsgV1;
import com.govee.base2home.iot.protype.v2.IotMsgV2;
import com.govee.base2home.main.AbsDevice;
import com.govee.base2home.main.ble.BleBroadcastController;
import com.govee.base2home.main.ble.EventBleBroadcast;
import com.govee.base2home.main.choose.DeviceFilter;
import com.govee.base2home.pact.GoodsType;
import com.govee.base2home.pact.Protocol;
import com.govee.base2home.qa.QaSkipEvent;
import com.govee.kt.ui.device.DevicesOp;
import com.govee.kt.ui.device.Event4ItemUi;
import com.govee.kt.ui.device.IBleItem;
import com.govee.kt.ui.device.IDeviceItem;
import com.govee.kt.ui.device.IIotItem;
import com.govee.kt.ui.device.IItem;
import com.govee.kt.ui.device.base.BleExt;
import com.govee.kt.ui.device.base.IModel;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Item.kt\ncom/govee/base_h71xx/deviceitem/AbsItem4H7170\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,643:1\n1#2:644\n63#3,4:645\n63#3,4:649\n63#3,4:653\n63#3,4:657\n*S KotlinDebug\n*F\n+ 1 Item.kt\ncom/govee/base_h71xx/deviceitem/AbsItem4H7170\n*L\n503#1:645,4\n508#1:649,4\n519#1:653,4\n558#1:657,4\n*E\n"})
/* loaded from: classes9.dex */
public abstract class AbsItem4H7170 extends IDeviceItem implements IIotItem, IBleItem {
    private final String X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsItem4H7170(@NotNull AbsDevice device) {
        super(device);
        Intrinsics.checkNotNullParameter(device, "device");
        this.X = getClass().getSimpleName();
        G(P(device));
        Q(device);
    }

    @WorkerThread
    private final void L(boolean z2) {
        IItem iItemL = l();
        IItemUi4 iItemUi4 = iItemL instanceof IItemUi4 ? (IItemUi4) iItemL : null;
        if (iItemUi4 == null) {
            return;
        }
        IModel iModelM = M();
        IModeUi4 iModeUi4 = iModelM instanceof IModeUi4 ? (IModeUi4) iModelM : null;
        if (iModeUi4 == null) {
            return;
        }
        boolean zUiChangeResult = iModeUi4.uiChangeResult(iItemUi4);
        if (z2 || !zUiChangeResult) {
            return;
        }
        Event4ItemUi.Companion companion = Event4ItemUi.f119189c;
        String key = j().getKey();
        Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
        Event4ItemUi.Companion.sendEvent$default(companion, key, false, 2, null);
    }

    private final boolean O(String str, BluetoothDevice bluetoothDevice) {
        BleExt bleExtO;
        if (!Intrinsics.areEqual(j().getSku(), str)) {
            return false;
        }
        IModel iModelM = M();
        AbsModel4H7170 absModel4H7170 = iModelM instanceof AbsModel4H7170 ? (AbsModel4H7170) iModelM : null;
        if (absModel4H7170 == null || (bleExtO = absModel4H7170.O()) == null) {
            return false;
        }
        return bleExtO.isSame(bluetoothDevice);
    }

    private final void Q(AbsDevice absDevice) {
        BleExt bleExtO;
        IModel iModelM = M();
        AbsModel4H7170 absModel4H7170 = iModelM instanceof AbsModel4H7170 ? (AbsModel4H7170) iModelM : null;
        if (absModel4H7170 == null || (bleExtO = absModel4H7170.O()) == null) {
            return;
        }
        String address = bleExtO.getAddress();
        if (address == null || address.length() == 0) {
            BleBroadcastController.getInstance().O(absDevice.getSku(), bleExtO.getBleName());
        } else {
            BleBroadcastController.getInstance().M(absDevice.getSku(), bleExtO.getAddress(), false);
        }
        DeviceFilter.f33271e.b(absDevice.getSku(), bleExtO.getAddress(), bleExtO.getBleName());
    }

    public static /* synthetic */ void getTAG$annotations() {
    }

    @Override // com.govee.kt.ui.device.IDeviceItem
    @WorkerThread
    public boolean A(@NotNull EventBleBroadcast event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String strD = event.d();
        BluetoothDevice bluetoothDeviceA = event.a();
        Intrinsics.checkNotNull(strD);
        Intrinsics.checkNotNull(bluetoothDeviceA);
        if (!O(strD, bluetoothDeviceA)) {
            return false;
        }
        IModel iModelM = M();
        AbsModel4H7170 absModel4H7170 = iModelM instanceof AbsModel4H7170 ? (AbsModel4H7170) iModelM : null;
        if (absModel4H7170 == null) {
            return false;
        }
        byte[] bArrC = event.c();
        if (bArrC != null) {
            absModel4H7170.y(bArrC);
            absModel4H7170.z(bArrC);
            absModel4H7170.x(bArrC);
        }
        absModel4H7170.H(bluetoothDeviceA);
        absModel4H7170.F(System.currentTimeMillis());
        L(false);
        return true;
    }

    @Override // com.govee.kt.ui.device.IDeviceItem
    public void B(boolean z2) {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.X;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(TAG, "removed() sku = " + j().getSku() + " ; device = " + j().getDevice());
        }
        IModel iModelM = M();
        AbsModel4H7170 absModel4H7170 = iModelM instanceof AbsModel4H7170 ? (AbsModel4H7170) iModelM : null;
        if (absModel4H7170 != null) {
            BleExt bleExtO = absModel4H7170.O();
            String address = bleExtO != null ? bleExtO.getAddress() : null;
            BleExt bleExtO2 = absModel4H7170.O();
            String bleName = bleExtO2 != null ? bleExtO2.getBleName() : null;
            BleBroadcastController.getInstance().W(address);
            BleBroadcastController.getInstance().X(bleName);
            DeviceFilter.f33271e.f(absModel4H7170.i().getSku(), address, bleName);
        }
    }

    @Override // com.govee.kt.ui.device.IDeviceItem
    protected void J() {
        l().syncDevice(j());
        M().syncDevice(j());
        L(true);
    }

    @NotNull
    public final IModel M() {
        DevicesOp devicesOp = DevicesOp.f119170a;
        IModel iModelU = devicesOp.u(j());
        if (iModelU != null) {
            return iModelU;
        }
        IModel iModelU2 = u();
        devicesOp.v(j(), iModelU2);
        return iModelU2;
    }

    public final String N() {
        return this.X;
    }

    @NotNull
    public IItem P(@NotNull AbsDevice device) {
        Intrinsics.checkNotNullParameter(device, "device");
        Item4 item4 = new Item4();
        item4.syncDevice(device);
        return item4;
    }

    @Override // com.govee.kt.ui.device.IDeviceItem
    public final void b(boolean z2) {
        IModel iModelM = M();
        AbsModel4H7170 absModel4H7170 = iModelM instanceof AbsModel4H7170 ? (AbsModel4H7170) iModelM : null;
        if (absModel4H7170 == null) {
            return;
        }
        absModel4H7170.I(z2);
        L(false);
    }

    @Override // com.govee.kt.ui.device.IBleItem
    public void btInRange() {
        IModel iModelM = M();
        AbsModel4H7170 absModel4H7170 = iModelM instanceof AbsModel4H7170 ? (AbsModel4H7170) iModelM : null;
        if (absModel4H7170 != null) {
            absModel4H7170.F(System.currentTimeMillis());
            L(false);
        }
    }

    @Override // com.govee.kt.ui.device.IBleItem
    public void btUnable() {
        IModel iModelM = M();
        AbsModel4H7170 absModel4H7170 = iModelM instanceof AbsModel4H7170 ? (AbsModel4H7170) iModelM : null;
        if (absModel4H7170 != null) {
            absModel4H7170.F(0L);
        }
    }

    @Override // com.govee.kt.ui.device.IIotOnline
    public final void checkIotOnline() {
        IModel iModelM = M();
        AbsModel4H7170 absModel4H7170 = iModelM instanceof AbsModel4H7170 ? (AbsModel4H7170) iModelM : null;
        if (absModel4H7170 != null) {
            absModel4H7170.checkIotOnline();
        }
    }

    @Override // com.govee.kt.ui.device.IDeviceItem
    public final int f() {
        return 3;
    }

    @Override // com.govee.kt.ui.device.IIotItem
    public void netUnable() {
        IModel iModelM = M();
        AbsModel4H7170 absModel4H7170 = iModelM instanceof AbsModel4H7170 ? (AbsModel4H7170) iModelM : null;
        if (absModel4H7170 != null) {
            absModel4H7170.c0(0L);
            absModel4H7170.b0(0L);
        }
    }

    @Override // com.govee.kt.ui.device.IItemOp
    public final void onChildViewClick(@NotNull View v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.X;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(TAG, "onChildViewClick() ");
        }
        if (v2.getId() == R.id.ivQa) {
            QaSkipEvent.sendQaSkipEvent(j().getKey());
        }
    }

    @Override // com.govee.kt.ui.device.IItemOp
    public final void onItemClick(@NotNull View v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.X;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(TAG, "onItemClick() ");
        }
        IModel iModelM = M();
        Context context = v2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        iModelM.itemClickOp(context);
    }

    @Override // com.govee.kt.ui.device.IIotItem
    public boolean parseIotMsgV0(@NotNull IotMsg msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        IModel iModelM = M();
        AbsModel4H7170 absModel4H7170 = iModelM instanceof AbsModel4H7170 ? (AbsModel4H7170) iModelM : null;
        if (absModel4H7170 == null) {
            return false;
        }
        if (!Intrinsics.areEqual(j().getKey(), msg.sku + "_" + msg.device)) {
            return false;
        }
        absModel4H7170.c0(System.currentTimeMillis());
        absModel4H7170.U(msg);
        L(false);
        return true;
    }

    @Override // com.govee.kt.ui.device.IIotItem
    public boolean parseIotMsgV1(@NotNull IotMsgV1 msg, @NotNull String jsonStr) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        IModel iModelM = M();
        AbsModel4H7170 absModel4H7170 = iModelM instanceof AbsModel4H7170 ? (AbsModel4H7170) iModelM : null;
        if (absModel4H7170 == null) {
            return false;
        }
        if (!Intrinsics.areEqual(j().getKey(), msg.sku + "_" + msg.device)) {
            return false;
        }
        absModel4H7170.c0(System.currentTimeMillis());
        absModel4H7170.V(msg);
        L(false);
        return true;
    }

    @Override // com.govee.kt.ui.device.IIotItem
    public boolean parseIotMsgV2(@NotNull IotMsgV2 msg, @NotNull String jsonStr) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        IModel iModelM = M();
        AbsModel4H7170 absModel4H7170 = iModelM instanceof AbsModel4H7170 ? (AbsModel4H7170) iModelM : null;
        if (absModel4H7170 == null) {
            return false;
        }
        String str = msg.sku + "_" + msg.device;
        if (!Intrinsics.areEqual(j().getKey(), str)) {
            return false;
        }
        Protocol protocolBeProtocol = GoodsType.beProtocol(msg.pactType, msg.pactCode);
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.X;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(TAG, "parseIotMsgV2() key = " + str + " ; protocol.key = " + protocolBeProtocol.d());
        }
        absModel4H7170.G(protocolBeProtocol);
        absModel4H7170.c0(System.currentTimeMillis());
        absModel4H7170.W(msg, jsonStr);
        L(false);
        return true;
    }

    @Override // com.govee.kt.ui.device.IIotOnline
    public final void quickIotOnlineCheck() {
        IModel iModelM = M();
        AbsModel4H7170 absModel4H7170 = iModelM instanceof AbsModel4H7170 ? (AbsModel4H7170) iModelM : null;
        if (absModel4H7170 != null) {
            absModel4H7170.quickIotOnlineCheck();
        }
    }

    @Override // com.govee.kt.ui.device.IIotOnline
    public final void stopIotTimer4Status() {
        IModel iModelM = M();
        AbsModel4H7170 absModel4H7170 = iModelM instanceof AbsModel4H7170 ? (AbsModel4H7170) iModelM : null;
        if (absModel4H7170 != null) {
            absModel4H7170.stopIotTimer4Status();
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