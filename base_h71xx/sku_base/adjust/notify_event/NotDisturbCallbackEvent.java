package com.govee.base_h71xx.sku_base.adjust.notify_event;

import com.govee.base_h71xx.sku_base.adjust.component.bean.NotDisturbInfo;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class NotDisturbCallbackEvent {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Companion f78363c = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    private boolean f78364a;

    /* renamed from: b, reason: collision with root package name */
    @Nullable
    private NotDisturbInfo f78365b;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a() {
            EventBus.getDefault().n(new NotDisturbCallbackEvent(false, null, 2, 0 == true ? 1 : 0));
        }

        @JvmStatic
        public final void b(@NotNull NotDisturbInfo info) {
            Intrinsics.checkNotNullParameter(info, "info");
            EventBus.getDefault().n(new NotDisturbCallbackEvent(true, info));
        }

        private Companion() {
        }
    }

    public NotDisturbCallbackEvent() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    @JvmStatic
    public static final void sendFail() {
        f78363c.a();
    }

    @JvmStatic
    public static final void sendSuc(@NotNull NotDisturbInfo notDisturbInfo) {
        f78363c.b(notDisturbInfo);
    }

    @Nullable
    public final NotDisturbInfo a() {
        return this.f78365b;
    }

    public final boolean b() {
        return this.f78364a;
    }

    public final void c(@Nullable NotDisturbInfo notDisturbInfo) {
        this.f78365b = notDisturbInfo;
    }

    public final void d(boolean z2) {
        this.f78364a = z2;
    }

    public NotDisturbCallbackEvent(boolean z2, @Nullable NotDisturbInfo notDisturbInfo) {
        this.f78364a = z2;
        this.f78365b = notDisturbInfo;
    }

    public /* synthetic */ NotDisturbCallbackEvent(boolean z2, NotDisturbInfo notDisturbInfo, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? null : notDisturbInfo);
    }
}