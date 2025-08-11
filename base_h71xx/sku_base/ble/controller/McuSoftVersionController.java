package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.ble.controller.AbsOnlyReadSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.sku_base.ble.controller.McuSoftVersionEvent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nMcuSoftVersionController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuSoftVersionController.kt\ncom/govee/base_h71xx/sku_base/ble/controller/McuSoftVersionController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,62:1\n1#2:63\n*E\n"})
/* loaded from: classes9.dex */
public final class McuSoftVersionController extends AbsOnlyReadSingleController {
    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        McuSoftVersionEvent.f78578h.a(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return BleProtocolConstants.f77953a.J();
    }

    @Override // com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        boolean z2 = bArr != null && bArr[0] == BleProtocolConstants.f77953a.L();
        if (z2 && bArr != null) {
            if ((!(bArr.length == 0) ? bArr : null) != null) {
                String strData = BleUtil.getStrData(bArr);
                McuSoftVersionEvent.Companion companion = McuSoftVersionEvent.f78578h;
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
        return new byte[]{BleProtocolConstants.f77953a.L()};
    }
}