package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.sku_base.adjust.component.bean.TimerInfoV2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nTimerGroupControllerV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimerGroupControllerV2.kt\ncom/govee/base_h71xx/sku_base/ble/controller/TimerGroupControllerV2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
/* loaded from: classes9.dex */
public final class TimerGroupControllerV2 extends AbsSingleController {
    private int f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private TimerInfoV2 f78611g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f78612h;

    public /* synthetic */ TimerGroupControllerV2(int i2, TimerInfoV2 timerInfoV2, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i3 & 2) != 0 ? null : timerInfoV2, (i3 & 4) != 0 ? false : z2);
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        TimerGroupEventV2.f78619i.a(isWrite(), getCommandType(), getProType());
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
                TimerGroupEventV2.f78619i.b(isWrite(), getCommandType(), getProType(), TimerInfoV2.Companion.c(bArr, this.f78612h));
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
        TimerInfoV2 timerInfoV2 = this.f78611g;
        return timerInfoV2 != null ? new byte[]{(byte) timerInfoV2.getGroup(), timerInfoV2.getEnableAndSwitch(), (byte) timerInfoV2.getHour(), (byte) timerInfoV2.getMin(), timerInfoV2.getRepeat(), (byte) timerInfoV2.getMode(), (byte) timerInfoV2.getModeValue(), (byte) timerInfoV2.isSwitchComfortable()} : new byte[0];
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        TimerGroupEventV2.f78619i.c(true, getCommandType(), getProType(), this.f, this.f78611g);
        return true;
    }

    public final int v() {
        return this.f;
    }

    @Nullable
    public final TimerInfoV2 w() {
        return this.f78611g;
    }

    public final boolean x() {
        return this.f78612h;
    }

    public final void y(int i2) {
        this.f = i2;
    }

    public final void z(@Nullable TimerInfoV2 timerInfoV2) {
        this.f78611g = timerInfoV2;
    }

    public TimerGroupControllerV2(int i2, @Nullable TimerInfoV2 timerInfoV2, boolean z2) {
        super(timerInfoV2 != null);
        this.f = i2;
        this.f78611g = timerInfoV2;
        this.f78612h = z2;
    }
}