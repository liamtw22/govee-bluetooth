package com.govee.ble.group.event;

import com.ihoment.base2app.KeepNoProguard;
import org.greenrobot.eventbus.EventBus;

@KeepNoProguard
/* loaded from: classes10.dex */
public class EventBleGroupAutoDisconnect {
    private EventBleGroupAutoDisconnect() {
    }

    public static void sendEventAutoDisconnect() {
        EventBus.getDefault().n(new EventBleGroupAutoDisconnect());
    }
}