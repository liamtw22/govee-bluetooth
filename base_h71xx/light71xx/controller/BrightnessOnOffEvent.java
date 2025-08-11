package com.govee.base_h71xx.light71xx.controller;

import com.govee.base2kt.utils.BleUtils;
import com.govee.base2light.ble.controller.AbsControllerEvent;
import com.govee.base_h71xx.light71xx.model.BrightnessOnOff;
import com.govee.base_h71xx.light71xx.model.LightSubCmd;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class BrightnessOnOffEvent extends AbsControllerEvent {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final Companion f77391i = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private BrightnessOnOff f77392g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f77393h;

    @SourceDebugExtension({"SMAP\nBrightnessOnOffController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BrightnessOnOffController.kt\ncom/govee/base_h71xx/light71xx/controller/BrightnessOnOffEvent$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n1#2:128\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void sendReport$default(Companion companion, byte[] bArr, boolean z2, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                z2 = false;
            }
            companion.b(bArr, z2);
        }

        @JvmStatic
        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new BrightnessOnOffEvent(false, z2, b3, b5));
        }

        public final void b(@NotNull byte[] value, boolean z2) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (!z2) {
                value = BleUtils.f35496a.j0(value);
            }
            if ((!(value.length == 0) ? value : null) == null || LightSubCmd.f77585b.b() != BleUtils.f35496a.H(value[0])) {
                return;
            }
            BrightnessOnOff brightnessOnOffB = BrightnessOnOff.f77571h.b(value, 1);
            EventBus eventBus = EventBus.getDefault();
            BrightnessOnOffEvent brightnessOnOffEvent = new BrightnessOnOffEvent(true, false, BleProtocolConstants.f77953a.b0(), (byte) -18);
            brightnessOnOffEvent.j(brightnessOnOffB);
            brightnessOnOffEvent.k(true);
            eventBus.n(brightnessOnOffEvent);
        }

        @JvmStatic
        public final void c(boolean z2, byte b3, byte b5, @NotNull BrightnessOnOff brightnessOnOff) {
            Intrinsics.checkNotNullParameter(brightnessOnOff, "brightnessOnOff");
            EventBus eventBus = EventBus.getDefault();
            BrightnessOnOffEvent brightnessOnOffEvent = new BrightnessOnOffEvent(true, z2, b3, b5);
            brightnessOnOffEvent.j(brightnessOnOff);
            eventBus.n(brightnessOnOffEvent);
        }

        @JvmStatic
        public final void d(boolean z2, byte b3, byte b5, @NotNull BrightnessOnOff brightnessOnOff) {
            Intrinsics.checkNotNullParameter(brightnessOnOff, "brightnessOnOff");
            EventBus eventBus = EventBus.getDefault();
            BrightnessOnOffEvent brightnessOnOffEvent = new BrightnessOnOffEvent(z2, true, b3, b5);
            brightnessOnOffEvent.j(brightnessOnOff);
            eventBus.n(brightnessOnOffEvent);
        }

        private Companion() {
        }
    }

    public BrightnessOnOffEvent(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
        this.f77392g = new BrightnessOnOff(0, 0, false, 7, null);
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f77391i.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendSuc(boolean z2, byte b3, byte b5, @NotNull BrightnessOnOff brightnessOnOff) {
        f77391i.c(z2, b3, b5, brightnessOnOff);
    }

    @JvmStatic
    public static final void sendWriteResult(boolean z2, byte b3, byte b5, @NotNull BrightnessOnOff brightnessOnOff) {
        f77391i.d(z2, b3, b5, brightnessOnOff);
    }

    @NotNull
    public final BrightnessOnOff h() {
        return this.f77392g;
    }

    public final boolean i() {
        return this.f77393h;
    }

    public final void j(@NotNull BrightnessOnOff brightnessOnOff) {
        Intrinsics.checkNotNullParameter(brightnessOnOff, "<set-?>");
        this.f77392g = brightnessOnOff;
    }

    public final void k(boolean z2) {
        this.f77393h = z2;
    }
}