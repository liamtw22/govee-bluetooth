package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsControllerEvent;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class TimerCountEvent extends AbsControllerEvent {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final Companion f78607i = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    private int f78608g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f78609h;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void sendSuc$default(Companion companion, boolean z2, byte b3, byte b5, int i2, boolean z5, int i3, Object obj) {
            if ((i3 & 16) != 0) {
                z5 = false;
            }
            companion.b(z2, b3, b5, i2, z5);
        }

        @JvmStatic
        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new TimerCountEvent(false, z2, b3, b5));
        }

        @JvmStatic
        public final void b(boolean z2, byte b3, byte b5, int i2, boolean z5) {
            EventBus eventBus = EventBus.getDefault();
            TimerCountEvent timerCountEvent = new TimerCountEvent(true, z2, b3, b5);
            timerCountEvent.j(i2);
            timerCountEvent.k(z5);
            eventBus.n(timerCountEvent);
        }

        @JvmStatic
        public final void c(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new TimerCountEvent(z2, true, b3, b5));
        }

        private Companion() {
        }
    }

    public TimerCountEvent(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f78607i.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendSuc(boolean z2, byte b3, byte b5, int i2, boolean z5) {
        f78607i.b(z2, b3, b5, i2, z5);
    }

    @JvmStatic
    public static final void sendWriteResult(boolean z2, byte b3, byte b5) {
        f78607i.c(z2, b3, b5);
    }

    public final int h() {
        return this.f78608g;
    }

    public final boolean i() {
        return this.f78609h;
    }

    public final void j(int i2) {
        this.f78608g = i2;
    }

    public final void k(boolean z2) {
        this.f78609h = z2;
    }
}