package com.govee.ble.connect;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.os.Handler;
import android.os.Looper;
import com.govee.ble.event.BTGattConnectEvent;
import com.ihoment.base2app.BaseApplication;
import com.ihoment.base2app.infra.LogInfra;

/* loaded from: classes10.dex */
public class BleConnectImp implements IBleConnect {

    /* renamed from: e, reason: collision with root package name */
    private static final String f80061e = "BleConnectImp";

    /* renamed from: a, reason: collision with root package name */
    private long f80062a;

    /* renamed from: b, reason: collision with root package name */
    private BluetoothGatt f80063b;

    /* renamed from: c, reason: collision with root package name */
    private Handler f80064c = new Handler(Looper.getMainLooper());

    /* renamed from: d, reason: collision with root package name */
    private Runnable f80065d = new Runnable() { // from class: l0.a
        @Override // java.lang.Runnable
        public final void run() {
            this.f143648c.e();
        }
    };

    public BleConnectImp(long j2) {
        this.f80062a = j2;
    }

    private void b() {
        this.f80064c.removeCallbacks(this.f80065d);
        this.f80064c.postDelayed(this.f80065d, this.f80062a);
    }

    private void c() {
        this.f80064c.removeCallbacks(this.f80065d);
    }

    private synchronized void d() {
        BluetoothGatt bluetoothGatt = this.f80063b;
        if (bluetoothGatt != null) {
            try {
                bluetoothGatt.disconnect();
            } catch (Exception unused) {
            }
            try {
                this.f80063b.close();
            } catch (Exception unused2) {
            }
            this.f80063b = null;
        }
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        d();
        BTGattConnectEvent.sendBTGattConnectEvent(this.f80063b, BTGattConnectEvent.Type.disconnectAuto, 0);
    }

    @Override // com.govee.ble.connect.IBleConnect
    public boolean connectBle(BluetoothDevice bluetoothDevice, BluetoothGattCallback bluetoothGattCallback) {
        return connectBle(false, bluetoothDevice, bluetoothGattCallback);
    }

    @Override // com.govee.ble.connect.IBleConnect
    public void connectFail() {
        d();
    }

    @Override // com.govee.ble.connect.IBleConnect
    public void connectSuc() {
        c();
    }

    @Override // com.govee.ble.connect.IBleConnect
    public void disconnectBle() {
        d();
    }

    @Override // com.govee.ble.connect.IBleConnect
    public BluetoothGatt getBluetoothGatt() {
        return this.f80063b;
    }

    @Override // com.govee.ble.connect.IBleConnect
    public boolean connectBle(boolean z2, BluetoothDevice bluetoothDevice, BluetoothGattCallback bluetoothGattCallback) {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f80061e, "connectBle() auto = " + z2);
        }
        if (this.f80063b != null) {
            if (LogInfra.openLog()) {
                LogInfra.Log.e(f80061e, "已存在待连接中的设备");
            }
            return true;
        }
        try {
            BluetoothGatt bluetoothGattConnectGatt = bluetoothDevice.connectGatt(BaseApplication.getContext(), z2, bluetoothGattCallback, 2);
            if (bluetoothGattConnectGatt == null) {
                return false;
            }
            this.f80063b = bluetoothGattConnectGatt;
            b();
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }
}