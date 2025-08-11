package com.govee.ble.scan;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes10.dex */
public interface ScanResultCallback {
    void onResult(BluetoothDevice bluetoothDevice, byte[] bArr, int i2);
}