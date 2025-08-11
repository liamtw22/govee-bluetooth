package com.govee.base_h71xx.light71xx.controller;

import com.govee.base2kt.utils.BleUtils;
import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.light71xx.model.LightModeInfo;
import com.govee.base_h71xx.light71xx.model.LightSubCmd;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nLightRgbController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LightRgbController.kt\ncom/govee/base_h71xx/light71xx/controller/LightRgbController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,118:1\n1#2:119\n*E\n"})
/* loaded from: classes9.dex */
public final class LightRgbController extends AbsSingleController {

    @Nullable
    private LightModeInfo f;

    public LightRgbController() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        LightModeEvent.f77395i.a(isWrite(), getCommandType(), getProType());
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
                if (BleUtils.f35496a.H(bArr[0]) == LightSubCmd.f77585b.a()) {
                    LightModeEvent.f77395i.c(false, getCommandType(), getProType(), LightModeInfo.f77579i.b(bArr, 1));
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
        return new byte[]{(byte) LightSubCmd.f77585b.a()};
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        LightModeInfo lightModeInfo = this.f;
        if (lightModeInfo == null) {
            return new byte[0];
        }
        LightModeInfo.Companion companion = LightModeInfo.f77579i;
        Intrinsics.checkNotNull(lightModeInfo);
        return companion.a(lightModeInfo);
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        LightModeEvent.f77395i.d(true, getCommandType(), getProType(), this.f);
        return true;
    }

    public /* synthetic */ LightRgbController(LightModeInfo lightModeInfo, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : lightModeInfo);
    }

    public LightRgbController(@Nullable LightModeInfo lightModeInfo) {
        super(lightModeInfo != null);
        this.f = lightModeInfo;
    }
}