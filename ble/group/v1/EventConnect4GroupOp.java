package com.govee.ble.group.v1;

import org.greenrobot.eventbus.EventBus;

/* loaded from: classes10.dex */
public class EventConnect4GroupOp {

    /* renamed from: a, reason: collision with root package name */
    public String f80130a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f80131b;

    private EventConnect4GroupOp() {
    }

    public static void sendEventConnect4GroupOp(String str, boolean z2) {
        EventConnect4GroupOp eventConnect4GroupOp = new EventConnect4GroupOp();
        eventConnect4GroupOp.f80130a = str;
        eventConnect4GroupOp.f80131b = z2;
        EventBus.getDefault().n(eventConnect4GroupOp);
    }
}