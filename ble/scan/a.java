package com.govee.ble.scan;

import android.bluetooth.BluetoothDevice;
import kotlin.jvm.functions.Function0;

/* loaded from: classes10.dex */
public final /* synthetic */ class a implements Function0 {

    /* renamed from: c */
    public final /* synthetic */ BluetoothDevice f80259c;

    public /* synthetic */ a(BluetoothDevice bluetoothDevice) {
        device = bluetoothDevice;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return BleScanCallbackImp21.a(device);
    }
}