package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsControllerEvent;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class ThermometerCaliEvent extends AbsControllerEvent {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public static final Companion f78605g = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new ThermometerCaliEvent(false, z2, b3, b5));
        }

        @JvmStatic
        public final void b(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new ThermometerCaliEvent(z2, true, b3, b5));
        }

        private Companion() {
        }
    }

    public ThermometerCaliEvent(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f78605g.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendWriteResult(boolean z2, byte b3, byte b5) {
        f78605g.b(z2, b3, b5);
    }
}