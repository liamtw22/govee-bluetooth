package com.govee.ble.comm;

import android.bluetooth.BluetoothGatt;
import java.util.UUID;

/* loaded from: classes10.dex */
public interface IBleComm {
    void disconnect();

    boolean sendMsg(BluetoothGatt bluetoothGatt, UUID uuid, UUID uuid2, byte[] bArr);
}