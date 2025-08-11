package com.govee.ble.group.event;

import android.bluetooth.BluetoothGatt;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes10.dex */
public class BTGroupGattConnectEvent {

    /* renamed from: a, reason: collision with root package name */
    private final BluetoothGatt f80119a;

    /* renamed from: b, reason: collision with root package name */
    private final Type f80120b;

    /* renamed from: c, reason: collision with root package name */
    public String f80121c;

    public enum Type {
        operationFail,
        disconnect,
        connectedSuc,
        discoverServiceFail,
        disconnectAuto
    }

    private BTGroupGattConnectEvent(BluetoothGatt bluetoothGatt, Type type, String str) {
        this.f80119a = bluetoothGatt;
        this.f80120b = type;
        this.f80121c = str;
    }

    public static void manualSendBTGattDisconnectEvent(String str) {
        sendBTGattConnectEvent(null, Type.disconnectAuto, str);
    }

    public static void sendBTGattConnectEvent(BluetoothGatt bluetoothGatt, Type type, String str) {
        EventBus.getDefault().n(new BTGroupGattConnectEvent(bluetoothGatt, type, str));
    }

    public BluetoothGatt a() {
        return this.f80119a;
    }

    public Type b() {
        return this.f80120b;
    }

    public boolean c() {
        return this.f80119a == null && Type.disconnectAuto.equals(this.f80120b);
    }
}