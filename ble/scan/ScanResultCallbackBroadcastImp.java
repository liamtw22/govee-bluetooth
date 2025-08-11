package com.govee.ble.scan;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.HandlerThread;
import com.ihoment.base2app.util.CaughtRunnable;

/* loaded from: classes10.dex */
public abstract class ScanResultCallbackBroadcastImp implements ScanResultCallback {

    /* renamed from: a, reason: collision with root package name */
    private final Handler f80246a;

    /* renamed from: b, reason: collision with root package name */
    private final HandlerThread f80247b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f80248c;

    private class BroadcastParseRunnable extends CaughtRunnable {

        /* renamed from: c, reason: collision with root package name */
        long f80249c;

        /* renamed from: d, reason: collision with root package name */
        BluetoothDevice f80250d;
        byte[] f;

        /* renamed from: g, reason: collision with root package name */
        int f80251g;

        BroadcastParseRunnable(long j2, BluetoothDevice bluetoothDevice, byte[] bArr, int i2) {
            this.f80249c = j2;
            this.f80250d = bluetoothDevice;
            this.f = bArr;
            this.f80251g = i2;
        }

        @Override // com.ihoment.base2app.util.CaughtRunnable
        public void runSafe() {
            ScanResultCallbackBroadcastImp.this.d(this.f80249c, this.f80250d, this.f, this.f80251g);
        }
    }

    public ScanResultCallbackBroadcastImp() {
        HandlerThread handlerThread = new HandlerThread("ScanResultCallbackBroadcastImp", 9);
        this.f80247b = handlerThread;
        handlerThread.start();
        this.f80246a = new Handler(handlerThread.getLooper());
        this.f80248c = false;
    }

    public void a() {
        this.f80248c = false;
        this.f80246a.removeCallbacksAndMessages(null);
        this.f80247b.quit();
    }

    public synchronized void b() {
        this.f80246a.removeCallbacksAndMessages(null);
        this.f80248c = true;
    }

    public synchronized void c() {
        this.f80248c = false;
        this.f80246a.removeCallbacksAndMessages(null);
    }

    protected abstract void d(long j2, BluetoothDevice bluetoothDevice, byte[] bArr, int i2);

    @Override // com.govee.ble.scan.ScanResultCallback
    public void onResult(BluetoothDevice bluetoothDevice, byte[] bArr, int i2) {
        HandlerThread handlerThread;
        if (this.f80248c && (handlerThread = this.f80247b) != null && handlerThread.isAlive()) {
            this.f80246a.post(new BroadcastParseRunnable(System.currentTimeMillis(), bluetoothDevice, bArr, i2));
        }
    }
}