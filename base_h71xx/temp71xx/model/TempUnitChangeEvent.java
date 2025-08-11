package com.govee.base_h71xx.temp71xx.model;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class TempUnitChangeEvent {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Companion f79170c = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    private float f79171a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f79172b;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(float f, boolean z2) {
            EventBus.getDefault().n(new TempUnitChangeEvent(f, z2));
        }

        private Companion() {
        }
    }

    public TempUnitChangeEvent(float f, boolean z2) {
        this.f79171a = f;
        this.f79172b = z2;
    }

    @JvmStatic
    public static final void notify(float f, boolean z2) {
        f79170c.a(f, z2);
    }

    public final float a() {
        return this.f79171a;
    }

    public final boolean b() {
        return this.f79172b;
    }

    public final void c(boolean z2) {
        this.f79172b = z2;
    }

    public final void d(float f) {
        this.f79171a = f;
    }
}