package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsControllerEvent;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class TempHumCaliCtlerEvent extends AbsControllerEvent {

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public static final Companion f78596j = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    private boolean f78597g;

    /* renamed from: h, reason: collision with root package name */
    private int f78598h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f78599i;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new TempHumCaliCtlerEvent(false, z2, b3, b5));
        }

        @JvmStatic
        public final void b(boolean z2, byte b3, byte b5, boolean z5, boolean z6, int i2) {
            EventBus eventBus = EventBus.getDefault();
            TempHumCaliCtlerEvent tempHumCaliCtlerEvent = new TempHumCaliCtlerEvent(true, z2, b3, b5);
            tempHumCaliCtlerEvent.k(z6);
            tempHumCaliCtlerEvent.l(z5);
            tempHumCaliCtlerEvent.m(i2);
            eventBus.n(tempHumCaliCtlerEvent);
        }

        @JvmStatic
        public final void c(boolean z2, byte b3, byte b5, boolean z5, boolean z6, int i2) {
            EventBus eventBus = EventBus.getDefault();
            TempHumCaliCtlerEvent tempHumCaliCtlerEvent = new TempHumCaliCtlerEvent(z2, true, b3, b5);
            tempHumCaliCtlerEvent.l(z5);
            tempHumCaliCtlerEvent.k(z6);
            tempHumCaliCtlerEvent.m(i2);
            eventBus.n(tempHumCaliCtlerEvent);
        }

        private Companion() {
        }
    }

    public TempHumCaliCtlerEvent(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
        this.f78599i = true;
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f78596j.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendSuc(boolean z2, byte b3, byte b5, boolean z5, boolean z6, int i2) {
        f78596j.b(z2, b3, b5, z5, z6, i2);
    }

    @JvmStatic
    public static final void sendWriteResult(boolean z2, byte b3, byte b5, boolean z5, boolean z6, int i2) {
        f78596j.c(z2, b3, b5, z5, z6, i2);
    }

    public final boolean h() {
        return this.f78599i;
    }

    public final int i() {
        return this.f78598h;
    }

    public final boolean j() {
        return this.f78597g;
    }

    public final void k(boolean z2) {
        this.f78599i = z2;
    }

    public final void l(boolean z2) {
        this.f78597g = z2;
    }

    public final void m(int i2) {
        this.f78598h = i2;
    }
}