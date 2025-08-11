package com.govee.base_h71xx.sku_base.adjust.notify_event;

import com.govee.base_h71xx.sku_base.adjust.component.bean.TimerInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class TimerInfoUpdateEvent {

    @NotNull
    public static final Companion f = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    private boolean f78389a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f78390b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f78391c;

    /* renamed from: d, reason: collision with root package name */
    private int f78392d = -1;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    private List<TimerInfo> f78393e = new ArrayList();

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void sendUpdateFail$default(Companion companion, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = false;
            }
            companion.c(z2);
        }

        @JvmStatic
        public final void a(@NotNull List<TimerInfo> list, boolean z2) {
            Intrinsics.checkNotNullParameter(list, "list");
            EventBus eventBus = EventBus.getDefault();
            TimerInfoUpdateEvent timerInfoUpdateEvent = new TimerInfoUpdateEvent();
            timerInfoUpdateEvent.g(true);
            timerInfoUpdateEvent.j(z2);
            timerInfoUpdateEvent.b().addAll(list);
            eventBus.n(timerInfoUpdateEvent);
        }

        @JvmStatic
        public final void b(@NotNull List<TimerInfo> list, boolean z2, int i2) {
            Intrinsics.checkNotNullParameter(list, "list");
            EventBus eventBus = EventBus.getDefault();
            TimerInfoUpdateEvent timerInfoUpdateEvent = new TimerInfoUpdateEvent();
            timerInfoUpdateEvent.g(true);
            timerInfoUpdateEvent.j(z2);
            timerInfoUpdateEvent.f(i2);
            timerInfoUpdateEvent.b().addAll(list);
            eventBus.n(timerInfoUpdateEvent);
        }

        @JvmStatic
        public final void c(boolean z2) {
            EventBus eventBus = EventBus.getDefault();
            TimerInfoUpdateEvent timerInfoUpdateEvent = new TimerInfoUpdateEvent();
            timerInfoUpdateEvent.g(false);
            timerInfoUpdateEvent.i(z2);
            eventBus.n(timerInfoUpdateEvent);
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final void sendTimerInfoUpdateEvent(@NotNull List<TimerInfo> list, boolean z2) {
        f.a(list, z2);
    }

    @JvmStatic
    public static final void sendUpdateFail(boolean z2) {
        f.c(z2);
    }

    public final int a() {
        return this.f78392d;
    }

    @NotNull
    public final List<TimerInfo> b() {
        return this.f78393e;
    }

    public final boolean c() {
        return this.f78389a;
    }

    public final boolean d() {
        return this.f78391c;
    }

    public final boolean e() {
        return this.f78390b;
    }

    public final void f(int i2) {
        this.f78392d = i2;
    }

    public final void g(boolean z2) {
        this.f78389a = z2;
    }

    public final void h(@NotNull List<TimerInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f78393e = list;
    }

    public final void i(boolean z2) {
        this.f78391c = z2;
    }

    public final void j(boolean z2) {
        this.f78390b = z2;
    }

    @JvmStatic
    public static final void sendTimerInfoUpdateEvent(@NotNull List<TimerInfo> list, boolean z2, int i2) {
        f.b(list, z2, i2);
    }
}