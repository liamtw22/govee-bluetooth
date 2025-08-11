package com.govee.ble.group.v1;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import androidx.annotation.Nullable;
import com.govee.ble.BaseBleUtil;
import com.govee.ble.IBleWriteCharacteristicResultCallback;
import com.govee.ble.IRegister4WriteCallback;
import com.govee.ble.IRequestMtuSizeResultCallBack;
import com.govee.ble.comm.SendCommandObserve;
import com.govee.encryp.ble.EncryptionBluetoothGattCallback;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import java.util.UUID;

/* loaded from: classes10.dex */
public class GroupGattCallbackV1 extends EncryptionBluetoothGattCallback implements IRegister4WriteCallback {

    /* renamed from: i, reason: collision with root package name */
    private static final String f80160i = "Connect_GroupGattCallbackV1";

    /* renamed from: b, reason: collision with root package name */
    private BLEConnectResultCallback<BLEMessage> f80161b;

    /* renamed from: c, reason: collision with root package name */
    private BLEConnectResultCallback<BLEMessage> f80162c;

    /* renamed from: d, reason: collision with root package name */
    private IBleWriteCharacteristicResultCallback f80163d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f80164e = false;
    private int f = 23;

    /* renamed from: g, reason: collision with root package name */
    private boolean f80165g = true;

    /* renamed from: h, reason: collision with root package name */
    private IRequestMtuSizeResultCallBack f80166h = null;

    public interface BLEConnectResultCallback<T> {
        void result(T t2);
    }

    public static class BLEMessage {

        /* renamed from: a, reason: collision with root package name */
        private UUID f80167a;

        /* renamed from: b, reason: collision with root package name */
        private UUID f80168b;

        /* renamed from: c, reason: collision with root package name */
        private byte[] f80169c;

        /* renamed from: d, reason: collision with root package name */
        private BluetoothGatt f80170d;

        public BLEMessage(UUID uuid, UUID uuid2, byte[] bArr, BluetoothGatt bluetoothGatt) {
            this.f80167a = uuid;
            this.f80168b = uuid2;
            this.f80169c = bArr;
            this.f80170d = bluetoothGatt;
        }

        public UUID a() {
            return this.f80168b;
        }

        public BluetoothGatt b() {
            return this.f80170d;
        }

        public UUID c() {
            return this.f80167a;
        }

        public byte[] d() {
            return this.f80169c;
        }

        public void e(UUID uuid) {
            this.f80168b = uuid;
        }

        public void f(BluetoothGatt bluetoothGatt) {
            this.f80170d = bluetoothGatt;
        }

        public void g(UUID uuid) {
            this.f80167a = uuid;
        }

        public void h(byte[] bArr) {
            this.f80169c = bArr;
        }
    }

    @Override // com.govee.encryp.ble.EncryptionBluetoothGattCallback
    public void b(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        super.b(bluetoothGatt, bluetoothGattCharacteristic);
        UUID uuid = bluetoothGattCharacteristic.getService().getUuid();
        UUID uuid2 = bluetoothGattCharacteristic.getUuid();
        byte[] value = bluetoothGattCharacteristic.getValue();
        EventGroupCommResultV1.sendEventGroupCommResultV1(bluetoothGatt, uuid, uuid2, value);
        LogInfra.Log.i(f80160i, "onCharacteristicChanged,address = " + bluetoothGatt.getDevice().getAddress() + ",value = " + BaseBleUtil.bytesToHexString(value));
        BLEMessage bLEMessage = new BLEMessage(uuid, uuid2, value, bluetoothGatt);
        BLEConnectResultCallback<BLEMessage> bLEConnectResultCallback = this.f80161b;
        if (bLEConnectResultCallback != null) {
            bLEConnectResultCallback.result(bLEMessage);
        }
        BLEConnectResultCallback<BLEMessage> bLEConnectResultCallback2 = this.f80162c;
        if (bLEConnectResultCallback2 != null) {
            bLEConnectResultCallback2.result(bLEMessage);
        }
    }

