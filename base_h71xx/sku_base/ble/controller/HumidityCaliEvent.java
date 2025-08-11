package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsControllerEvent;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class HumidityCaliEvent extends AbsControllerEvent {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final Companion f78562i = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    private boolean f78563g;

    /* renamed from: h, reason: collision with root package name */
    private int f78564h;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new HumidityCaliEvent(false, z2, b3, b5));
        }

        @JvmStatic
        public final void b(boolean z2, byte b3, byte b5, boolean z5, int i2) {
            EventBus eventBus = EventBus.getDefault();
            HumidityCaliEvent humidityCaliEvent = new HumidityCaliEvent(true, z2, b3, b5);
            humidityCaliEvent.j(z5);
            humidityCaliEvent.k(i2);
            eventBus.n(humidityCaliEvent);
        }

        @JvmStatic
        public final void c(boolean z2, byte b3, byte b5, boolean z5, int i2) {
            EventBus eventBus = EventBus.getDefault();
            HumidityCaliEvent humidityCaliEvent = new HumidityCaliEvent(z2, true, b3, b5);
            humidityCaliEvent.j(z5);
            humidityCaliEvent.k(i2);
            eventBus.n(humidityCaliEvent);
        }

        private Companion() {
        }
    }

    public HumidityCaliEvent(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f78562i.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendSuc(boolean z2, byte b3, byte b5, boolean z5, int i2) {
        f78562i.b(z2, b3, b5, z5, i2);
    }

    @JvmStatic
    public static final void sendWriteResult(boolean z2, byte b3, byte b5, boolean z5, int i2) {
        f78562i.c(z2, b3, b5, z5, i2);
    }

    public final int h() {
        return this.f78564h;
    }

    public final boolean i() {
        return this.f78563g;
    }

    public final void j(boolean z2) {
        this.f78563g = z2;
    }

    public final void k(int i2) {
        this.f78564h = i2;
    }
}