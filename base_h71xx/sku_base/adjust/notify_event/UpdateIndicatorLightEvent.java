package com.govee.base_h71xx.sku_base.adjust.notify_event;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class UpdateIndicatorLightEvent {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Companion f78405b = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    private boolean f78406a;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(boolean z2) {
            EventBus.getDefault().n(new UpdateIndicatorLightEvent(z2));
        }

        private Companion() {
        }
    }

    public UpdateIndicatorLightEvent(boolean z2) {
        this.f78406a = z2;
    }

    public static /* synthetic */ UpdateIndicatorLightEvent copy$default(UpdateIndicatorLightEvent updateIndicatorLightEvent, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = updateIndicatorLightEvent.f78406a;
        }
        return updateIndicatorLightEvent.b(z2);
    }

    @JvmStatic
    public static final void notify(boolean z2) {
        f78405b.a(z2);
    }

    public final boolean a() {
        return this.f78406a;
    }

    @NotNull
    public final UpdateIndicatorLightEvent b(boolean z2) {
        return new UpdateIndicatorLightEvent(z2);
    }

    public final boolean c() {
        return this.f78406a;
    }

    public final void d(boolean z2) {
        this.f78406a = z2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UpdateIndicatorLightEvent) && this.f78406a == ((UpdateIndicatorLightEvent) obj).f78406a;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f78406a);
    }

    @NotNull
    public String toString() {
        return "UpdateIndicatorLightEvent(isOpen=" + this.f78406a + ")";
    }
}