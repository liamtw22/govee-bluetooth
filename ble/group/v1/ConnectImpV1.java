package com.govee.ble.group.v1;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.govee.ble.BaseBleUtil;
import com.govee.ble.connect.IBleConnect;
import com.ihoment.base2app.BaseApplication;
import com.ihoment.base2app.infra.LogInfra;

/* loaded from: classes10.dex */
class ConnectImpV1 implements IBleConnect {

    /* renamed from: e, reason: collision with root package name */
    private static final String f80124e = "ConnectImpV1";
    private static final int f = 100;

    /* renamed from: a, reason: collision with root package name */
    private long f80125a;

    /* renamed from: b, reason: collision with root package name */
    private BluetoothGatt f80126b;

    /* renamed from: c, reason: collision with root package name */
    private String f80127c;

    /* renamed from: d, reason: collision with root package name */
    private Handler f80128d = new Handler(Looper.getMainLooper()) { // from class: com.govee.ble.group.v1.ConnectImpV1.1
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            if (message.what == 100) {
                ConnectImpV1.this.d();
            }
        }
    };

    public ConnectImpV1(long j2) {
        this.f80125a = j2;
    }

    private synchronized void b() {
        e();
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80124e, "connectOvertime() bleAddress = " + this.f80127c);
        }
        b();
        EventConnectOvertimeV1.sendEventConnectOvertimeV1(this.f80127c);
    }

    private void e() {
        this.f80128d.removeMessages(100);
    }

    public synchronized void c() {
        BaseBleUtil.closeGatt(this.f80126b);
        this.f80126b = null;
    }

    @Override // com.govee.ble.connect.IBleConnect
    public boolean connectBle(BluetoothDevice bluetoothDevice, BluetoothGattCallback bluetoothGattCallback) {
        return connectBle(false, bluetoothDevice, bluetoothGattCallback);
    }

    @Override // com.govee.ble.connect.IBleConnect
    public void connectFail() {
        b();
    }

    @Override // com.govee.ble.connect.IBleConnect
    public void connectSuc() {
        e();
    }

    @Override // com.govee.ble.connect.IBleConnect
    public void disconnectBle() {
        b();
    }

    public void f(long j2) {
        this.f80125a = j2;
    }

    @Override // com.govee.ble.connect.IBleConnect
    public BluetoothGatt getBluetoothGatt() {
        return this.f80126b;
    }

    @Override // com.govee.ble.connect.IBleConnect
    public boolean connectBle(boolean z2, BluetoothDevice bluetoothDevice, BluetoothGattCallback bluetoothGattCallback) {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80124e, "connectBle() auto = " + z2);
        }
        if (this.f80126b != null) {
            if (LogInfra.openLog()) {
                LogInfra.Log.i(f80124e, "connectBle() 已触发连接操作");
            }
            return true;
        }
        try {
            BluetoothGatt bluetoothGattConnectGatt = bluetoothDevice.connectGatt(BaseApplication.getContext(), z2, bluetoothGattCallback, 2);
            if (bluetoothGattConnectGatt == null) {
                return false;
            }
            this.f80127c = bluetoothDevice.getAddress();
            this.f80126b = bluetoothGattConnectGatt;
            this.f80128d.removeMessages(100);
            this.f80128d.sendEmptyMessageDelayed(100, this.f80125a);
            return true;
        } catch (Exception e2) {
            if (LogInfra.openLog()) {
                LogInfra.Log.w(f80124e, "connectBle()", e2);
            }
            return false;
        }
    }
}