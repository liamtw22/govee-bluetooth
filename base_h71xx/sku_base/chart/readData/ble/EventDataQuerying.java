package com.govee.base_h71xx.sku_base.chart.readData.ble;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class EventDataQuerying {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Companion f78945a = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a() {
            EventBus.getDefault().n(new EventDataQuerying());
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final void sendEventDataQuerying() {
        f78945a.a();
    }
}