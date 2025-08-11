package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsControllerEvent;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class TimerGroupDeleteEvent extends AbsControllerEvent {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final Companion f78613i = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    private int f78614g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f78615h;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new TimerGroupDeleteEvent(false, z2, b3, b5));
        }

        @JvmStatic
        public final void b(boolean z2, byte b3, byte b5, int i2, boolean z5) {
            EventBus eventBus = EventBus.getDefault();
            TimerGroupDeleteEvent timerGroupDeleteEvent = new TimerGroupDeleteEvent(z2, true, b3, b5);
            timerGroupDeleteEvent.k(z5);
            timerGroupDeleteEvent.j(i2);
            eventBus.n(timerGroupDeleteEvent);
        }

        private Companion() {
        }
    }

    public TimerGroupDeleteEvent(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f78613i.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendWriteResult(boolean z2, byte b3, byte b5, int i2, boolean z5) {
        f78613i.b(z2, b3, b5, i2, z5);
    }

    public final int h() {
        return this.f78614g;
    }

    public final boolean i() {
        return this.f78615h;
    }

    public final void j(int i2) {
        this.f78614g = i2;
    }

    public final void k(boolean z2) {
        this.f78615h = z2;
    }
}