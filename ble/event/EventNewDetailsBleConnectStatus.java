package com.govee.ble.event;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes10.dex */
public final class EventNewDetailsBleConnectStatus {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Companion f80082b = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    private final boolean f80083a;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(boolean z2) {
            EventBus.getDefault().n(new EventNewDetailsBleConnectStatus(z2));
        }

        private Companion() {
        }
    }

    public EventNewDetailsBleConnectStatus(boolean z2) {
        this.f80083a = z2;
    }

    public final boolean a() {
        return this.f80083a;
    }
}