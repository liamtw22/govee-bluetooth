package com.govee.ble;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import com.govee.ble.event.BTGattConnectEvent;
import com.govee.ble.event.EventAutoDisconnect;
import com.govee.ble.event.EventRssi;
import com.govee.encryp.ble.EncryptionBluetoothGattCallback;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class AbsBluetoothGattCallback extends EncryptionBluetoothGattCallback {
    private static final int f = 19;

    /* renamed from: g, reason: collision with root package name */
    private static final String f80014g = "AbsBluetoothGattCallback";

    /* renamed from: b, reason: collision with root package name */
    private IBleWriteCharacteristicResultCallback f80015b;

    /* renamed from: c, reason: collision with root package name */
    private int f80016c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f80017d;

    /* renamed from: e, reason: collision with root package name */
    private IRequestMtuSizeResultCallBack f80018e;

    public AbsBluetoothGattCallback() {
        this.f80016c = 23;
        this.f80017d = false;
    }

    @Override // com.govee.encryp.ble.EncryptionBluetoothGattCallback
    public void b(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        super.b(bluetoothGatt, bluetoothGattCharacteristic);
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80014g, "onCharacteristicChanged()");
        }
    }

    @Override // com.govee.encryp.ble.EncryptionBluetoothGattCallback
    public void c(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i2) {
        super.c(bluetoothGatt, bluetoothGattCharacteristic, i2);
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80014g, "onCharacteristicRead() status = " + i2);
        }
    }

    @Override // com.govee.encryp.ble.EncryptionBluetoothGattCallback
    public void d(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i2) {
        super.d(bluetoothGatt, bluetoothGattCharacteristic, bArr, i2);
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80014g, "onCharacteristicWrite() status = " + i2);
            LogInfra.Log.i(f80014g, "onCharacteristicWrite() value = " + BaseBleUtil.bytesToHexString(bArr));
        }
        IBleWriteCharacteristicResultCallback iBleWriteCharacteristicResultCallback = this.f80015b;
        if (iBleWriteCharacteristicResultCallback != null) {
            iBleWriteCharacteristicResultCallback.onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, bArr, i2);
        }
    }

    @Override // com.govee.encryp.ble.EncryptionBluetoothGattCallback
    public void e(BluetoothGatt bluetoothGatt, int i2, int i3) {
        super.e(bluetoothGatt, i2, i3);
        boolean z2 = i2 == 0;
        if (LogInfra.openLog()) {
            LogInfra.Log.w(f80014g, "onConnectionStateChange()--> status = " + i2 + " ;newState = " + i3 + " ;isOperationSuc = " + z2);
        }
        if (!z2) {
            g(bluetoothGatt);
            if (i2 == 19) {
                EventAutoDisconnect.sendEventAutoDisconnect();
            }
            BTGattConnectEvent.sendBTGattConnectEvent(bluetoothGatt, BTGattConnectEvent.Type.operationFail, i2);
            return;
        }
        if (2 != i3) {
            if (i3 == 0) {
                if (LogInfra.openLog()) {
                    LogInfra.Log.i(f80014g, "STATE_DISCONNECTED");
                }
                g(bluetoothGatt);
                BTGattConnectEvent.sendBTGattConnectEvent(bluetoothGatt, BTGattConnectEvent.Type.disconnect, i2);
                return;
            }
            return;
        }
        if (j()) {
            SafeLog.i(f80014g, "--------------需要申请MTU size = " + k());
            if (bluetoothGatt.requestMtu(k())) {
                return;
            }
        }
        boolean zDiscoverServices = bluetoothGatt.discoverServices();
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80014g, "STATE_CONNECTED ; discoverServices = " + zDiscoverServices);
        }
        if (zDiscoverServices) {
            BTGattConnectEvent.sendBTGattConnectEvent(bluetoothGatt, BTGattConnectEvent.Type.discoveringService, i2);
        } else {
            g(bluetoothGatt);
            BTGattConnectEvent.sendBTGattConnectEvent(bluetoothGatt, BTGattConnectEvent.Type.discoverServiceFail, i2);
        }
    }

    @Override // com.govee.encryp.ble.EncryptionBluetoothGattCallback
    public void f(BluetoothGatt bluetoothGatt, int i2) {
        super.f(bluetoothGatt, i2);
        boolean z2 = i2 == 0;
        if (LogInfra.openLog()) {
            LogInfra.Log.w(f80014g, "onServicesDiscovered()--> status = " + i2 + " ; isOperationSuc = " + z2);
            List<BluetoothGattService> services = bluetoothGatt.getServices();
            int size = services != null ? services.size() : 0;
            LogInfra.Log.w(f80014g, "onServicesDiscovered() serviceSize = " + size);
            if (size > 0) {
                Iterator<BluetoothGattService> it2 = services.iterator();
                while (it2.hasNext()) {
                    LogInfra.Log.w(f80014g, "service.uuid = " + it2.next().getUuid());
                }
            }
        }
        BTGattConnectEvent.sendBTGattConnectEvent(bluetoothGatt, z2 ? BTGattConnectEvent.Type.connectedSuc : BTGattConnectEvent.Type.discoverServiceFail, 0);
    }

    public boolean i() {
        return true;
    }

    public boolean j() {
        return this.f80017d;
    }

    public int k() {
        return Math.max(23, this.f80016c);
    }

    public void l(IBleWriteCharacteristicResultCallback iBleWriteCharacteristicResultCallback) {
        this.f80015b = iBleWriteCharacteristicResultCallback;
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i2) {
        super.onDescriptorRead(bluetoothGatt, bluetoothGattDescriptor, i2);
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80014g, "onDescriptorRead() status = " + i2);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i2) {
        super.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i2);
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80014g, "onDescriptorWrite() status = " + i2);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onMtuChanged(BluetoothGatt bluetoothGatt, int i2, int i3) {
        super.onMtuChanged(bluetoothGatt, i2, i3);
        SafeLog.i(f80014g, "--------------申请到MTU大小：" + i2);
        SafeLog.i(f80014g, "--------------申请MTU statue：" + i3);
        SafeLog.i(f80014g, "--------------needRequestMtu：" + j());
        if (j() && i3 == 0) {
            SafeLog.i(f80014g, "--------------needDiscoveryService：" + i());
            if (i()) {
                SafeLog.i(f80014g, "--------------REQUEST_MTU_SUCCESS：gatt.discoverServices");
                boolean zDiscoverServices = bluetoothGatt.discoverServices();
                SafeLog.i(f80014g, "STATE_CONNECTED ; discoverServices = " + zDiscoverServices);
                if (zDiscoverServices) {
                    BTGattConnectEvent.sendBTGattConnectEvent(bluetoothGatt, BTGattConnectEvent.Type.discoveringService, i3);
                } else {
                    g(bluetoothGatt);
                    BTGattConnectEvent.sendBTGattConnectEvent(bluetoothGatt, BTGattConnectEvent.Type.discoverServiceFail, i3);
                }
            }
            IRequestMtuSizeResultCallBack iRequestMtuSizeResultCallBack = this.f80018e;
            if (iRequestMtuSizeResultCallBack != null) {
                iRequestMtuSizeResultCallBack.onMtuChanged(i2, i3);
            }
        }
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80014g, "onMtuChanged() mtu = " + i2 + " ; status = " + i3);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onPhyRead(BluetoothGatt bluetoothGatt, int i2, int i3, int i5) {
        super.onPhyRead(bluetoothGatt, i2, i3, i5);
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80014g, "onPhyRead() status = " + i5);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onPhyUpdate(BluetoothGatt bluetoothGatt, int i2, int i3, int i5) {
        super.onPhyUpdate(bluetoothGatt, i2, i3, i5);
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80014g, "onPhyUpdate() status = " + i5);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i2, int i3) {
        super.onReadRemoteRssi(bluetoothGatt, i2, i3);
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80014g, "onReadRemoteRssi() rssi = " + i2 + " ; status = " + i3);
        }
        EventRssi.sendEventRssi(i2);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onReliableWriteCompleted(BluetoothGatt bluetoothGatt, int i2) {
        super.onReliableWriteCompleted(bluetoothGatt, i2);
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80014g, "onReliableWriteCompleted() status = " + i2);
        }
    }

    public AbsBluetoothGattCallback(int i2, IRequestMtuSizeResultCallBack iRequestMtuSizeResultCallBack) {
        this.f80016c = i2;
        this.f80017d = true;
        this.f80018e = iRequestMtuSizeResultCallBack;
    }
}