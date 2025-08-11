package com.govee.ble.event;

import android.bluetooth.BluetoothDevice;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes10.dex */
public class ScanEvent {

    /* renamed from: a, reason: collision with root package name */
    private final BluetoothDevice f80084a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f80085b;

    /* renamed from: c, reason: collision with root package name */
    private final int f80086c;

    /* renamed from: d, reason: collision with root package name */
    private long f80087d;

    public ScanEvent(BluetoothDevice bluetoothDevice, byte[] bArr, int i2) {
        this.f80084a = bluetoothDevice;
        this.f80085b = bArr;
        this.f80086c = i2;
    }

    public static void sendScanEvent(BluetoothDevice bluetoothDevice, byte[] bArr, int i2) {
        EventBus.getDefault().n(new ScanEvent(bluetoothDevice, bArr, i2));
    }

    public BluetoothDevice a() {
        return this.f80084a;
    }

    public int b() {
        return this.f80086c;
    }

    public byte[] c() {
        return this.f80085b;
    }

    public long d() {
        return this.f80087d;
    }

    public void e(long j2) {
        this.f80087d = j2;
    }
}