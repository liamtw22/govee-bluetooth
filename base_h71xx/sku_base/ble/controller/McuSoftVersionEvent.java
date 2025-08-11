package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsControllerEvent;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class McuSoftVersionEvent extends AbsControllerEvent {

    /* renamed from: h, reason: collision with root package name */
    @NotNull
    public static final Companion f78578h = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private String f78579g;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new McuSoftVersionEvent(false, z2, b3, b5));
        }

        @JvmStatic
        public final void b(boolean z2, byte b3, byte b5, @NotNull String version) {
            Intrinsics.checkNotNullParameter(version, "version");
            EventBus eventBus = EventBus.getDefault();
            McuSoftVersionEvent mcuSoftVersionEvent = new McuSoftVersionEvent(true, z2, b3, b5);
            mcuSoftVersionEvent.i(version);
            eventBus.n(mcuSoftVersionEvent);
        }

        private Companion() {
        }
    }

    public McuSoftVersionEvent(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
        this.f78579g = "";
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f78578h.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendSuc(boolean z2, byte b3, byte b5, @NotNull String str) {
        f78578h.b(z2, b3, b5, str);
    }

    @NotNull
    public final String h() {
        return this.f78579g;
    }

    public final void i(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f78579g = str;
    }
}