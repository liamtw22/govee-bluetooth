package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.ble.controller.AbsOnlyReadSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.sku_base.ble.controller.McuHardVersionEvent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nMcuHardVersionController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuHardVersionController.kt\ncom/govee/base_h71xx/sku_base/ble/controller/McuHardVersionController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,63:1\n1#2:64\n*E\n"})
/* loaded from: classes9.dex */
public final class McuHardVersionController extends AbsOnlyReadSingleController {
    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        McuHardVersionEvent.f78576h.a(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return BleProtocolConstants.f77953a.J();
    }

    @Override // com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        boolean z2 = bArr != null && bArr[0] == BleProtocolConstants.f77953a.K();
        if (z2 && bArr != null) {
            if ((!(bArr.length == 0) ? bArr : null) != null) {
                String strData = BleUtil.getStrData(bArr);
                McuHardVersionEvent.Companion companion = McuHardVersionEvent.f78576h;
                boolean zIsWrite = isWrite();
                byte commandType = getCommandType();
                byte proType = getProType();
                Intrinsics.checkNotNull(strData);
                companion.b(zIsWrite, commandType, proType, strData);
            }
        }
        return z2;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] q() {
        return new byte[]{BleProtocolConstants.f77953a.K()};
    }
}