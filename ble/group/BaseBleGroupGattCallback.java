package com.govee.ble.group;

import android.bluetooth.BluetoothGatt;
import com.govee.ble.group.event.BTGroupGattConnectEvent;
import com.govee.ble.group.event.EventBleGroupAutoDisconnect;
import com.govee.ble.group.event.EventBleGroupRssi;
import com.govee.encryp.ble.EncryptionBluetoothGattCallback;
import com.ihoment.base2app.infra.LogInfra;

/* loaded from: classes10.dex */
public class BaseBleGroupGattCallback extends EncryptionBluetoothGattCallback {

    /* renamed from: c, reason: collision with root package name */
    private static final int f80088c = 19;

    /* renamed from: d, reason: collision with root package name */
    private static final String f80089d = "BaseBleGroupGattCallback";

    /* renamed from: b, reason: collision with root package name */
    private String f80090b;

    @Override // com.govee.encryp.ble.EncryptionBluetoothGattCallback
    public void e(BluetoothGatt bluetoothGatt, int i2, int i3) {
        super.e(bluetoothGatt, i2, i3);
        boolean z2 = i2 == 0;
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80089d, "onConnectionStateChange()--> status = " + i2 + " ;newState = " + i3 + " ;isOperationSuc = " + z2 + " ; address = " + bluetoothGatt.getDevice().getAddress());
        }
        if (!z2) {
            g(bluetoothGatt);
            if (i2 == 19) {
                EventBleGroupAutoDisconnect.sendEventAutoDisconnect();
            }
            BTGroupGattConnectEvent.sendBTGattConnectEvent(bluetoothGatt, BTGroupGattConnectEvent.Type.operationFail, this.f80090b);
            return;
        }
        if (2 != i3) {
            if (i3 == 0) {
                if (LogInfra.openLog()) {
                    LogInfra.Log.i(f80089d, "STATE_DISCONNECTED");
                }
                g(bluetoothGatt);
                BTGroupGattConnectEvent.sendBTGattConnectEvent(bluetoothGatt, BTGroupGattConnectEvent.Type.disconnect, this.f80090b);
                return;
            }
            return;
        }
        if (bluetoothGatt.requestMtu(512)) {
            return;
        }
        boolean zDiscoverServices = bluetoothGatt.discoverServices();
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80089d, "STATE_CONNECTED ; discoverServices = " + zDiscoverServices);
        }
        if (zDiscoverServices) {
            return;
        }
        g(bluetoothGatt);
        BTGroupGattConnectEvent.sendBTGattConnectEvent(bluetoothGatt, BTGroupGattConnectEvent.Type.discoverServiceFail, this.f80090b);
    }

    @Override // com.govee.encryp.ble.EncryptionBluetoothGattCallback
    public void f(BluetoothGatt bluetoothGatt, int i2) {
        super.f(bluetoothGatt, i2);
        boolean z2 = i2 == 0;
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80089d, "onServicesDiscovered()--> status = " + i2 + " ; isOperationSuc = " + z2);
        }
        BTGroupGattConnectEvent.sendBTGattConnectEvent(bluetoothGatt, z2 ? BTGroupGattConnectEvent.Type.connectedSuc : BTGroupGattConnectEvent.Type.discoverServiceFail, this.f80090b);
    }

    public String i() {
        return this.f80090b;
    }

    public void j(String str) {
        this.f80090b = str;
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onMtuChanged(BluetoothGatt bluetoothGatt, int i2, int i3) {
        super.onMtuChanged(bluetoothGatt, i2, i3);
        if (i3 == 0) {
            boolean zDiscoverServices = bluetoothGatt.discoverServices();
            if (LogInfra.openLog()) {
                LogInfra.Log.i(f80089d, "onMtuChanged  mtu =" + i2 + " status= " + i3 + "  STATE_CONNECTED ; discoverServices = " + zDiscoverServices);
            }
            if (zDiscoverServices) {
                return;
            }
            g(bluetoothGatt);
            BTGroupGattConnectEvent.sendBTGattConnectEvent(bluetoothGatt, BTGroupGattConnectEvent.Type.discoverServiceFail, this.f80090b);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i2, int i3) {
        super.onReadRemoteRssi(bluetoothGatt, i2, i3);
        EventBleGroupRssi.sendEventRssi(i2, this.f80090b);
    }
}