package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2kt.ext.KtExtKt;
import com.govee.base2kt.utils.BleUtils;
import com.govee.base2light.ble.controller.AbsControllerEvent;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class CleanReminderEvent extends AbsControllerEvent {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final Companion f78544i = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private CleanReminder f78545g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f78546h;

    @SourceDebugExtension({"SMAP\nCleanReminderController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CleanReminderController.kt\ncom/govee/base_h71xx/sku_base/ble/controller/CleanReminderEvent$Companion\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,202:1\n18#2,4:203\n1#3:207\n*S KotlinDebug\n*F\n+ 1 CleanReminderController.kt\ncom/govee/base_h71xx/sku_base/ble/controller/CleanReminderEvent$Companion\n*L\n114#1:203,4\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void sendReport$default(Companion companion, byte[] bArr, boolean z2, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                z2 = false;
            }
            companion.b(bArr, z2);
        }

        @JvmStatic
        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new CleanReminderEvent(false, z2, b3, b5));
        }

        public final void b(@NotNull byte[] value, boolean z2) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (!z2) {
                value = BleUtils.f35496a.j0(value);
            }
            if ((!(value.length == 0) ? value : null) != null) {
                EventBus eventBus = EventBus.getDefault();
                CleanReminderEvent cleanReminderEvent = new CleanReminderEvent(true, false, BleProtocolConstants.f77953a.w(), (byte) -18);
                cleanReminderEvent.j(CleanReminder.Companion.b(value));
                cleanReminderEvent.k(true);
                eventBus.n(cleanReminderEvent);
            }
        }

        @JvmStatic
        public final void c(boolean z2, byte b3, byte b5, @NotNull CleanReminder reminder) {
            Intrinsics.checkNotNullParameter(reminder, "reminder");
            EventBus eventBus = EventBus.getDefault();
            CleanReminderEvent cleanReminderEvent = new CleanReminderEvent(true, z2, b3, b5);
            SafeLog.Companion companion = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d("Felix", "sendSuc: " + cleanReminderEvent.hashCode() + "  " + KtExtKt.toJson(cleanReminderEvent));
            }
            cleanReminderEvent.h().setOpenInt(reminder.isOpenInt());
            cleanReminderEvent.h().setSetCleanHour(reminder.getSetCleanHour());
            cleanReminderEvent.h().setRemainCleanTime(reminder.getRemainCleanTime());
            eventBus.n(cleanReminderEvent);
        }

        @JvmStatic
        public final void d(boolean z2, byte b3, byte b5, @NotNull CleanReminder reminder) {
            Intrinsics.checkNotNullParameter(reminder, "reminder");
            EventBus eventBus = EventBus.getDefault();
            CleanReminderEvent cleanReminderEvent = new CleanReminderEvent(z2, true, b3, b5);
            cleanReminderEvent.h().setOpenInt(reminder.isOpenInt());
            cleanReminderEvent.h().setSetCleanHour(reminder.getSetCleanHour());
            cleanReminderEvent.h().setRemainCleanTime(reminder.getRemainCleanTime());
            eventBus.n(cleanReminderEvent);
        }

        private Companion() {
        }
    }

    public CleanReminderEvent(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
        this.f78545g = new CleanReminder(0, 0, 0, 7, null);
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f78544i.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendSuc(boolean z2, byte b3, byte b5, @NotNull CleanReminder cleanReminder) {
        f78544i.c(z2, b3, b5, cleanReminder);
    }

    @JvmStatic
    public static final void sendWriteResult(boolean z2, byte b3, byte b5, @NotNull CleanReminder cleanReminder) {
        f78544i.d(z2, b3, b5, cleanReminder);
    }

    @NotNull
    public final CleanReminder h() {
        return this.f78545g;
    }

    public final boolean i() {
        return this.f78546h;
    }

    public final void j(@NotNull CleanReminder cleanReminder) {
        Intrinsics.checkNotNullParameter(cleanReminder, "<set-?>");
        this.f78545g = cleanReminder;
    }

    public final void k(boolean z2) {
        this.f78546h = z2;
    }
}