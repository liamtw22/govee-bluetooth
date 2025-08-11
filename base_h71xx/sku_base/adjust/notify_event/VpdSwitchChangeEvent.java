package com.govee.base_h71xx.sku_base.adjust.notify_event;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class VpdSwitchChangeEvent {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Companion f78410b = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    private boolean f78411a;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(boolean z2) {
            EventBus.getDefault().n(new VpdSwitchChangeEvent(z2));
        }

        private Companion() {
        }
    }

    public VpdSwitchChangeEvent(boolean z2) {
        this.f78411a = z2;
    }

    @JvmStatic
    public static final void notify(boolean z2) {
        f78410b.a(z2);
    }

    public final boolean a() {
        return this.f78411a;
    }

    public final void b(boolean z2) {
        this.f78411a = z2;
    }
}