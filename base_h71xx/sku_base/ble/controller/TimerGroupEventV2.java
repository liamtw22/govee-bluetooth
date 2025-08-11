package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsControllerEvent;
import com.govee.base_h71xx.sku_base.adjust.component.bean.TimerInfoV2;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class TimerGroupEventV2 extends AbsControllerEvent {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final Companion f78619i = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    private int f78620g;

    /* renamed from: h, reason: collision with root package name */
    @Nullable
    private TimerInfoV2 f78621h;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new TimerGroupEventV2(false, z2, b3, b5));
        }

        @JvmStatic
        public final void b(boolean z2, byte b3, byte b5, @NotNull TimerInfoV2 timeInfo) {
            Intrinsics.checkNotNullParameter(timeInfo, "timeInfo");
            EventBus eventBus = EventBus.getDefault();
            TimerGroupEventV2 timerGroupEventV2 = new TimerGroupEventV2(true, z2, b3, b5);
            timerGroupEventV2.k(timeInfo);
            eventBus.n(timerGroupEventV2);
        }

        @JvmStatic
        public final void c(boolean z2, byte b3, byte b5, int i2, @Nullable TimerInfoV2 timerInfoV2) {
            EventBus eventBus = EventBus.getDefault();
            TimerGroupEventV2 timerGroupEventV2 = new TimerGroupEventV2(z2, true, b3, b5);
            timerGroupEventV2.j(i2);
            timerGroupEventV2.k(timerInfoV2);
            eventBus.n(timerGroupEventV2);
        }

        private Companion() {
        }
    }

    public TimerGroupEventV2(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f78619i.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendSuc(boolean z2, byte b3, byte b5, @NotNull TimerInfoV2 timerInfoV2) {
        f78619i.b(z2, b3, b5, timerInfoV2);
    }

    @JvmStatic
    public static final void sendWriteResult(boolean z2, byte b3, byte b5, int i2, @Nullable TimerInfoV2 timerInfoV2) {
        f78619i.c(z2, b3, b5, i2, timerInfoV2);
    }

    public final int h() {
        return this.f78620g;
    }

    @Nullable
    public final TimerInfoV2 i() {
        return this.f78621h;
    }

    public final void j(int i2) {
        this.f78620g = i2;
    }

    public final void k(@Nullable TimerInfoV2 timerInfoV2) {
        this.f78621h = timerInfoV2;
    }
}