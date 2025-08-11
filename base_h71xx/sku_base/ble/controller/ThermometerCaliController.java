package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsOnlyWriteSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.utils.ByteUtilsKt;
import com.govee.base_h71xx.utils.UtlisKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class ThermometerCaliController extends AbsOnlyWriteSingleController {
    private boolean f;

    /* renamed from: g, reason: collision with root package name */
    private int f78604g;

    public ThermometerCaliController(boolean z2, int i2) {
        this.f = z2;
        this.f78604g = i2;
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        ThermometerCaliEvent.f78605g.a(true, getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return BleProtocolConstants.f77953a.i1();
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        byte bP0 = this.f ? BleProtocolConstants.f77953a.P0() : BleProtocolConstants.f77953a.R0();
        byte[] intToBytes = ByteUtilsKt.getIntToBytes(this.f78604g, true);
        String TAG = this.f45814a;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        UtlisKt.logi(TAG, "translateWriteValue:" + this.f78604g + " ");
        return new byte[]{bP0, intToBytes[0], intToBytes[1]};
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        ThermometerCaliEvent.f78605g.b(z2, getCommandType(), getProType());
        return true;
    }

    public final int v() {
        return this.f78604g;
    }

    public final void w(int i2) {
        this.f78604g = i2;
    }
}