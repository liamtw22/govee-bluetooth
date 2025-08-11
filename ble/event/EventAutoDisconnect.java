package com.govee.ble.event;

import org.greenrobot.eventbus.EventBus;

/* loaded from: classes10.dex */
public class EventAutoDisconnect {
    private EventAutoDisconnect() {
    }

    public static void sendEventAutoDisconnect() {
        EventBus.getDefault().n(new EventAutoDisconnect());
    }
}