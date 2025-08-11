package com.govee.base_h71xx.sku_base.adjust.notify_event;

import com.govee.base_h71xx.sku_base.adjust.component.bean.DelayOffInfo;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class UpdateDelayOffEvent {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Companion f78403b = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private DelayOffInfo f78404a;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull DelayOffInfo info) {
            Intrinsics.checkNotNullParameter(info, "info");
            EventBus.getDefault().n(new UpdateDelayOffEvent(info));
        }

        private Companion() {
        }
    }

    public UpdateDelayOffEvent(@NotNull DelayOffInfo delayOffInfo) {
        Intrinsics.checkNotNullParameter(delayOffInfo, "delayOffInfo");
        this.f78404a = delayOffInfo;
    }

    public static /* synthetic */ UpdateDelayOffEvent copy$default(UpdateDelayOffEvent updateDelayOffEvent, DelayOffInfo delayOffInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            delayOffInfo = updateDelayOffEvent.f78404a;
        }
        return updateDelayOffEvent.b(delayOffInfo);
    }

    @JvmStatic
    public static final void notify(@NotNull DelayOffInfo delayOffInfo) {
        f78403b.a(delayOffInfo);
    }

    @NotNull
    public final DelayOffInfo a() {
        return this.f78404a;
    }

    @NotNull
    public final UpdateDelayOffEvent b(@NotNull DelayOffInfo delayOffInfo) {
        Intrinsics.checkNotNullParameter(delayOffInfo, "delayOffInfo");
        return new UpdateDelayOffEvent(delayOffInfo);
    }

    @NotNull
    public final DelayOffInfo c() {
        return this.f78404a;
    }

    public final void d(@NotNull DelayOffInfo delayOffInfo) {
        Intrinsics.checkNotNullParameter(delayOffInfo, "<set-?>");
        this.f78404a = delayOffInfo;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UpdateDelayOffEvent) && Intrinsics.areEqual(this.f78404a, ((UpdateDelayOffEvent) obj).f78404a);
    }

    public int hashCode() {
        return this.f78404a.hashCode();
    }

    @NotNull
    public String toString() {
        return "UpdateDelayOffEvent(delayOffInfo=" + this.f78404a + ")";
    }
}