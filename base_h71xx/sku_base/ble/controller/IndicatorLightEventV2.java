package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsControllerEvent;
import com.govee.base_h71xx.sku_base.adjust.component.bean.NotDisturbInfo;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class IndicatorLightEventV2 extends AbsControllerEvent {

    /* renamed from: h, reason: collision with root package name */
    @NotNull
    public static final Companion f78568h = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private NotDisturbInfo f78569g;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new IndicatorLightEventV2(false, z2, b3, b5));
        }

        @JvmStatic
        public final void b(boolean z2, byte b3, byte b5, @NotNull NotDisturbInfo notDisturbInfo) {
            Intrinsics.checkNotNullParameter(notDisturbInfo, "notDisturbInfo");
            EventBus eventBus = EventBus.getDefault();
            IndicatorLightEventV2 indicatorLightEventV2 = new IndicatorLightEventV2(true, z2, b3, b5);
            indicatorLightEventV2.i(notDisturbInfo);
            eventBus.n(indicatorLightEventV2);
        }

        @JvmStatic
        public final void c(boolean z2, byte b3, byte b5, @NotNull NotDisturbInfo notDisturbInfo) {
            Intrinsics.checkNotNullParameter(notDisturbInfo, "notDisturbInfo");
            EventBus eventBus = EventBus.getDefault();
            IndicatorLightEventV2 indicatorLightEventV2 = new IndicatorLightEventV2(z2, true, b3, b5);
            indicatorLightEventV2.i(notDisturbInfo);
            eventBus.n(indicatorLightEventV2);
        }

        private Companion() {
        }
    }

    public IndicatorLightEventV2(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
        this.f78569g = new NotDisturbInfo(false, false, 0, 0, 0, 0, 63, null);
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f78568h.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendSuc(boolean z2, byte b3, byte b5, @NotNull NotDisturbInfo notDisturbInfo) {
        f78568h.b(z2, b3, b5, notDisturbInfo);
    }

    @JvmStatic
    public static final void sendWriteResult(boolean z2, byte b3, byte b5, @NotNull NotDisturbInfo notDisturbInfo) {
        f78568h.c(z2, b3, b5, notDisturbInfo);
    }

    @NotNull
    public final NotDisturbInfo h() {
        return this.f78569g;
    }

    public final void i(@NotNull NotDisturbInfo notDisturbInfo) {
        Intrinsics.checkNotNullParameter(notDisturbInfo, "<set-?>");
        this.f78569g = notDisturbInfo;
    }
}