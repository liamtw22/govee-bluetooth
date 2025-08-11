package com.govee.base_h71xx.sku_base.ble.controller;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class CleanReminderStateEvent {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final Companion f78547e = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    @Nullable
    private final CleanReminder f78548a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f78549b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f78550c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f78551d;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void notify$default(Companion companion, CleanReminder cleanReminder, boolean z2, boolean z5, boolean z6, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                z5 = true;
            }
            if ((i2 & 8) != 0) {
                z6 = false;
            }
            companion.a(cleanReminder, z2, z5, z6);
        }

        @JvmStatic
        public final void a(@Nullable CleanReminder cleanReminder, boolean z2, boolean z5, boolean z6) {
            EventBus.getDefault().n(new CleanReminderStateEvent(cleanReminder, z2, z5, z6));
        }

        private Companion() {
        }
    }

    public CleanReminderStateEvent(@Nullable CleanReminder cleanReminder, boolean z2, boolean z5, boolean z6) {
        this.f78548a = cleanReminder;
        this.f78549b = z2;
        this.f78550c = z5;
        this.f78551d = z6;
    }

    @JvmStatic
    public static final void notify(@Nullable CleanReminder cleanReminder, boolean z2, boolean z5, boolean z6) {
        f78547e.a(cleanReminder, z2, z5, z6);
    }

    @Nullable
    public final CleanReminder a() {
        return this.f78548a;
    }

    public final boolean b() {
        return this.f78550c;
    }

    public final boolean c() {
        return this.f78549b;
    }

    public final boolean d() {
        return this.f78551d;
    }

    public final void e(boolean z2) {
        this.f78550c = z2;
    }

    public final void f(boolean z2) {
        this.f78549b = z2;
    }

    public final void g(boolean z2) {
        this.f78551d = z2;
    }
}