package com.govee.base_h71xx.airBind71xx.viewModel;

import com.govee.base_h71xx.airBind71xx.config.IAirBindConfig;
import com.govee.base_h71xx.sku_base.ble.controller.BindTemperatureController;
import com.govee.ctlchannel.message.Gmsg4Controller;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class AirBindShareVmV1$registerBindDevListener$1$msg$1 extends Gmsg4Controller<Object> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AirBindShareVmV1$registerBindDevListener$1$msg$1(AirBindShareVmV1 airBindShareVmV1, BindTemperatureController bindTemperatureController) {
        super(bindTemperatureController, null, 2, null);
        IAirBindConfig iAirBindConfig = null;
        IAirBindConfig iAirBindConfig2 = airBindShareVmV1.P;
        if (iAirBindConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkuConfig");
        } else {
            iAirBindConfig = iAirBindConfig2;
        }
        e0(iAirBindConfig.isMultiSync());
    }

    @Override // com.govee.ctlchannel.message.GMessage, com.govee.ctlchannel.req.IReq
    public byte[] checkSameHeadBytesIot() {
        return getSendBytes().length == 0 ? new byte[0] : ArraysKt.plus(ArraysKt.plus(new byte[0], (byte) -86), (byte) 8);
    }
}