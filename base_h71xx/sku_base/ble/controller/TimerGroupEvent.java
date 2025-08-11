package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsControllerEvent;
import com.govee.base_h71xx.sku_base.adjust.component.bean.TimerInfo;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class TimerGroupEvent extends AbsControllerEvent {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final Companion f78616i = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    private int f78617g;

    /* renamed from: h, reason: collision with root package name */
    @Nullable
    private TimerInfo f78618h;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new TimerGroupEvent(false, z2, b3, b5));
        }

        @JvmStatic
        public final void b(boolean z2, byte b3, byte b5, @NotNull TimerInfo timeInfo) {
            Intrinsics.checkNotNullParameter(timeInfo, "timeInfo");
            EventBus eventBus = EventBus.getDefault();
            TimerGroupEvent timerGroupEvent = new TimerGroupEvent(true, z2, b3, b5);
            timerGroupEvent.k(timeInfo);
            eventBus.n(timerGroupEvent);
        }

        @JvmStatic
        public final void c(boolean z2, byte b3, byte b5, int i2, @Nullable TimerInfo timerInfo) {
            EventBus eventBus = EventBus.getDefault();
            TimerGroupEvent timerGroupEvent = new TimerGroupEvent(z2, true, b3, b5);
            timerGroupEvent.j(i2);
            timerGroupEvent.k(timerInfo);
            eventBus.n(timerGroupEvent);
        }

        private Companion() {
        }
    }

    public TimerGroupEvent(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f78616i.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendSuc(boolean z2, byte b3, byte b5, @NotNull TimerInfo timerInfo) {
        f78616i.b(z2, b3, b5, timerInfo);
    }

    @JvmStatic
    public static final void sendWriteResult(boolean z2, byte b3, byte b5, int i2, @Nullable TimerInfo timerInfo) {
        f78616i.c(z2, b3, b5, i2, timerInfo);
    }

    public final int h() {
        return this.f78617g;
    }

    @Nullable
    public final TimerInfo i() {
        return this.f78618h;
    }

    public final void j(int i2) {
        this.f78617g = i2;
    }

    public final void k(@Nullable TimerInfo timerInfo) {
        this.f78618h = timerInfo;
    }
}