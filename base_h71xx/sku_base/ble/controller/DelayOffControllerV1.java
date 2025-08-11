package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.sku_base.adjust.component.bean.DelayOffInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nDelayOffControllerV1.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DelayOffControllerV1.kt\ncom/govee/base_h71xx/sku_base/ble/controller/DelayOffControllerV1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1#2:51\n*E\n"})
/* loaded from: classes9.dex */
public final class DelayOffControllerV1 extends AbsSingleController {
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private final int f78553g;

    /* JADX WARN: Illegal instructions before constructor call */
    public DelayOffControllerV1() {
        int i2 = 0;
        this(i2, i2, 3, null);
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        DelayOffEvent.f78554i.a(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return BleProtocolConstants.f77953a.G();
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
        byte[] signedBytesFor2 = BleUtil.getSignedBytesFor2(this.f78553g, true);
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
        DelayOffEvent.f78554i.d(z2, getCommandType(), getProType(), this.f, this.f78553g);
        return true;
    }

    public final int v() {
        return this.f78553g;
    }

    public final int w() {
        return this.f;
    }

    public final void x(int i2) {
        this.f = i2;
    }

    public /* synthetic */ DelayOffControllerV1(int i2, int i3, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? -1 : i2, (i5 & 2) != 0 ? 0 : i3);
    }

    public DelayOffControllerV1(int i2, int i3) {
        super(i2 != -1);
        this.f = i2;
        this.f78553g = i3;
    }
}