package com.govee.base_h71xx.temp71xx.model;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class SendTempCaliEvent {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final Companion f79161d = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    private float f79162a;

    /* renamed from: b, reason: collision with root package name */
    private float f79163b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f79164c;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void notify$default(Companion companion, float f, float f3, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                f = 0.0f;
            }
            if ((i2 & 2) != 0) {
                f3 = 0.0f;
            }
            companion.a(f, f3, z2);
        }

        @JvmStatic
        public final void a(float f, float f3, boolean z2) {
            EventBus.getDefault().n(new SendTempCaliEvent(f, f3, z2));
        }

        private Companion() {
        }
    }

    public SendTempCaliEvent(float f, float f3, boolean z2) {
        this.f79162a = f;
        this.f79163b = f3;
        this.f79164c = z2;
    }

    @JvmStatic
    public static final void notify(float f, float f3, boolean z2) {
        f79161d.a(f, f3, z2);
    }

    public final boolean a() {
        return this.f79164c;
    }

    public final float b() {
        return this.f79163b;
    }

    public final float c() {
        return this.f79162a;
    }

    public final void d(boolean z2) {
        this.f79164c = z2;
    }

    public final void e(float f) {
        this.f79163b = f;
    }

    public final void f(float f) {
        this.f79162a = f;
    }

    public /* synthetic */ SendTempCaliEvent(float f, float f3, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0.0f : f, (i2 & 2) != 0 ? 0.0f : f3, z2);
    }
}