    @Override // com.govee.encryp.ble.EncryptionBluetoothGattCallback
    public void d(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i2) {
        super.d(bluetoothGatt, bluetoothGattCharacteristic, bArr, i2);
        LogInfra.Log.i(f80160i, "onCharacteristicWrite,address = " + bluetoothGatt.getDevice().getAddress() + ",value = " + BaseBleUtil.bytesToHexString(bArr) + ",status = " + i2);
        SendCommandObserve.getInstance().f(bluetoothGatt.getDevice().getAddress(), true);
        IBleWriteCharacteristicResultCallback iBleWriteCharacteristicResultCallback = this.f80163d;
        if (iBleWriteCharacteristicResultCallback != null) {
            iBleWriteCharacteristicResultCallback.onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, bArr, i2);
        }
    }

    @Override // com.govee.encryp.ble.EncryptionBluetoothGattCallback
    public void e(BluetoothGatt bluetoothGatt, int i2, int i3) {
        super.e(bluetoothGatt, i2, i3);
        boolean z2 = i2 == 0;
        if (LogInfra.openLog()) {
            LogInfra.Log.w(f80160i, "onConnectionStateChange()--> status = " + i2 + " ;newState = " + i3 + " ;isOperationSuc = " + z2);
        }
        if (!z2) {
            g(bluetoothGatt);
            EventGroupConnectV1.sendEventGroupConnectV1(bluetoothGatt, false);
            return;
        }
        if (2 != i3) {
            if (i3 == 0) {
                g(bluetoothGatt);
                EventGroupConnectV1.sendEventGroupConnectV1(bluetoothGatt, false);
                return;
            }
            return;
        }
        if (this.f80164e) {
            SafeLog.i(f80160i, "--------------需要申请MTU size = " + this.f);
            if (bluetoothGatt.requestMtu(this.f)) {
                return;
            }
        }
        boolean zDiscoverServices = bluetoothGatt.discoverServices();
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80160i, "STATE_CONNECTED ; discoverServices = " + zDiscoverServices);
        }
        if (zDiscoverServices) {
            return;
        }
        g(bluetoothGatt);
        EventGroupConnectV1.sendEventGroupConnectV1(bluetoothGatt, false);
    }

    @Override // com.govee.encryp.ble.EncryptionBluetoothGattCallback
    public void f(BluetoothGatt bluetoothGatt, int i2) {
        super.f(bluetoothGatt, i2);
        boolean z2 = i2 == 0;
        if (LogInfra.openLog()) {
            LogInfra.Log.w(f80160i, "onServicesDiscovered()--> status = " + i2 + " ; isOperationSuc = " + z2);
        }
        if (z2) {
            EventGroupConnectV1.sendEventGroupConnectV1(bluetoothGatt, true);
        } else {
            g(bluetoothGatt);
            EventGroupConnectV1.sendEventGroupConnectV1(bluetoothGatt, false);
        }
    }

    @Override // com.govee.encryp.ble.EncryptionBluetoothGattCallback
    public void g(BluetoothGatt bluetoothGatt) {
        super.g(bluetoothGatt);
        this.f80165g = true;
        this.f80163d = null;
    }

    public BLEConnectResultCallback<BLEMessage> i() {
        return this.f80161b;
    }

    public boolean j() {
        return this.f80165g;
    }

    public void k(BLEConnectResultCallback<BLEMessage> bLEConnectResultCallback) {
        this.f80161b = bLEConnectResultCallback;
    }

    public void l(BLEConnectResultCallback<BLEMessage> bLEConnectResultCallback) {
        this.f80162c = bLEConnectResultCallback;
    }

    public void m(boolean z2, int i2, IRequestMtuSizeResultCallBack iRequestMtuSizeResultCallBack) {
        this.f80164e = z2;
        this.f = Math.max(23, i2);
        this.f80165g = true;
        this.f80166h = iRequestMtuSizeResultCallBack;
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onMtuChanged(BluetoothGatt bluetoothGatt, int i2, int i3) {
        IRequestMtuSizeResultCallBack iRequestMtuSizeResultCallBack;
        super.onMtuChanged(bluetoothGatt, i2, i3);
        SafeLog.i(f80160i, "--------------申请到MTU大小：" + i2);
        SafeLog.i(f80160i, "--------------申请MTU statue：" + i3);
        if (this.f80164e && i3 == 0 && j()) {
            this.f80165g = false;
            SafeLog.i(f80160i, "--------------REQUEST_MTU_SUCCESS：gatt.discoverServices");
            boolean zDiscoverServices = bluetoothGatt.discoverServices();
            SafeLog.i(f80160i, "STATE_CONNECTED ; discoverServices = " + zDiscoverServices);
            if (!zDiscoverServices) {
                g(bluetoothGatt);
                EventGroupConnectV1.sendEventGroupConnectV1(bluetoothGatt, false);
            }
            if (!zDiscoverServices || (iRequestMtuSizeResultCallBack = this.f80166h) == null) {
                return;
            }
            iRequestMtuSizeResultCallBack.onMtuChanged(i2, i3);
        }
    }

    @Override // com.govee.ble.IRegister4WriteCallback
    public void setWriteCallback(@Nullable IBleWriteCharacteristicResultCallback iBleWriteCharacteristicResultCallback) {
        this.f80163d = iBleWriteCharacteristicResultCallback;
    }
}