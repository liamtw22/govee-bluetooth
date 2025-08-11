package com.govee.ble.event;

import org.greenrobot.eventbus.EventBus;

/* loaded from: classes10.dex */
public class EventCheckStartScan {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f80081a;

    private EventCheckStartScan(boolean z2) {
        this.f80081a = z2;
    }

    public static void sendEventCheckStartScan(boolean z2) {
        EventBus.getDefault().n(new EventCheckStartScan(z2));
    }

    public boolean a() {
        return this.f80081a;
    }
}