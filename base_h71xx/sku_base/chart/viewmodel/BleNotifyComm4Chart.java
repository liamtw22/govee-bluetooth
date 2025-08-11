package com.govee.base_h71xx.sku_base.chart.viewmodel;

import com.govee.base2light.ble.comm.AbsNotifyParse;
import com.govee.base2light.ble.comm.INotify;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.sku_base.chart.readData.ble.ChartNotifyParser;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class BleNotifyComm4Chart implements INotify {
    private final byte a() {
        return (byte) -18;
    }

    private final List<AbsNotifyParse> b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ChartNotifyParser());
        return arrayList;
    }

    @Override // com.govee.base2light.ble.comm.INotify
    @NotNull
    public UUID getServiceUuid() {
        UUID uuidFromString = UUID.fromString(BleProtocolConstants.F2);
        Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(...)");
        return uuidFromString;
    }

    @Override // com.govee.base2light.ble.comm.INotify
    public void parse(@Nullable byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return;
        }
        if (a() == bArr[0]) {
            byte b3 = bArr[1];
            for (AbsNotifyParse absNotifyParse : b()) {
                if (absNotifyParse.b(b3) && !(absNotifyParse instanceof ChartNotifyParser)) {
                    byte[] bArr2 = new byte[18];
                    System.arraycopy(bArr, 1, bArr2, 0, 18);
                    absNotifyParse.d(bArr2);
                    return;
                } else if (absNotifyParse instanceof ChartNotifyParser) {
                    absNotifyParse.d(bArr);
                    return;
                }
            }
        }
    }
}