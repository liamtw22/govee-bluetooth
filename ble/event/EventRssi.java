package com.govee.ble.event;

import com.ihoment.base2app.KeepNoProguard;
import org.greenrobot.eventbus.EventBus;

@KeepNoProguard
/* loaded from: classes10.dex */
public class EventRssi {
    public int rssi;

    private EventRssi(int i2) {
        this.rssi = i2;
    }

    public static void sendEventRssi(int i2) {
        EventBus.getDefault().n(new EventRssi(i2));
    }
}