package com.govee.base_h71xx.sku_base.chart.readData.ble;

import com.govee.base2light.ble.comm.AbsNotifyParse;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class DataQueryingNotifyParse extends AbsNotifyParse {
    @Override // com.govee.base2light.ble.comm.AbsNotifyParse
    protected byte c() {
        return (byte) 2;
    }

    @Override // com.govee.base2light.ble.comm.AbsNotifyParse
    protected void e(@NotNull byte[] bytes17) {
        Intrinsics.checkNotNullParameter(bytes17, "bytes17");
        EventDataQuerying.f78945a.a();
    }
}