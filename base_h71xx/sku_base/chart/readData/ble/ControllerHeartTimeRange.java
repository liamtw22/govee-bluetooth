package com.govee.base_h71xx.sku_base.chart.readData.ble;

import com.govee.base2home.pact.BleUtil;
import com.govee.base2light.ble.controller.AbsOnlyWriteSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class ControllerHeartTimeRange extends AbsOnlyWriteSingleController {
    private final int f;

    /* renamed from: g, reason: collision with root package name */
    private final int f78942g;

    public ControllerHeartTimeRange(int i2, int i3) {
        this.f = i2;
        this.f78942g = i3;
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        EventThDataReadTimeRange.f78947g.a(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return BleProtocolConstants.O1;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        byte[] signedBytesFor2 = BleUtil.getSignedBytesFor2(this.f, true);
        byte[] signedBytesFor22 = BleUtil.getSignedBytesFor2(this.f78942g, true);
        return new byte[]{1, signedBytesFor2[0], signedBytesFor2[1], signedBytesFor22[0], signedBytesFor22[1]};
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        EventThDataReadTimeRange.f78947g.b(z2, getCommandType(), getProType());
        return true;
    }
}