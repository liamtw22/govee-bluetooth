package com.govee.ble.group;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.os.Handler;
import android.os.Looper;
import com.govee.ble.connect.IBleConnect;
import com.govee.ble.group.event.BTGroupGattConnectEvent;
import com.ihoment.base2app.BaseApplication;
import com.ihoment.base2app.infra.LogInfra;

/* loaded from: classes10.dex */
public class BleGroupConnectImp implements IBleConnect {
    private static final String f = "BleGroupConnectImp";

    /* renamed from: a, reason: collision with root package name */
    private final long f80091a;

    /* renamed from: b, reason: collision with root package name */
    private BluetoothGatt f80092b;

    /* renamed from: c, reason: collision with root package name */
    private final String f80093c;

    /* renamed from: d, reason: collision with root package name */
    private final Handler f80094d = new Handler(Looper.getMainLooper());

    /* renamed from: e, reason: collision with root package name */
    private final Runnable f80095e = new Runnable() { // from class: com.govee.ble.group.a
        @Override // java.lang.Runnable
        public final void run() {
            this.f80111c.b();
        }
    };

    public BleGroupConnectImp(long j2, String str) {
        this.f80091a = j2;
        this.f80093c = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        LogInfra.Log.i(f, "BleGroupConnectImp connect timeout");
        f();
    }

    private void c() {
        this.f80094d.removeCallbacks(this.f80095e);
        this.f80094d.postDelayed(this.f80095e, this.f80091a);
    }

    private void d() {
        this.f80094d.removeCallbacks(this.f80095e);
    }

    private synchronized void e() {
        d();
        BluetoothGatt bluetoothGatt = this.f80092b;
        if (bluetoothGatt != null) {
            try {
                bluetoothGatt.disconnect();
            } catch (Exception unused) {
            }
            try {
                this.f80092b.close();
            } catch (Exception unused2) {
            }
            this.f80092b = null;
        }
    }

    private void f() {
        e();
        BTGroupGattConnectEvent.sendBTGattConnectEvent(this.f80092b, BTGroupGattConnectEvent.Type.disconnect, this.f80093c);
    }

    @Override // com.govee.ble.connect.IBleConnect
    public boolean connectBle(BluetoothDevice bluetoothDevice, BluetoothGattCallback bluetoothGattCallback) {
        return connectBle(false, bluetoothDevice, bluetoothGattCallback);
    }

    @Override // com.govee.ble.connect.IBleConnect
    public void connectFail() {
        e();
    }

    @Override // com.govee.ble.connect.IBleConnect
    public void connectSuc() {
        d();
    }

    @Override // com.govee.ble.connect.IBleConnect
    public void disconnectBle() {
        e();
    }

    @Override // com.govee.ble.connect.IBleConnect
    public BluetoothGatt getBluetoothGatt() {
        return this.f80092b;
    }

    @Override // com.govee.ble.connect.IBleConnect
    public boolean connectBle(boolean z2, BluetoothDevice bluetoothDevice, BluetoothGattCallback bluetoothGattCallback) {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(f, "connectBle() auto = " + z2);
        }
        if (this.f80092b != null) {
            if (LogInfra.openLog()) {
                LogInfra.Log.e(f, "已存在待连接中的设备");
            }
            return true;
        }
        try {
            BluetoothGatt bluetoothGattConnectGatt = bluetoothDevice.connectGatt(BaseApplication.getContext(), z2, bluetoothGattCallback, 2);
            if (bluetoothGattConnectGatt == null) {
                LogInfra.Log.e(f, "构建BluetoothGatt失败");
                return false;
            }
            this.f80092b = bluetoothGattConnectGatt;
            c();
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }
}