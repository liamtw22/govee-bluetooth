package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2kt.ext.KtExtKt;
import com.govee.base2kt.utils.BleUtils;
import com.govee.base2light.ble.controller.AbsControllerEvent;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class WashRemindEvent extends AbsControllerEvent {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final Companion f78630i = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private WashRemind f78631g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f78632h;

    @SourceDebugExtension({"SMAP\nWashRemindController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WashRemindController.kt\ncom/govee/base_h71xx/sku_base/ble/controller/WashRemindEvent$Companion\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,158:1\n18#2,4:159\n1#3:163\n*S KotlinDebug\n*F\n+ 1 WashRemindController.kt\ncom/govee/base_h71xx/sku_base/ble/controller/WashRemindEvent$Companion\n*L\n109#1:159,4\n*E\n"})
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
            EventBus.getDefault().n(new WashRemindEvent(false, z2, b3, b5));
        }

        public final void b(@NotNull byte[] value, boolean z2) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (!z2) {
                value = BleUtils.f35496a.j0(value);
            }
            if ((!(value.length == 0) ? value : null) != null) {
                EventBus eventBus = EventBus.getDefault();
                WashRemindEvent washRemindEvent = new WashRemindEvent(true, false, (byte) 39, (byte) -18);
                washRemindEvent.k(WashRemind.f78624d.a(value));
                washRemindEvent.j(true);
                eventBus.n(washRemindEvent);
            }
        }

        @JvmStatic
        public final void c(boolean z2, byte b3, byte b5, @NotNull WashRemind remind) {
            Intrinsics.checkNotNullParameter(remind, "remind");
            EventBus eventBus = EventBus.getDefault();
            WashRemindEvent washRemindEvent = new WashRemindEvent(true, z2, b3, b5);
            SafeLog.Companion companion = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d("Felix", "sendSuc: " + washRemindEvent.hashCode() + "  " + KtExtKt.toJson(washRemindEvent));
            }
            washRemindEvent.i().h(remind.e());
            washRemindEvent.i().j(remind.g());
            washRemindEvent.i().i(remind.f());
            eventBus.n(washRemindEvent);
        }

        @JvmStatic
        public final void d(boolean z2, byte b3, byte b5, @NotNull WashRemind remind) {
            Intrinsics.checkNotNullParameter(remind, "remind");
            EventBus eventBus = EventBus.getDefault();
            WashRemindEvent washRemindEvent = new WashRemindEvent(z2, true, b3, b5);
            washRemindEvent.i().h(remind.e());
            washRemindEvent.i().j(remind.g());
            washRemindEvent.i().i(remind.f());
            eventBus.n(washRemindEvent);
        }

        private Companion() {
        }
    }

    public WashRemindEvent(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
        this.f78631g = new WashRemind(false, 0, 0, 7, null);
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f78630i.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendSuc(boolean z2, byte b3, byte b5, @NotNull WashRemind washRemind) {
        f78630i.c(z2, b3, b5, washRemind);
    }

    @JvmStatic
    public static final void sendWriteResult(boolean z2, byte b3, byte b5, @NotNull WashRemind washRemind) {
        f78630i.d(z2, b3, b5, washRemind);
    }

    public final boolean h() {
        return this.f78632h;
    }

    @NotNull
    public final WashRemind i() {
        return this.f78631g;
    }

    public final void j(boolean z2) {
        this.f78632h = z2;
    }

    public final void k(@NotNull WashRemind washRemind) {
        Intrinsics.checkNotNullParameter(washRemind, "<set-?>");
        this.f78631g = washRemind;
    }
}