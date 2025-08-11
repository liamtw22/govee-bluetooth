package com.govee.base_h71xx.sku_base.chart.readData.ble;

import com.govee.base2home.pact.BleUtil;
import com.govee.base2light.ble.comm.AbsNotifyParse;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class DataOverNotifyParse extends AbsNotifyParse {
    @Override // com.govee.base2light.ble.comm.AbsNotifyParse
    protected byte c() {
        return (byte) 1;
    }

    @Override // com.govee.base2light.ble.comm.AbsNotifyParse
    protected void e(@NotNull byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        byte[] bArr = new byte[2];
        System.arraycopy(value, 0, bArr, 0, 2);
        EventDataOver.f78943b.a(BleUtil.getSignedInt(bArr, true));
    }
}