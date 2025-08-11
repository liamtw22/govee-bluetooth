package com.govee.ble.group.event;

import com.ihoment.base2app.KeepNoProguard;
import org.greenrobot.eventbus.EventBus;

@KeepNoProguard
/* loaded from: classes10.dex */
public class EventBleGroupRssi {
    public String mac;
    public int rssi;

    private EventBleGroupRssi(int i2, String str) {
        this.rssi = i2;
        this.mac = str;
    }

    public static void sendEventRssi(int i2, String str) {
        EventBus.getDefault().n(new EventBleGroupRssi(i2, str));
    }
}