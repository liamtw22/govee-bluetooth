package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.sku_base.adjust.component.bean.TimerInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nTimerGroupController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimerGroupController.kt\ncom/govee/base_h71xx/sku_base/ble/controller/TimerGroupController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,88:1\n1#2:89\n*E\n"})
/* loaded from: classes9.dex */
public final class TimerGroupController extends AbsSingleController {
    private int f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private TimerInfo f78610g;

    public /* synthetic */ TimerGroupController(int i2, TimerInfo timerInfo, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i3 & 2) != 0 ? null : timerInfo);
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        TimerGroupEvent.f78616i.a(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return BleProtocolConstants.f77953a.k1();
    }

    @Override // com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        if (bArr != null) {
            if (bArr.length == 0) {
                bArr = null;
            }
            if (bArr != null) {
                TimerGroupEvent.f78616i.b(isWrite(), getCommandType(), getProType(), TimerInfo.Companion.c(bArr));
            }
        }
        return true;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] q() {
        return new byte[]{(byte) this.f};
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        TimerInfo timerInfo = this.f78610g;
        return timerInfo != null ? new byte[]{(byte) timerInfo.getGroup(), timerInfo.getEnableAndSwitch(), (byte) timerInfo.getHour(), (byte) timerInfo.getMin(), timerInfo.getRepeat()} : new byte[0];
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        TimerGroupEvent.f78616i.c(z2, getCommandType(), getProType(), this.f, this.f78610g);
        return true;
    }

    public final int v() {
        return this.f;
    }

    @Nullable
    public final TimerInfo w() {
        return this.f78610g;
    }

    public final void x(int i2) {
        this.f = i2;
    }

    public final void y(@Nullable TimerInfo timerInfo) {
        this.f78610g = timerInfo;
    }

    public TimerGroupController(int i2, @Nullable TimerInfo timerInfo) {
        super(timerInfo != null);
        this.f = i2;
        this.f78610g = timerInfo;
    }
}