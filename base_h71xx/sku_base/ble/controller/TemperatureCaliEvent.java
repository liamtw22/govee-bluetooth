package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsControllerEvent;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class TemperatureCaliEvent extends AbsControllerEvent {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final Companion f78601i = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    private boolean f78602g;

    /* renamed from: h, reason: collision with root package name */
    private int f78603h;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new TemperatureCaliEvent(false, z2, b3, b5));
        }

        @JvmStatic
        public final void b(boolean z2, byte b3, byte b5, boolean z5, int i2) {
            EventBus eventBus = EventBus.getDefault();
            TemperatureCaliEvent temperatureCaliEvent = new TemperatureCaliEvent(true, z2, b3, b5);
            temperatureCaliEvent.j(z5);
            temperatureCaliEvent.k(i2);
            eventBus.n(temperatureCaliEvent);
        }

        @JvmStatic
        public final void c(boolean z2, byte b3, byte b5, boolean z5, int i2) {
            EventBus eventBus = EventBus.getDefault();
            TemperatureCaliEvent temperatureCaliEvent = new TemperatureCaliEvent(z2, true, b3, b5);
            temperatureCaliEvent.j(z5);
            temperatureCaliEvent.k(i2);
            eventBus.n(temperatureCaliEvent);
        }

        private Companion() {
        }
    }

    public TemperatureCaliEvent(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f78601i.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendSuc(boolean z2, byte b3, byte b5, boolean z5, int i2) {
        f78601i.b(z2, b3, b5, z5, i2);
    }

    @JvmStatic
    public static final void sendWriteResult(boolean z2, byte b3, byte b5, boolean z5, int i2) {
        f78601i.c(z2, b3, b5, z5, i2);
    }

    public final int h() {
        return this.f78603h;
    }

    public final boolean i() {
        return this.f78602g;
    }

    public final void j(boolean z2) {
        this.f78602g = z2;
    }

    public final void k(int i2) {
        this.f78603h = i2;
    }
}