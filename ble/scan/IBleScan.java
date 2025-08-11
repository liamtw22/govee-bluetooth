package com.govee.ble.scan;

import android.bluetooth.BluetoothAdapter;

/* loaded from: classes10.dex */
public interface IBleScan {
    boolean startBleScan(BluetoothAdapter bluetoothAdapter, boolean z2, ScanParams scanParams);

    void stopBleScan(BluetoothAdapter bluetoothAdapter);
}