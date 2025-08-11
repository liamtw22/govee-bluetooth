package com.govee.base_h71xx.sku_base.chart.readData.ble;

import com.govee.base2light.ble.controller.AbsOnlyWriteSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class ControllerHeartPrepare extends AbsOnlyWriteSingleController {
    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        EventReadDataPrepare.f78946g.a(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return BleProtocolConstants.O1;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        return new byte[]{2};
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        EventReadDataPrepare.f78946g.b(z2, getCommandType(), getProType());
        return z2;
    }
}