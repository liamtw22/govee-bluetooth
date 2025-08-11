package com.govee.base_h71xx.sku_base.adjust.notify_event;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class TimerInfoDeleteCallbackEvent {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Companion f78382c = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    private boolean f78383a;

    /* renamed from: b, reason: collision with root package name */
    private int f78384b;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a() {
            EventBus.getDefault().n(new TimerInfoDeleteCallbackEvent(false, 0 == true ? 1 : 0, 2, null));
        }

        @JvmStatic
        public final void b(int i2) {
            EventBus.getDefault().n(new TimerInfoDeleteCallbackEvent(true, i2));
        }

        private Companion() {
        }
    }

    public TimerInfoDeleteCallbackEvent() {
        this(false, 0 == true ? 1 : 0, 3, null);
    }

    @JvmStatic
    public static final void sendDeleteFail() {
        f78382c.a();
    }

    @JvmStatic
    public static final void sendDeleteSuc(int i2) {
        f78382c.b(i2);
    }

    public final int a() {
        return this.f78384b;
    }

    public final boolean b() {
        return this.f78383a;
    }

    public final void c(int i2) {
        this.f78384b = i2;
    }

    public final void d(boolean z2) {
        this.f78383a = z2;
    }

    public TimerInfoDeleteCallbackEvent(boolean z2, int i2) {
        this.f78383a = z2;
        this.f78384b = i2;
    }

    public /* synthetic */ TimerInfoDeleteCallbackEvent(boolean z2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z2, (i3 & 2) != 0 ? 0 : i2);
    }
}