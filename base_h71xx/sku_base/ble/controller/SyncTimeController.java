package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.ble.controller.AbsOnlyWriteSingleController;
import com.govee.base2light.ble.controller.EventSyncTime;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.util.TimeZoneUtil;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class SyncTimeController extends AbsOnlyWriteSingleController {
    private long f = System.currentTimeMillis() / 1000;

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        EventSyncTime.sendWriteResult(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return BleProtocolConstants.f77953a.h1();
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        byte[] bArr = new byte[7];
        int timeOffset = TimeZoneUtil.getTimeOffset();
        int timeOffset4Minute = TimeZoneUtil.getTimeOffset4Minute();
        byte[] signedBytesFor4 = BleUtil.getSignedBytesFor4(this.f, true);
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f45814a, "0xb5 timestamp" + this.f);
        }
        System.arraycopy(signedBytesFor4, 0, bArr, 0, signedBytesFor4.length);
        bArr[4] = 1;
        bArr[5] = (byte) timeOffset;
        bArr[6] = (byte) timeOffset4Minute;
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f45814a, "translateWrite() hourOffset = " + timeOffset + " ; minuteOffset = " + timeOffset4Minute);
        }
        return bArr;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        EventSyncTime.sendWriteResult(z2, getCommandType(), getProType());
        return true;
    }
}