package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2kt.utils.BleUtils;
import com.govee.base2light.ble.controller.AbsControllerEvent;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.sku_base.adjust.component.bean.DelayOffInfo;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class DelayOffEvent extends AbsControllerEvent {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final Companion f78554i = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private DelayOffInfo f78555g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f78556h;

    @SourceDebugExtension({"SMAP\nDelayOffController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DelayOffController.kt\ncom/govee/base_h71xx/sku_base/ble/controller/DelayOffEvent$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,116:1\n1#2:117\n*E\n"})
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
            EventBus.getDefault().n(new DelayOffEvent(false, z2, b3, b5));
        }

        public final void b(@NotNull byte[] value, boolean z2) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (!z2) {
                value = BleUtils.f35496a.j0(value);
            }
            if (value.length == 0) {
                value = null;
            }
            if (value != null) {
                EventBus eventBus = EventBus.getDefault();
                DelayOffEvent delayOffEvent = new DelayOffEvent(true, false, BleProtocolConstants.f77953a.w(), (byte) -18);
                delayOffEvent.j(DelayOffInfo.Companion.a(value));
                delayOffEvent.k(true);
                eventBus.n(delayOffEvent);
            }
        }

        @JvmStatic
        public final void c(boolean z2, byte b3, byte b5, @NotNull DelayOffInfo info) {
            Intrinsics.checkNotNullParameter(info, "info");
            EventBus eventBus = EventBus.getDefault();
            DelayOffEvent delayOffEvent = new DelayOffEvent(true, z2, b3, b5);
            delayOffEvent.j(info);
            eventBus.n(delayOffEvent);
        }

        @JvmStatic
        public final void d(boolean z2, byte b3, byte b5, int i2, int i3) {
            EventBus eventBus = EventBus.getDefault();
            DelayOffEvent delayOffEvent = new DelayOffEvent(z2, true, b3, b5);
            delayOffEvent.h().setOpen(i2);
            delayOffEvent.h().setMin(i3);
            delayOffEvent.h().setLeaveSecond(i3 * 60);
            eventBus.n(delayOffEvent);
        }

        private Companion() {
        }
    }

    public DelayOffEvent(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
        this.f78555g = new DelayOffInfo(0, 0, 0, 7, null);
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f78554i.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendSuc(boolean z2, byte b3, byte b5, @NotNull DelayOffInfo delayOffInfo) {
        f78554i.c(z2, b3, b5, delayOffInfo);
    }

    @JvmStatic
    public static final void sendWriteResult(boolean z2, byte b3, byte b5, int i2, int i3) {
        f78554i.d(z2, b3, b5, i2, i3);
    }

    @NotNull
    public final DelayOffInfo h() {
        return this.f78555g;
    }

    public final boolean i() {
        return this.f78556h;
    }

    public final void j(@NotNull DelayOffInfo delayOffInfo) {
        Intrinsics.checkNotNullParameter(delayOffInfo, "<set-?>");
        this.f78555g = delayOffInfo;
    }

    public final void k(boolean z2) {
        this.f78556h = z2;
    }
}