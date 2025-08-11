package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.sku_base.adjust.component.bean.DelayOffInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nDelayOffController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DelayOffController.kt\ncom/govee/base_h71xx/sku_base/ble/controller/DelayOffController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,116:1\n1#2:117\n*E\n"})
/* loaded from: classes9.dex */
public final class DelayOffController extends AbsSingleController {
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private final int f78552g;

    /* JADX WARN: Illegal instructions before constructor call */
    public DelayOffController() {
        int i2 = 0;
        this(i2, i2, 3, null);
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        DelayOffEvent.f78554i.a(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return BleProtocolConstants.f77953a.F();
    }

    @Override // com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        if (bArr != null) {
            if (bArr.length == 0) {
                bArr = null;
            }
            if (bArr != null) {
                DelayOffEvent.f78554i.c(isWrite(), getCommandType(), getProType(), DelayOffInfo.Companion.a(bArr));
            }
        }
        return true;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        byte[] signedBytesFor2 = BleUtil.getSignedBytesFor2(this.f78552g, true);
        byte[] bArr = new byte[3];
        int i2 = 0;
        bArr[0] = (byte) this.f;
        bArr[1] = 0;
        bArr[2] = 0;
        if (signedBytesFor2.length == 2) {
            int length = signedBytesFor2.length;
            while (i2 < length) {
                int i3 = i2 + 1;
                bArr[i3] = signedBytesFor2[i2];
                i2 = i3;
            }
        }
        return bArr;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        DelayOffEvent.f78554i.d(z2, getCommandType(), getProType(), this.f, this.f78552g);
        return true;
    }

    public final int v() {
        return this.f78552g;
    }

    public final int w() {
        return this.f;
    }

    public final void x(int i2) {
        this.f = i2;
    }

    public /* synthetic */ DelayOffController(int i2, int i3, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? -1 : i2, (i5 & 2) != 0 ? 0 : i3);
    }

    public DelayOffController(int i2, int i3) {
        super(i2 != -1);
        this.f = i2;
        this.f78552g = i3;
    }
}