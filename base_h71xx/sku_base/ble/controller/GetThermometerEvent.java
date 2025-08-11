package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsControllerEvent;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class GetThermometerEvent extends AbsControllerEvent {

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public static final Companion f78557j = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    private int f78558g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f78559h;

    /* renamed from: i, reason: collision with root package name */
    private int f78560i;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new GetThermometerEvent(false, z2, b3, b5));
        }

        @JvmStatic
        public final void b(boolean z2, byte b3, byte b5, int i2, boolean z5, int i3) {
            EventBus eventBus = EventBus.getDefault();
            GetThermometerEvent getThermometerEvent = new GetThermometerEvent(true, z2, b3, b5);
            getThermometerEvent.k(z5);
            getThermometerEvent.m(i2);
            getThermometerEvent.l(i3);
            eventBus.n(getThermometerEvent);
        }

        private Companion() {
        }
    }

    public GetThermometerEvent(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f78557j.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendSuc(boolean z2, byte b3, byte b5, int i2, boolean z5, int i3) {
        f78557j.b(z2, b3, b5, i2, z5, i3);
    }

    public final int h() {
        return this.f78560i;
    }

    public final int i() {
        return this.f78558g;
    }

    public final boolean j() {
        return this.f78559h;
    }

    public final void k(boolean z2) {
        this.f78559h = z2;
    }

    public final void l(int i2) {
        this.f78560i = i2;
    }

    public final void m(int i2) {
        this.f78558g = i2;
    }
}