package com.govee.base_h71xx.sku_base.adjust.notify_event;

import com.govee.base_h71xx.sku_base.adjust.component.bean.TimerInfo;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class TimerInfoEditEvent {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Companion f78387b = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private TimerInfo f78388a;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull TimerInfo timerInfo) {
            Intrinsics.checkNotNullParameter(timerInfo, "timerInfo");
            EventBus.getDefault().n(new TimerInfoEditEvent(timerInfo));
        }

        private Companion() {
        }
    }

    public TimerInfoEditEvent(@NotNull TimerInfo timerInfo) {
        Intrinsics.checkNotNullParameter(timerInfo, "timerInfo");
        this.f78388a = timerInfo;
    }

    @JvmStatic
    public static final void sendInfoEditEvent(@NotNull TimerInfo timerInfo) {
        f78387b.a(timerInfo);
    }

    @NotNull
    public final TimerInfo a() {
        return this.f78388a;
    }

    public final void b(@NotNull TimerInfo timerInfo) {
        Intrinsics.checkNotNullParameter(timerInfo, "<set-?>");
        this.f78388a = timerInfo;
    }
}