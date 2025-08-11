package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nLightUVCController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LightUVCController.kt\ncom/govee/base_h71xx/sku_base/ble/controller/LightUVCController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n1#2:73\n*E\n"})
/* loaded from: classes9.dex */
public final class LightUVCController extends AbsSingleController {
    private int f;

    public LightUVCController() {
        this(0, 1, null);
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        LightUVCEvent.f78572h.a(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return BleProtocolConstants.f77953a.c0();
    }

    @Override // com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        if (bArr != null) {
            if (bArr.length == 0) {
                bArr = null;
            }
            if (bArr != null) {
                LightUVCEvent.f78572h.b(isWrite(), getCommandType(), getProType(), BleUtil.getUnsignedByte(bArr[0]));
            }
        }
        return true;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        return new byte[]{(byte) this.f};
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        LightUVCEvent.f78572h.c(z2, getCommandType(), getProType(), this.f);
        return true;
    }

    public final int v() {
        return this.f;
    }

    public final void w(int i2) {
        this.f = i2;
    }

    public LightUVCController(int i2) {
        super(i2 != -1);
        this.f = i2;
    }

    public /* synthetic */ LightUVCController(int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? -1 : i2);
    }
}