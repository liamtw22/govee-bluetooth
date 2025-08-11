package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.ble.controller.AbsControllerEvent;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class BindTemperatureEvent extends AbsControllerEvent {

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public static final Companion f78539j = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private String f78540g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f78541h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f78542i;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new BindTemperatureEvent(false, z2, b3, b5));
        }

        public final void b(@NotNull byte[] validBytes) {
            Intrinsics.checkNotNullParameter(validBytes, "validBytes");
            byte[] bArrCopyOfRange = ArraysKt.copyOfRange(validBytes, 0, 6);
            EventBus eventBus = EventBus.getDefault();
            BindTemperatureEvent bindTemperatureEvent = new BindTemperatureEvent(true, false, BleProtocolConstants.f77953a.D(), (byte) -18);
            bindTemperatureEvent.m(BleUtil.toAddressBytes(bArrCopyOfRange, false));
            bindTemperatureEvent.k(BleUtil.getSignedInt(bArrCopyOfRange, false) != 0);
            bindTemperatureEvent.l(true);
            eventBus.n(bindTemperatureEvent);
        }

        @JvmStatic
        public final void c(boolean z2, byte b3, byte b5, @NotNull String macValue, boolean z5) {
            Intrinsics.checkNotNullParameter(macValue, "macValue");
            EventBus eventBus = EventBus.getDefault();
            BindTemperatureEvent bindTemperatureEvent = new BindTemperatureEvent(true, z2, b3, b5);
            bindTemperatureEvent.k(z5);
            if (!z5) {
                macValue = "";
            }
            bindTemperatureEvent.m(macValue);
            eventBus.n(bindTemperatureEvent);
        }

        @JvmStatic
        public final void d(boolean z2, byte b3, byte b5, @NotNull String macValue) {
            Intrinsics.checkNotNullParameter(macValue, "macValue");
            EventBus eventBus = EventBus.getDefault();
            BindTemperatureEvent bindTemperatureEvent = new BindTemperatureEvent(z2, true, b3, b5);
            bindTemperatureEvent.k(z2);
            bindTemperatureEvent.m(macValue);
            eventBus.n(bindTemperatureEvent);
        }

        private Companion() {
        }
    }

    public BindTemperatureEvent(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
        this.f78540g = "";
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f78539j.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendSuc(boolean z2, byte b3, byte b5, @NotNull String str, boolean z5) {
        f78539j.c(z2, b3, b5, str, z5);
    }

    @JvmStatic
    public static final void sendWriteResult(boolean z2, byte b3, byte b5, @NotNull String str) {
        f78539j.d(z2, b3, b5, str);
    }

    public final boolean h() {
        return this.f78542i;
    }

    @NotNull
    public final String i() {
        return this.f78540g;
    }

    public final boolean j() {
        return this.f78541h;
    }

    public final void k(boolean z2) {
        this.f78541h = z2;
    }

    public final void l(boolean z2) {
        this.f78542i = z2;
    }

    public final void m(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f78540g = str;
    }
}