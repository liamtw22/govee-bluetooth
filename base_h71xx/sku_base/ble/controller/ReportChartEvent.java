package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsControllerEvent;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class ReportChartEvent extends AbsControllerEvent {

    /* renamed from: h, reason: collision with root package name */
    @NotNull
    public static final Companion f78583h = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    private final boolean f78584g;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new ReportChartEvent(false, z2, b3, b5));
        }

        @JvmStatic
        public final void b(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new ReportChartEvent(true, z2, b3, b5));
        }

        private Companion() {
        }
    }

    public ReportChartEvent(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, false);
        this.f78584g = z2;
    }

    @JvmStatic
    public static final void sendSuc(boolean z2, byte b3, byte b5) {
        f78583h.b(z2, b3, b5);
    }

    public final boolean h() {
        return this.f78584g;
    }
}