package com.govee.base_h71xx.network.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class EventMultipleAtmospherePreview {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Companion f77734c = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    private boolean f77735a;

    /* renamed from: b, reason: collision with root package name */
    private int f77736b;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(boolean z2, int i2) {
            EventMultipleAtmospherePreview eventMultipleAtmospherePreview = new EventMultipleAtmospherePreview();
            eventMultipleAtmospherePreview.d(z2);
            eventMultipleAtmospherePreview.c(i2);
            EventBus.getDefault().n(eventMultipleAtmospherePreview);
        }

        private Companion() {
        }
    }

    public final int a() {
        return this.f77736b;
    }

    public final boolean b() {
        return this.f77735a;
    }

    public final void c(int i2) {
        this.f77736b = i2;
    }

    public final void d(boolean z2) {
        this.f77735a = z2;
    }
}