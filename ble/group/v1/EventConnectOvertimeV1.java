package com.govee.ble.group.v1;

import org.greenrobot.eventbus.EventBus;

/* loaded from: classes10.dex */
class EventConnectOvertimeV1 {

    /* renamed from: a, reason: collision with root package name */
    public String f80132a;

    private EventConnectOvertimeV1() {
    }

    public static void sendEventConnectOvertimeV1(String str) {
        EventConnectOvertimeV1 eventConnectOvertimeV1 = new EventConnectOvertimeV1();
        eventConnectOvertimeV1.f80132a = str;
        EventBus.getDefault().n(eventConnectOvertimeV1);
    }
}