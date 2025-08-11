package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.utils.UtlisKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nHumidityCaliController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HumidityCaliController.kt\ncom/govee/base_h71xx/sku_base/ble/controller/HumidityCaliController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1#2:91\n*E\n"})
/* loaded from: classes9.dex */
public final class HumidityCaliController extends AbsSingleController {
    private boolean f;

    /* renamed from: g, reason: collision with root package name */
    private int f78561g;

    public HumidityCaliController() {
        this(false, 0, false, 7, null);
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        HumidityCaliEvent.f78562i.a(true, getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return BleProtocolConstants.f77953a.i1();
    }

    @Override // com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        if (bArr != null) {
            if (bArr.length == 0) {
                bArr = null;
            }
            if (bArr != null) {
                HumidityCaliEvent.f78562i.b(isWrite(), getCommandType(), getProType(), BleUtil.getUnsignedByte(bArr[1]) == BleProtocolConstants.f77953a.Q0(), BleUtil.getSignedShort(bArr[2], bArr[3]));
            }
        }
        return true;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        int iQ0 = this.f ? BleProtocolConstants.f77953a.Q0() : BleProtocolConstants.f77953a.S0();
        byte[] signedBytesFor2 = BleUtil.getSignedBytesFor2(this.f78561g, true);
        String TAG = this.f45814a;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        UtlisKt.logi(TAG, "translateWriteValue:" + this.f78561g + " ");
        return new byte[]{BleProtocolConstants.f77953a.P0(), (byte) iQ0, signedBytesFor2[0], signedBytesFor2[1]};
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        HumidityCaliEvent.f78562i.c(z2, getCommandType(), getProType(), this.f, this.f78561g);
        return true;
    }

    public final int v() {
        return this.f78561g;
    }

    public final boolean w() {
        return this.f;
    }

    public final void x(boolean z2) {
        this.f = z2;
    }

    public final void y(int i2) {
        this.f78561g = i2;
    }

    public /* synthetic */ HumidityCaliController(boolean z2, int i2, boolean z5, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? true : z2, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? false : z5);
    }

    public HumidityCaliController(boolean z2, int i2, boolean z5) {
        super(z5);
        this.f = z2;
        this.f78561g = i2;
    }
}