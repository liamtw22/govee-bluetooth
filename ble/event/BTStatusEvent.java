package com.govee.ble.event;

import org.greenrobot.eventbus.EventBus;

/* loaded from: classes10.dex */
public class BTStatusEvent {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f80071a;

    private BTStatusEvent(boolean z2) {
        this.f80071a = z2;
    }

    public static void sendBTStatusEvent(boolean z2) {
        EventBus.getDefault().n(new BTStatusEvent(z2));
    }

    public boolean a() {
        return this.f80071a;
    }
}