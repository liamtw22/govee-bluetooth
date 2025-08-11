package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsControllerEvent;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class RewuEvent extends AbsControllerEvent {

    /* renamed from: h, reason: collision with root package name */
    @NotNull
    public static final Companion f78585h = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    private boolean f78586g;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new RewuEvent(false, z2, b3, b5));
        }

        @JvmStatic
        public final void b(boolean z2, byte b3, byte b5, boolean z5) {
            EventBus eventBus = EventBus.getDefault();
            RewuEvent rewuEvent = new RewuEvent(true, z2, b3, b5);
            rewuEvent.i(z5);
            eventBus.n(rewuEvent);
        }

        @JvmStatic
        public final void c(boolean z2, byte b3, byte b5, boolean z5) {
            EventBus eventBus = EventBus.getDefault();
            RewuEvent rewuEvent = new RewuEvent(z2, true, b3, b5);
            rewuEvent.i(z5);
            eventBus.n(rewuEvent);
        }

        private Companion() {
        }
    }

    public RewuEvent(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f78585h.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendSuc(boolean z2, byte b3, byte b5, boolean z5) {
        f78585h.b(z2, b3, b5, z5);
    }

    @JvmStatic
    public static final void sendWriteResult(boolean z2, byte b3, byte b5, boolean z5) {
        f78585h.c(z2, b3, b5, z5);
    }

    public final boolean h() {
        return this.f78586g;
    }

    public final void i(boolean z2) {
        this.f78586g = z2;
    }
}