package com.govee.base_h71xx.airBind71xx.notify_event;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public final class AirBindResultEvent {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Companion f76005b = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    private boolean f76006a;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(boolean z2) {
            EventBus.getDefault().n(new AirBindResultEvent(z2));
        }

        private Companion() {
        }
    }

    public AirBindResultEvent(boolean z2) {
        this.f76006a = z2;
    }

    @JvmStatic
    public static final void sendEvent(boolean z2) {
        f76005b.a(z2);
    }

    public final boolean a() {
        return this.f76006a;
    }

    public final void b(boolean z2) {
        this.f76006a = z2;
    }
}