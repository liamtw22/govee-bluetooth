package com.govee.base_h71xx.light71xx.controller;

import com.govee.base2kt.utils.BleUtils;
import com.govee.base2light.ble.controller.AbsControllerEvent;
import com.govee.base_h71xx.light71xx.model.LightModeInfo;
import com.govee.base_h71xx.light71xx.model.LightSubCmd;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class LightModeEvent extends AbsControllerEvent {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final Companion f77395i = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private LightModeInfo f77396g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f77397h;

    @SourceDebugExtension({"SMAP\nLightRgbController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LightRgbController.kt\ncom/govee/base_h71xx/light71xx/controller/LightModeEvent$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,118:1\n1#2:119\n*E\n"})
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

        public static /* synthetic */ void sendSuc$default(Companion companion, boolean z2, byte b3, byte b5, LightModeInfo lightModeInfo, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                lightModeInfo = null;
            }
            companion.c(z2, b3, b5, lightModeInfo);
        }

        public static /* synthetic */ void sendWriteResult$default(Companion companion, boolean z2, byte b3, byte b5, LightModeInfo lightModeInfo, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                lightModeInfo = null;
            }
            companion.d(z2, b3, b5, lightModeInfo);
        }

        @JvmStatic
        public final void a(boolean z2, byte b3, byte b5) {
            EventBus.getDefault().n(new LightModeEvent(false, z2, b3, b5));
        }

        public final void b(@NotNull byte[] value, boolean z2) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (!z2) {
                value = BleUtils.f35496a.j0(value);
            }
            if ((!(value.length == 0) ? value : null) == null || BleUtils.f35496a.H(value[0]) != LightSubCmd.f77585b.a()) {
                return;
            }
            LightModeInfo lightModeInfoB = LightModeInfo.f77579i.b(value, 1);
            EventBus eventBus = EventBus.getDefault();
            LightModeEvent lightModeEvent = new LightModeEvent(true, false, BleProtocolConstants.f77953a.b0(), (byte) -18);
            lightModeEvent.k(lightModeInfoB);
            lightModeEvent.j(true);
            eventBus.n(lightModeEvent);
        }

        @JvmStatic
        public final void c(boolean z2, byte b3, byte b5, @Nullable LightModeInfo lightModeInfo) {
            EventBus eventBus = EventBus.getDefault();
            LightModeEvent lightModeEvent = new LightModeEvent(true, z2, b3, b5);
            lightModeEvent.k(lightModeInfo);
            eventBus.n(lightModeEvent);
        }

        @JvmStatic
        public final void d(boolean z2, byte b3, byte b5, @Nullable LightModeInfo lightModeInfo) {
            EventBus eventBus = EventBus.getDefault();
            LightModeEvent lightModeEvent = new LightModeEvent(z2, true, b3, b5);
            lightModeEvent.k(lightModeInfo);
            eventBus.n(lightModeEvent);
        }

        private Companion() {
        }
    }

    public LightModeEvent(boolean z2, boolean z5, byte b3, byte b5) {
        super(z2, z5, b3, b5, !z5);
    }

    @JvmStatic
    public static final void sendFail(boolean z2, byte b3, byte b5) {
        f77395i.a(z2, b3, b5);
    }

    @JvmStatic
    public static final void sendSuc(boolean z2, byte b3, byte b5, @Nullable LightModeInfo lightModeInfo) {
        f77395i.c(z2, b3, b5, lightModeInfo);
    }

    @JvmStatic
    public static final void sendWriteResult(boolean z2, byte b3, byte b5, @Nullable LightModeInfo lightModeInfo) {
        f77395i.d(z2, b3, b5, lightModeInfo);
    }

    public final boolean h() {
        return this.f77397h;
    }

    @Nullable
    public final LightModeInfo i() {
        return this.f77396g;
    }

    public final void j(boolean z2) {
        this.f77397h = z2;
    }

    public final void k(@Nullable LightModeInfo lightModeInfo) {
        this.f77396g = lightModeInfo;
    }
}