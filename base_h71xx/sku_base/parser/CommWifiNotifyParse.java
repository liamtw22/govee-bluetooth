package com.govee.base_h71xx.sku_base.parser;

import com.govee.base2light.ac.EventNotifyWifiConnect;
import com.govee.base2light.ble.comm.AbsNotifyParse;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class CommWifiNotifyParse extends AbsNotifyParse {
    @Override // com.govee.base2light.ble.comm.AbsNotifyParse
    protected byte c() {
        return (byte) 17;
    }

    @Override // com.govee.base2light.ble.comm.AbsNotifyParse
    protected void e(@NotNull byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        EventNotifyWifiConnect.sendEventWifiConnect(value[0] == 0);
    }
}