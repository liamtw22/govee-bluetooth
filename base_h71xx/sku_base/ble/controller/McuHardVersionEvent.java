package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsControllerEvent;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class McuHardVersionEvent extends AbsControllerEvent {

    /* renamed from: h, reason: collision with root package name */
    @NotNull
    public static final Companion f78576h = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private String f78577g;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new McuHardVersionEvent(false, z2, b3, b5));
        }

        @JvmStatic
        public final void b(boolean z2, byte b3, byte b5, @NotNull String version) {
            Intrinsics.checkNotNullParameter(version, "version");
            EventBus eventBus = EventBus.getDefault();
            McuHardVersionEvent mcuHardVersionEvent = new McuHardVersionEvent(true, z2, b3, b5);
            mcuHardVersionEvent.i(version);
            eventBus.n(mcuHardVersionEvent);
        }

        private Companion() {
        }
    }

    public McuHardVersionEvent(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
        this.f78577g = "";
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f78576h.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendSuc(boolean z2, byte b3, byte b5, @NotNull String str) {
        f78576h.b(z2, b3, b5, str);
    }

    @NotNull
    public final String h() {
        return this.f78577g;
    }

    public final void i(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f78577g = str;
    }
}