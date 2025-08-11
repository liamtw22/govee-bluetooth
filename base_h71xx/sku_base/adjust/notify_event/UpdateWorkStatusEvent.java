package com.govee.base_h71xx.sku_base.adjust.notify_event;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class UpdateWorkStatusEvent {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Companion f78408b = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    private int f78409a;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(int i2) {
            EventBus.getDefault().n(new UpdateWorkStatusEvent(i2));
        }

        private Companion() {
        }
    }

    public UpdateWorkStatusEvent(int i2) {
        this.f78409a = i2;
    }

    public static /* synthetic */ UpdateWorkStatusEvent copy$default(UpdateWorkStatusEvent updateWorkStatusEvent, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = updateWorkStatusEvent.f78409a;
        }
        return updateWorkStatusEvent.b(i2);
    }

    @JvmStatic
    public static final void notify(int i2) {
        f78408b.a(i2);
    }

    public final int a() {
        return this.f78409a;
    }

    @NotNull
    public final UpdateWorkStatusEvent b(int i2) {
        return new UpdateWorkStatusEvent(i2);
    }

    public final int c() {
        return this.f78409a;
    }

    public final void d(int i2) {
        this.f78409a = i2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UpdateWorkStatusEvent) && this.f78409a == ((UpdateWorkStatusEvent) obj).f78409a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f78409a);
    }

    @NotNull
    public String toString() {
        return "UpdateWorkStatusEvent(workStatus=" + this.f78409a + ")";
    }
}