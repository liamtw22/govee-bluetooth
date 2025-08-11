package com.govee.base_h71xx.recommend.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class EventTriggerDialogDismiss {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Companion f77789b = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    private final boolean f77790a;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(boolean z2) {
            EventBus.getDefault().n(new EventTriggerDialogDismiss(z2));
        }

        private Companion() {
        }
    }

    public EventTriggerDialogDismiss(boolean z2) {
        this.f77790a = z2;
    }

    public final boolean a() {
        return this.f77790a;
    }
}