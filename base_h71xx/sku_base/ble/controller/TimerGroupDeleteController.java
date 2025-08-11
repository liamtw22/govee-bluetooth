package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class TimerGroupDeleteController extends AbsSingleController {
    private int f;

    public TimerGroupDeleteController(int i2) {
        super(true);
        this.f = i2;
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        TimerGroupDeleteEvent.f78613i.a(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return BleProtocolConstants.f77953a.l1();
    }

    @Override // com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        return true;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        return new byte[]{(byte) this.f};
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        TimerGroupDeleteEvent.f78613i.b(z2, getCommandType(), getProType(), this.f, true);
        return true;
    }

    public final int v() {
        return this.f;
    }

    public final void w(int i2) {
        this.f = i2;
    }
}