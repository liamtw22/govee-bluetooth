package com.govee.ble.event;

import org.greenrobot.eventbus.EventBus;

/* loaded from: classes10.dex */
public class EventBleBroadcastListenerTrigger {

    /* renamed from: a, reason: collision with root package name */
    private final TriggerType f80072a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f80073b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f80074c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f80075d = false;

    public enum TriggerType {
        open,
        close
    }

    private EventBleBroadcastListenerTrigger(TriggerType triggerType) {
        this.f80072a = triggerType;
    }

    public static void sendEvent4EnforceStartScan() {
        EventBleBroadcastListenerTrigger eventBleBroadcastListenerTrigger = new EventBleBroadcastListenerTrigger(TriggerType.open);
        eventBleBroadcastListenerTrigger.f80073b = true;
        EventBus.getDefault().n(eventBleBroadcastListenerTrigger);
    }

    public static void sendEvent4NewDetailRetryScan() {
        EventBleBroadcastListenerTrigger eventBleBroadcastListenerTrigger = new EventBleBroadcastListenerTrigger(TriggerType.open);
        eventBleBroadcastListenerTrigger.f80074c = true;
        EventBus.getDefault().n(eventBleBroadcastListenerTrigger);
    }

    public static void sendEvent4immediateStartScan(boolean z2) {
        EventBleBroadcastListenerTrigger eventBleBroadcastListenerTrigger = new EventBleBroadcastListenerTrigger(z2 ? TriggerType.open : TriggerType.close);
        eventBleBroadcastListenerTrigger.f80075d = true;
        EventBus.getDefault().n(eventBleBroadcastListenerTrigger);
    }

    public static void sendEventBleBroadcastListenerTrigger(boolean z2) {
        EventBus.getDefault().n(new EventBleBroadcastListenerTrigger(z2 ? TriggerType.open : TriggerType.close));
    }

    public TriggerType a() {
        return this.f80072a;
    }

    public boolean b() {
        return this.f80073b;
    }

    public boolean c() {
        return this.f80075d;
    }

    public boolean d() {
        return this.f80074c;
    }
}