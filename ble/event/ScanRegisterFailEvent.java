package com.govee.ble.event;

import org.greenrobot.eventbus.EventBus;

/* loaded from: classes10.dex */
public class ScanRegisterFailEvent {
    private ScanRegisterFailEvent() {
    }

    public static void sendScanRegisterFailEvent() {
        EventBus.getDefault().n(new ScanRegisterFailEvent());
    }
}