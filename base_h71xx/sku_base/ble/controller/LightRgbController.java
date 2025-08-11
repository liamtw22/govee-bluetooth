package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.sku_base.adjust.component.bean.LightRgbData;
import com.govee.base_h71xx.sku_base.ble.controller.LightRgbEvent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nLightRgbController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LightRgbController.kt\ncom/govee/base_h71xx/sku_base/ble/controller/LightRgbController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n1#2:94\n*E\n"})
/* loaded from: classes9.dex */
public final class LightRgbController extends AbsSingleController {

    @Nullable
    private LightRgbData f;

    public LightRgbController() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        LightRgbEvent.f78570h.a(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return BleProtocolConstants.f77953a.b0();
    }

    @Override // com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        if (bArr != null) {
            if (bArr.length == 0) {
                bArr = null;
            }
            if (bArr != null) {
                LightRgbEvent.f78570h.b(isWrite(), getCommandType(), getProType(), LightRgbData.Companion.a(bArr));
            }
        }
        return true;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        LightRgbData lightRgbData = this.f;
        if (lightRgbData == null) {
            return new byte[0];
        }
        byte b3 = lightRgbData.isLightOn() ? (byte) 1 : (byte) 0;
        byte brightness = lightRgbData.getBrightness() == 0 ? (byte) 1 : (byte) lightRgbData.getBrightness();
        byte[] signedBytesFor3 = BleUtil.getSignedBytesFor3(lightRgbData.getRgbValue(), true);
        byte[] bArr = new byte[5];
        bArr[0] = b3;
        bArr[1] = brightness;
        bArr[2] = 0;
        bArr[3] = 0;
        bArr[4] = 0;
        if (signedBytesFor3.length == 3) {
            int length = signedBytesFor3.length;
            for (int i2 = 0; i2 < length; i2++) {
                bArr[i2 + 2] = signedBytesFor3[i2];
            }
        }
        return bArr;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        LightRgbEvent.Companion companion = LightRgbEvent.f78570h;
        byte commandType = getCommandType();
        byte proType = getProType();
        LightRgbData lightRgbData = this.f;
        Intrinsics.checkNotNull(lightRgbData);
        companion.c(z2, commandType, proType, lightRgbData);
        return true;
    }

    @Nullable
    public final LightRgbData v() {
        return this.f;
    }

    public final void w(@Nullable LightRgbData lightRgbData) {
        this.f = lightRgbData;
    }

    public /* synthetic */ LightRgbController(LightRgbData lightRgbData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : lightRgbData);
    }

    public LightRgbController(@Nullable LightRgbData lightRgbData) {
        super(lightRgbData != null);
        this.f = lightRgbData;
    }
}