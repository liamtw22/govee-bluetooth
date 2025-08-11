package com.govee.base_h71xx.sku_base.chart.readData.ble;

import com.govee.base2light.ble.controller.AbsControllerEvent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class EventThDataReadTimeRange extends AbsControllerEvent {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public static final Companion f78947g = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new EventThDataReadTimeRange(false, z2, b3, b5));
        }

        public final void b(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new EventThDataReadTimeRange(z2, true, b3, b5));
        }

        private Companion() {
        }
    }

    public EventThDataReadTimeRange(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
    }
}