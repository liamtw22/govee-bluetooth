package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsControllerEvent;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class LightUVCEvent extends AbsControllerEvent {

    /* renamed from: h, reason: collision with root package name */
    @NotNull
    public static final Companion f78572h = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    private boolean f78573g;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new LightUVCEvent(false, z2, b3, b5));
        }

        @JvmStatic
        public final void b(boolean z2, byte b3, byte b5, int i2) {
            EventBus eventBus = EventBus.getDefault();
            LightUVCEvent lightUVCEvent = new LightUVCEvent(true, z2, b3, b5);
            lightUVCEvent.i(i2 == BleProtocolConstants.f77953a.Z());
            eventBus.n(lightUVCEvent);
        }

        @JvmStatic
        public final void c(boolean z2, byte b3, byte b5, int i2) {
            EventBus eventBus = EventBus.getDefault();
            LightUVCEvent lightUVCEvent = new LightUVCEvent(z2, true, b3, b5);
            lightUVCEvent.i(i2 == BleProtocolConstants.f77953a.Z());
            eventBus.n(lightUVCEvent);
        }

        private Companion() {
        }
    }

    public LightUVCEvent(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f78572h.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendSuc(boolean z2, byte b3, byte b5, int i2) {
        f78572h.b(z2, b3, b5, i2);
    }

    @JvmStatic
    public static final void sendWriteResult(boolean z2, byte b3, byte b5, int i2) {
        f78572h.c(z2, b3, b5, i2);
    }

    public final boolean h() {
        return this.f78573g;
    }

    public final void i(boolean z2) {
        this.f78573g = z2;
    }
}