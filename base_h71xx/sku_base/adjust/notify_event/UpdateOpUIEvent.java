package com.govee.base_h71xx.sku_base.adjust.notify_event;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class UpdateOpUIEvent {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Companion f78407a = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a() {
            EventBus.getDefault().n(new UpdateOpUIEvent());
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final void notifyEvent() {
        f78407a.a();
    }
}