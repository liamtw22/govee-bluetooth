package com.govee.ble.group.v1;

import android.bluetooth.BluetoothGatt;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes10.dex */
public class EventGroupConnectV1 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f80137a;

    /* renamed from: b, reason: collision with root package name */
    public BluetoothGatt f80138b;

    public static void sendEventGroupConnectV1(BluetoothGatt bluetoothGatt, boolean z2) {
        EventGroupConnectV1 eventGroupConnectV1 = new EventGroupConnectV1();
        eventGroupConnectV1.f80137a = z2;
        eventGroupConnectV1.f80138b = bluetoothGatt;
        EventBus.getDefault().n(eventGroupConnectV1);
    }
}