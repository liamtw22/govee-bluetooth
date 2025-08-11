package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.ble.controller.AbsOnlyReadSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nGetThermometerController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetThermometerController.kt\ncom/govee/base_h71xx/sku_base/ble/controller/GetThermometerController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1#2:77\n*E\n"})
/* loaded from: classes9.dex */
public final class GetThermometerController extends AbsOnlyReadSingleController {
    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        GetThermometerEvent.f78557j.a(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return BleProtocolConstants.f77953a.P();
    }

    @Override // com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        if (bArr != null) {
            byte[] bArr2 = !(bArr.length == 0) ? bArr : null;
            if (bArr2 != null) {
                GetThermometerEvent.f78557j.b(false, getCommandType(), getProType(), BleUtil.getSignedInt(new byte[]{bArr[1], bArr[2], bArr[3]}, true), bArr2[0] == 1, bArr2[4]);
            }
        }
        return true;
    }
}