package com.govee.base_h71xx.sku_base.adjust.notify_event;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class TimerInfoDeleteEvent {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Companion f78385b = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    private int f78386a;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(int i2) {
            EventBus.getDefault().n(new TimerInfoDeleteEvent(i2));
        }

        private Companion() {
        }
    }

    public TimerInfoDeleteEvent(int i2) {
        this.f78386a = i2;
    }

    @JvmStatic
    public static final void sendInfoDeleteEvent(int i2) {
        f78385b.a(i2);
    }

    public final int a() {
        return this.f78386a;
    }

    public final void b(int i2) {
        this.f78386a = i2;
    }
}