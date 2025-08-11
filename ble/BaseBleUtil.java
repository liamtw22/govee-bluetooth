package com.govee.ble;

import android.bluetooth.BluetoothGatt;

/* loaded from: classes10.dex */
public final class BaseBleUtil {
    private BaseBleUtil() {
    }

    public static String bytesToHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        for (byte b3 : bArr) {
            sb.append("0x");
            String hexString = Integer.toHexString(b3 & 255);
            if (hexString.length() < 2) {
                sb.append(0);
            }
            sb.append(hexString);
            sb.append(" ");
        }
        return sb.toString();
    }

    public static void closeGatt(BluetoothGatt bluetoothGatt) {
        if (bluetoothGatt != null) {
            try {
                bluetoothGatt.disconnect();
            } catch (Exception unused) {
            }
            try {
                bluetoothGatt.close();
            } catch (Exception unused2) {
            }
        }
    }

    public static int getUnsignedByte(byte b3) {
        return b3 & 255;
    }
}