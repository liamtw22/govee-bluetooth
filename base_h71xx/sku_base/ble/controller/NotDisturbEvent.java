package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.ble.controller.AbsControllerEvent;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.sku_base.adjust.component.bean.NotDisturbInfo;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class NotDisturbEvent extends AbsControllerEvent {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final Companion f78580i = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private NotDisturbInfo f78581g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f78582h;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new NotDisturbEvent(false, z2, b3, b5));
        }

        public final void b(@NotNull byte[] validBytes) {
            Intrinsics.checkNotNullParameter(validBytes, "validBytes");
            NotDisturbInfo notDisturbInfo = new NotDisturbInfo(false, false, 0, 0, 0, 0, 63, null);
            byte b3 = validBytes[0];
            BleProtocolConstants bleProtocolConstants = BleProtocolConstants.f77953a;
            notDisturbInfo.setEnable(b3 == bleProtocolConstants.M0());
            notDisturbInfo.setForever(validBytes[1] == bleProtocolConstants.L0());
            if (notDisturbInfo.isForever()) {
                notDisturbInfo.setStartHour(0);
                notDisturbInfo.setStartMin(0);
                notDisturbInfo.setEndHour(23);
                notDisturbInfo.setEndMin(59);
            } else {
                notDisturbInfo.setStartHour(BleUtil.getUnsignedByte(validBytes[1]));
                notDisturbInfo.setStartMin(BleUtil.getUnsignedByte(validBytes[2]));
                notDisturbInfo.setEndHour(BleUtil.getUnsignedByte(validBytes[3]));
                notDisturbInfo.setEndMin(BleUtil.getUnsignedByte(validBytes[4]));
            }
            EventBus eventBus = EventBus.getDefault();
            NotDisturbEvent notDisturbEvent = new NotDisturbEvent(true, false, bleProtocolConstants.D(), (byte) -18);
            notDisturbEvent.k(notDisturbInfo);
            notDisturbEvent.j(true);
            eventBus.n(notDisturbEvent);
        }

        @JvmStatic
        public final void c(boolean z2, byte b3, byte b5, @NotNull NotDisturbInfo notDisturbInfo) {
            Intrinsics.checkNotNullParameter(notDisturbInfo, "notDisturbInfo");
            EventBus eventBus = EventBus.getDefault();
            NotDisturbEvent notDisturbEvent = new NotDisturbEvent(true, z2, b3, b5);
            notDisturbEvent.k(notDisturbInfo);
            eventBus.n(notDisturbEvent);
        }

        @JvmStatic
        public final void d(boolean z2, byte b3, byte b5, @NotNull NotDisturbInfo notDisturbInfo) {
            Intrinsics.checkNotNullParameter(notDisturbInfo, "notDisturbInfo");
            EventBus eventBus = EventBus.getDefault();
            NotDisturbEvent notDisturbEvent = new NotDisturbEvent(z2, true, b3, b5);
            notDisturbEvent.k(notDisturbInfo);
            eventBus.n(notDisturbEvent);
        }

        private Companion() {
        }
    }

    public NotDisturbEvent(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
        this.f78581g = new NotDisturbInfo(false, false, 0, 0, 0, 0, 63, null);
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f78580i.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendSuc(boolean z2, byte b3, byte b5, @NotNull NotDisturbInfo notDisturbInfo) {
        f78580i.c(z2, b3, b5, notDisturbInfo);
    }

    @JvmStatic
    public static final void sendWriteResult(boolean z2, byte b3, byte b5, @NotNull NotDisturbInfo notDisturbInfo) {
        f78580i.d(z2, b3, b5, notDisturbInfo);
    }

    public final boolean h() {
        return this.f78582h;
    }

    @NotNull
    public final NotDisturbInfo i() {
        return this.f78581g;
    }

    public final void j(boolean z2) {
        this.f78582h = z2;
    }

    public final void k(@NotNull NotDisturbInfo notDisturbInfo) {
        Intrinsics.checkNotNullParameter(notDisturbInfo, "<set-?>");
        this.f78581g = notDisturbInfo;
    }
}