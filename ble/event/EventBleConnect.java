package com.govee.ble.event;

import org.greenrobot.eventbus.EventBus;

/* loaded from: classes10.dex */
public class EventBleConnect {

    /* renamed from: a, reason: collision with root package name */
    private final Type f80077a;

    /* renamed from: b, reason: collision with root package name */
    private String f80078b;

    /* renamed from: c, reason: collision with root package name */
    private int f80079c;

    public enum Type {
        ble_connect_fail,
        ble_connect_suc
    }

    public EventBleConnect(Type type) {
        this.f80077a = type;
    }

    public static void sendEventBleConnect(Type type, String str, int i2) {
        EventBleConnect eventBleConnect = new EventBleConnect(type);
        eventBleConnect.f80078b = str;
        eventBleConnect.f80079c = i2;
        EventBus.getDefault().n(eventBleConnect);
    }

    public boolean a() {
        return Type.ble_connect_suc.equals(this.f80077a);
    }

    public String b() {
        return this.f80078b;
    }

    public int c() {
        return this.f80079c;
    }
}