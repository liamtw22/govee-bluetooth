package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class UnbindTemperatureController extends AbsSingleController {
    public UnbindTemperatureController() {
        super(true);
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        UnBindTemperatureEvent.f78623g.a(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return BleProtocolConstants.f77953a.m1();
    }

    @Override // com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        return true;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        return new byte[0];
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        UnBindTemperatureEvent.f78623g.b(z2, getCommandType(), getProType());
        return true;
    }
}