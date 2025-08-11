package com.govee.base_h71xx.sku_base.adjust.notify_event;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class SetSwitchEvent {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Companion f78366b = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    private boolean f78367a;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(boolean z2) {
            EventBus.getDefault().n(new SetSwitchEvent(z2));
        }

        private Companion() {
        }
    }

    public SetSwitchEvent(boolean z2) {
        this.f78367a = z2;
    }

    @JvmStatic
    public static final void sendSetSwitchEvent(boolean z2) {
        f78366b.a(z2);
    }

    public final boolean a() {
        return this.f78367a;
    }

    public final void b(boolean z2) {
        this.f78367a = z2;
    }
}