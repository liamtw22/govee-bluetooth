package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsControllerEvent;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class SensorTempUnitEvent extends AbsControllerEvent {

    /* renamed from: h, reason: collision with root package name */
    @NotNull
    public static final Companion f78587h = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    private boolean f78588g;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new SensorTempUnitEvent(false, z2, b3, b5));
        }

        @JvmStatic
        public final void b(boolean z2, byte b3, byte b5, boolean z5) {
            EventBus eventBus = EventBus.getDefault();
            SensorTempUnitEvent sensorTempUnitEvent = new SensorTempUnitEvent(true, z2, b3, b5);
            sensorTempUnitEvent.i(z5);
            eventBus.n(sensorTempUnitEvent);
        }

        @JvmStatic
        public final void c(boolean z2, byte b3, byte b5, boolean z5) {
            EventBus eventBus = EventBus.getDefault();
            SensorTempUnitEvent sensorTempUnitEvent = new SensorTempUnitEvent(z2, true, b3, b5);
            sensorTempUnitEvent.i(z5);
            eventBus.n(sensorTempUnitEvent);
        }

        private Companion() {
        }
    }

    public SensorTempUnitEvent(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f78587h.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendSuc(boolean z2, byte b3, byte b5, boolean z5) {
        f78587h.b(z2, b3, b5, z5);
    }

    @JvmStatic
    public static final void sendWriteResult(boolean z2, byte b3, byte b5, boolean z5) {
        f78587h.c(z2, b3, b5, z5);
    }

    public final boolean h() {
        return this.f78588g;
    }

    public final void i(boolean z2) {
        this.f78588g = z2;
    }
}