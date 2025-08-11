package com.govee.base_h71xx.sku_base.adjust.notify_event;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class FilterExpireOnOffChange {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Companion f78361b = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    private int f78362a;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void sendFilterExpireChange$default(Companion companion, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = 1;
            }
            companion.a(i2);
        }

        @JvmStatic
        public final void a(int i2) {
            EventBus.getDefault().n(new FilterExpireOnOffChange(i2));
        }

        private Companion() {
        }
    }

    public FilterExpireOnOffChange(int i2) {
        this.f78362a = i2;
    }

    @JvmStatic
    public static final void sendFilterExpireChange(int i2) {
        f78361b.a(i2);
    }

    public final int a() {
        return this.f78362a;
    }

    public final void b(int i2) {
        this.f78362a = i2;
    }
}