package com.govee.ble.group.v1;

import android.bluetooth.BluetoothGatt;
import java.util.UUID;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes10.dex */
public class EventGroupCommResultV1 {

    /* renamed from: a, reason: collision with root package name */
    public BluetoothGatt f80133a;

    /* renamed from: b, reason: collision with root package name */
    public UUID f80134b;

    /* renamed from: c, reason: collision with root package name */
    public UUID f80135c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f80136d;

    private EventGroupCommResultV1(BluetoothGatt bluetoothGatt, UUID uuid, UUID uuid2, byte[] bArr) {
        this.f80133a = bluetoothGatt;
        this.f80134b = uuid;
        this.f80135c = uuid2;
        this.f80136d = bArr;
    }

    public static void sendEventGroupCommResultV1(BluetoothGatt bluetoothGatt, UUID uuid, UUID uuid2, byte[] bArr) {
        EventBus.getDefault().n(new EventGroupCommResultV1(bluetoothGatt, uuid, uuid2, bArr));
    }
}