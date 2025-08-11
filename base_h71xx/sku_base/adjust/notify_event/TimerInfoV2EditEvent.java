package com.govee.base_h71xx.sku_base.adjust.notify_event;

import com.govee.base_h71xx.sku_base.adjust.component.bean.TimerInfoV2;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class TimerInfoV2EditEvent {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Companion f78394b = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private TimerInfoV2 f78395a;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull TimerInfoV2 timerInfo) {
            Intrinsics.checkNotNullParameter(timerInfo, "timerInfo");
            EventBus.getDefault().n(new TimerInfoV2EditEvent(timerInfo));
        }

        private Companion() {
        }
    }

    public TimerInfoV2EditEvent(@NotNull TimerInfoV2 timerInfo) {
        Intrinsics.checkNotNullParameter(timerInfo, "timerInfo");
        this.f78395a = timerInfo;
    }

    @JvmStatic
    public static final void sendInfoEditEvent(@NotNull TimerInfoV2 timerInfoV2) {
        f78394b.a(timerInfoV2);
    }

    @NotNull
    public final TimerInfoV2 a() {
        return this.f78395a;
    }

    public final void b(@NotNull TimerInfoV2 timerInfoV2) {
        Intrinsics.checkNotNullParameter(timerInfoV2, "<set-?>");
        this.f78395a = timerInfoV2;
    }
}