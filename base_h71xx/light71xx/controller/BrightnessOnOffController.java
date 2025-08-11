package com.govee.base_h71xx.light71xx.controller;

import com.govee.base2kt.utils.BleUtils;
import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.light71xx.model.BrightnessOnOff;
import com.govee.base_h71xx.light71xx.model.LightSubCmd;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBrightnessOnOffController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BrightnessOnOffController.kt\ncom/govee/base_h71xx/light71xx/controller/BrightnessOnOffController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n1#2:128\n*E\n"})
/* loaded from: classes9.dex */
public final class BrightnessOnOffController extends AbsSingleController {

    @Nullable
    private final BrightnessOnOff f;

    public BrightnessOnOffController() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        BrightnessOnOffEvent.f77391i.a(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return BleProtocolConstants.f77953a.b0();
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController, com.govee.base2light.ble.controller.IController
    public byte getProType() {
        return isWrite() ? BleProtocolConstants.f77953a.v1() : BleProtocolConstants.f77953a.O0();
    }

    @Override // com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        if (bArr != null) {
            if ((!(bArr.length == 0) ? bArr : null) != null) {
                if (BleUtils.f35496a.H(bArr[0]) == LightSubCmd.f77585b.b()) {
                    BrightnessOnOffEvent.f77391i.c(false, getCommandType(), getProType(), BrightnessOnOff.f77571h.b(bArr, 1));
                } else {
                    c();
                }
            }
        }
        return true;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] q() {
        return new byte[]{(byte) LightSubCmd.f77585b.b()};
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        BrightnessOnOff.Companion companion = BrightnessOnOff.f77571h;
        BrightnessOnOff brightnessOnOff = this.f;
        Intrinsics.checkNotNull(brightnessOnOff);
        return companion.a(brightnessOnOff);
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        BrightnessOnOff brightnessOnOff = this.f;
        if (brightnessOnOff != null) {
            BrightnessOnOffEvent.f77391i.d(true, getCommandType(), getProType(), brightnessOnOff);
        }
        return true;
    }

    public /* synthetic */ BrightnessOnOffController(BrightnessOnOff brightnessOnOff, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : brightnessOnOff);
    }

    public BrightnessOnOffController(@Nullable BrightnessOnOff brightnessOnOff) {
        super(brightnessOnOff != null);
        this.f = brightnessOnOff;
    }
}