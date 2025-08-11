package com.govee.base_h71xx.airBind71xx.model;

import com.govee.base2light.ble.controller.AbsControllerEvent;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public final class AutoModeEvent extends AbsControllerEvent {

    /* renamed from: h, reason: collision with root package name */
    @NotNull
    public static final Companion f75988h = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private ModeAuto f75989g;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new AutoModeEvent(false, z2, b3, b5));
        }

        @JvmStatic
        public final void b(boolean z2, byte b3, byte b5, @NotNull ModeAuto autoInfo) {
            Intrinsics.checkNotNullParameter(autoInfo, "autoInfo");
            EventBus eventBus = EventBus.getDefault();
            AutoModeEvent autoModeEvent = new AutoModeEvent(true, z2, b3, b5);
            autoModeEvent.i(autoInfo);
            eventBus.n(autoModeEvent);
        }

        @JvmStatic
        public final void c(boolean z2, byte b3, byte b5, @NotNull ModeAuto autoInfo) {
            Intrinsics.checkNotNullParameter(autoInfo, "autoInfo");
            EventBus eventBus = EventBus.getDefault();
            AutoModeEvent autoModeEvent = new AutoModeEvent(z2, true, b3, b5);
            autoModeEvent.i(autoInfo);
            eventBus.n(autoModeEvent);
        }

        private Companion() {
        }
    }

    public AutoModeEvent(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
        this.f75989g = new ModeAuto(false, false, false, 0, 0, 31, null);
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f75988h.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendSuc(boolean z2, byte b3, byte b5, @NotNull ModeAuto modeAuto) {
        f75988h.b(z2, b3, b5, modeAuto);
    }

    @JvmStatic
    public static final void sendWriteResult(boolean z2, byte b3, byte b5, @NotNull ModeAuto modeAuto) {
        f75988h.c(z2, b3, b5, modeAuto);
    }

    @NotNull
    public final ModeAuto h() {
        return this.f75989g;
    }

    public final void i(@NotNull ModeAuto modeAuto) {
        Intrinsics.checkNotNullParameter(modeAuto, "<set-?>");
        this.f75989g = modeAuto;
    }
}