package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2home.pact.BleUtil;
import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nShakeController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShakeController.kt\ncom/govee/base_h71xx/sku_base/ble/controller/ShakeController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,85:1\n1#2:86\n*E\n"})
/* loaded from: classes9.dex */
public final class ShakeController extends AbsSingleController {
    private boolean f;

    /* JADX WARN: Illegal instructions before constructor call */
    public ShakeController() {
        boolean z2 = false;
        this(z2, z2, 3, null);
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        ShakeEvent.f78589h.a(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return BleProtocolConstants.f77953a.D();
    }

    @Override // com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        if (bArr != null) {
            if (bArr.length == 0) {
                bArr = null;
            }
            if (bArr != null) {
                ShakeEvent.f78589h.b(isWrite(), getCommandType(), getProType(), BleUtil.getUnsignedByte(bArr[1]) == 1);
            }
        }
        return true;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] q() {
        return new byte[]{BleProtocolConstants.f77953a.d()};
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        return new byte[]{BleProtocolConstants.f77953a.d(), this.f ? BleProtocolConstants.f77953a.N() : BleProtocolConstants.f77953a.M()};
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        ShakeEvent.f78589h.c(z2, getCommandType(), getProType(), this.f);
        return true;
    }

    public final boolean v() {
        return this.f;
    }

    public final void w(boolean z2) {
        this.f = z2;
    }

    public /* synthetic */ ShakeController(boolean z2, boolean z5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? false : z5);
    }

    public ShakeController(boolean z2, boolean z5) {
        super(z5);
        this.f = z2;
    }
}