package com.govee.base_h71xx.sku_base.chart.readData.ble;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class EventDataOver {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Companion f78943b = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    private int f78944a;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(int i2) {
            EventDataOver eventDataOver = new EventDataOver(null);
            eventDataOver.b(i2);
            EventBus.getDefault().n(eventDataOver);
        }

        private Companion() {
        }
    }

    public /* synthetic */ EventDataOver(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final int a() {
        return this.f78944a;
    }

    public final void b(int i2) {
        this.f78944a = i2;
    }

    private EventDataOver() {
    }
}