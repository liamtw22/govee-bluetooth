package com.govee.ble.scan;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.HandlerThread;
import com.govee.ble.event.ScanEvent;

/* loaded from: classes10.dex */
public class ScanResultCallbackFoundImp implements ScanResultCallback {

    /* renamed from: a, reason: collision with root package name */
    private final Handler f80253a;

    /* renamed from: b, reason: collision with root package name */
    private final HandlerThread f80254b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f80255c = false;

    /* renamed from: d, reason: collision with root package name */
    private final ResultCallback f80256d;

    private static class FoundDeviceRunnable implements Runnable {

        /* renamed from: c, reason: collision with root package name */
        BluetoothDevice f80257c;

        /* renamed from: d, reason: collision with root package name */
        byte[] f80258d;
        int f;

        @Override // java.lang.Runnable
        public void run() {
            ScanEvent.sendScanEvent(this.f80257c, this.f80258d, this.f);
        }

        private FoundDeviceRunnable(BluetoothDevice bluetoothDevice, byte[] bArr, int i2) {
            this.f80257c = bluetoothDevice;
            this.f80258d = bArr;
            this.f = i2;
        }
    }

    public interface ResultCallback {
        void hadScan();
    }

    ScanResultCallbackFoundImp(HandlerThread handlerThread, ResultCallback resultCallback) {
        this.f80254b = handlerThread;
        this.f80256d = resultCallback;
        this.f80253a = new Handler(handlerThread.getLooper());
    }

    public void a() {
        this.f80255c = false;
        this.f80253a.removeCallbacksAndMessages(null);
    }

    synchronized void b() {
        this.f80253a.removeCallbacksAndMessages(null);
        this.f80255c = true;
    }

    synchronized void c() {
        this.f80255c = false;
        this.f80253a.removeCallbacksAndMessages(null);
    }

    @Override // com.govee.ble.scan.ScanResultCallback
    public void onResult(BluetoothDevice bluetoothDevice, byte[] bArr, int i2) {
        ResultCallback resultCallback = this.f80256d;
        if (resultCallback != null) {
            resultCallback.hadScan();
        }
        if (this.f80255c && this.f80254b.isAlive()) {
            this.f80253a.post(new FoundDeviceRunnable(bluetoothDevice, bArr, i2));
        }
    }
}