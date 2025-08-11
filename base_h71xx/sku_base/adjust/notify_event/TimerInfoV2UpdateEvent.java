package com.govee.base_h71xx.sku_base.adjust.notify_event;

import com.govee.base_h71xx.sku_base.adjust.component.bean.TimerInfoV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class TimerInfoV2UpdateEvent {

    @NotNull
    public static final Companion f = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    private boolean f78396a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f78397b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f78398c;

    /* renamed from: d, reason: collision with root package name */
    private int f78399d = -1;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    private List<TimerInfoV2> f78400e = new ArrayList();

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
        public final void a(@NotNull List<TimerInfoV2> list, boolean z2) {
            Intrinsics.checkNotNullParameter(list, "list");
            EventBus eventBus = EventBus.getDefault();
            TimerInfoV2UpdateEvent timerInfoV2UpdateEvent = new TimerInfoV2UpdateEvent();
            timerInfoV2UpdateEvent.g(true);
            timerInfoV2UpdateEvent.j(z2);
            timerInfoV2UpdateEvent.b().addAll(list);
            eventBus.n(timerInfoV2UpdateEvent);
        }

        @JvmStatic
        public final void b(@NotNull List<TimerInfoV2> list, boolean z2, int i2) {
            Intrinsics.checkNotNullParameter(list, "list");
            EventBus eventBus = EventBus.getDefault();
            TimerInfoV2UpdateEvent timerInfoV2UpdateEvent = new TimerInfoV2UpdateEvent();
            timerInfoV2UpdateEvent.g(true);
            timerInfoV2UpdateEvent.j(z2);
            timerInfoV2UpdateEvent.f(i2);
            timerInfoV2UpdateEvent.b().addAll(list);
            eventBus.n(timerInfoV2UpdateEvent);
        }

        @JvmStatic
        public final void c(boolean z2) {
            EventBus eventBus = EventBus.getDefault();
            TimerInfoV2UpdateEvent timerInfoV2UpdateEvent = new TimerInfoV2UpdateEvent();
            timerInfoV2UpdateEvent.g(false);
            timerInfoV2UpdateEvent.i(z2);
            eventBus.n(timerInfoV2UpdateEvent);
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final void sendTimerInfoUpdateEvent(@NotNull List<TimerInfoV2> list, boolean z2) {
        f.a(list, z2);
    }

    @JvmStatic
    public static final void sendUpdateFail(boolean z2) {
        f.c(z2);
    }

    public final int a() {
        return this.f78399d;
    }

    @NotNull
    public final List<TimerInfoV2> b() {
        return this.f78400e;
    }

    public final boolean c() {
        return this.f78396a;
    }

    public final boolean d() {
        return this.f78398c;
    }

    public final boolean e() {
        return this.f78397b;
    }

    public final void f(int i2) {
        this.f78399d = i2;
    }

    public final void g(boolean z2) {
        this.f78396a = z2;
    }

    public final void h(@NotNull List<TimerInfoV2> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f78400e = list;
    }

    public final void i(boolean z2) {
        this.f78398c = z2;
    }

    public final void j(boolean z2) {
        this.f78397b = z2;
    }

    @JvmStatic
    public static final void sendTimerInfoUpdateEvent(@NotNull List<TimerInfoV2> list, boolean z2, int i2) {
        f.b(list, z2, i2);
    }
}