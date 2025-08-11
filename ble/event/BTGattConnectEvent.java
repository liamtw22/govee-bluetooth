package com.govee.ble.event;

import android.bluetooth.BluetoothGatt;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes10.dex */
public class BTGattConnectEvent {

    /* renamed from: a, reason: collision with root package name */
    private BluetoothGatt f80066a;

    /* renamed from: b, reason: collision with root package name */
    private Type f80067b;

    /* renamed from: c, reason: collision with root package name */
    private int f80068c;

    /* renamed from: d, reason: collision with root package name */
    private String f80069d;

    public enum Type {
        operationFail,
        disconnect,
        connectedSuc,
        discoverServiceFail,
        disconnectAuto,
        discoveringService
    }

    private BTGattConnectEvent(BluetoothGatt bluetoothGatt, Type type, int i2) {
        this.f80066a = bluetoothGatt;
        this.f80067b = type;
        this.f80068c = i2;
        if (bluetoothGatt == null || bluetoothGatt.getDevice() == null) {
            return;
        }
        this.f80069d = bluetoothGatt.getDevice().getAddress();
    }

    public static void manualSendBTGattDisconnectEvent(String str) {
        BTGattConnectEvent bTGattConnectEvent = new BTGattConnectEvent(null, Type.disconnectAuto, 0);
        bTGattConnectEvent.f80069d = str;
        EventBus.getDefault().n(bTGattConnectEvent);
    }

    public static void sendBTGattConnectEvent(BluetoothGatt bluetoothGatt, Type type, int i2) {
        EventBus.getDefault().n(new BTGattConnectEvent(bluetoothGatt, type, i2));
    }

    public String a() {
        return this.f80069d;
    }

    public int b() {
        return this.f80068c;
    }

    public BluetoothGatt c() {
        return this.f80066a;
    }

    public Type d() {
        return this.f80067b;
    }

    public boolean e() {
        return this.f80066a == null && Type.disconnectAuto.equals(this.f80067b);
    }
}