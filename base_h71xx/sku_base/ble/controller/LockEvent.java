package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsControllerEvent;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class LockEvent extends AbsControllerEvent {

    /* renamed from: h, reason: collision with root package name */
    @NotNull
    public static final Companion f78574h = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    private boolean f78575g;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new LockEvent(false, z2, b3, b5));
        }

        @JvmStatic
        public final void b(boolean z2, byte b3, byte b5, boolean z5) {
            EventBus eventBus = EventBus.getDefault();
            LockEvent lockEvent = new LockEvent(true, z2, b3, b5);
            lockEvent.i(z5);
            eventBus.n(lockEvent);
        }

        @JvmStatic
        public final void c(boolean z2, byte b3, byte b5, boolean z5) {
            EventBus eventBus = EventBus.getDefault();
            LockEvent lockEvent = new LockEvent(z2, true, b3, b5);
            lockEvent.i(z5);
            eventBus.n(lockEvent);
        }

        private Companion() {
        }
    }

    public LockEvent(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f78574h.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendSuc(boolean z2, byte b3, byte b5, boolean z5) {
        f78574h.b(z2, b3, b5, z5);
    }

    @JvmStatic
    public static final void sendWriteResult(boolean z2, byte b3, byte b5, boolean z5) {
        f78574h.c(z2, b3, b5, z5);
    }

    public final boolean h() {
        return this.f78575g;
    }

    public final void i(boolean z2) {
        this.f78575g = z2;
    }
}