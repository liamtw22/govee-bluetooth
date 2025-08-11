package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsControllerEvent;
import com.govee.base_h71xx.sku_base.adjust.component.bean.LightRgbData;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class LightRgbEvent extends AbsControllerEvent {

    /* renamed from: h, reason: collision with root package name */
    @NotNull
    public static final Companion f78570h = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private LightRgbData f78571g;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new LightRgbEvent(false, z2, b3, b5));
        }

        @JvmStatic
        public final void b(boolean z2, byte b3, byte b5, @NotNull LightRgbData lightRgbData) {
            Intrinsics.checkNotNullParameter(lightRgbData, "lightRgbData");
            EventBus eventBus = EventBus.getDefault();
            LightRgbEvent lightRgbEvent = new LightRgbEvent(true, z2, b3, b5);
            lightRgbEvent.i(lightRgbData);
            eventBus.n(lightRgbEvent);
        }

        @JvmStatic
        public final void c(boolean z2, byte b3, byte b5, @NotNull LightRgbData lightRgbData) {
            Intrinsics.checkNotNullParameter(lightRgbData, "lightRgbData");
            EventBus eventBus = EventBus.getDefault();
            LightRgbEvent lightRgbEvent = new LightRgbEvent(z2, true, b3, b5);
            lightRgbEvent.i(lightRgbData);
            eventBus.n(lightRgbEvent);
        }

        private Companion() {
        }
    }

    public LightRgbEvent(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
        this.f78571g = new LightRgbData(false, 0, 0, false, 15, null);
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f78570h.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendSuc(boolean z2, byte b3, byte b5, @NotNull LightRgbData lightRgbData) {
        f78570h.b(z2, b3, b5, lightRgbData);
    }

    @JvmStatic
    public static final void sendWriteResult(boolean z2, byte b3, byte b5, @NotNull LightRgbData lightRgbData) {
        f78570h.c(z2, b3, b5, lightRgbData);
    }

    @NotNull
    public final LightRgbData h() {
        return this.f78571g;
    }

    public final void i(@NotNull LightRgbData lightRgbData) {
        Intrinsics.checkNotNullParameter(lightRgbData, "<set-?>");
        this.f78571g = lightRgbData;
    }
}