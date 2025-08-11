package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.sku_base.adjust.component.bean.NotDisturbInfo;
import com.govee.base_h71xx.sku_base.ble.controller.NotDisturbEvent;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nNotDisturbControllerV1.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotDisturbControllerV1.kt\ncom/govee/base_h71xx/sku_base/ble/controller/NotDisturbControllerV1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
/* loaded from: classes9.dex */
public final class NotDisturbControllerV1 extends AbsSingleController {

    @Nullable
    private NotDisturbInfo f;

    public NotDisturbControllerV1() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        NotDisturbEvent.f78580i.a(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return BleProtocolConstants.f77953a.J0();
    }

    @Override // com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        if (bArr != null) {
            if ((!(bArr.length == 0) ? bArr : null) != null) {
                NotDisturbEvent.Companion companion = NotDisturbEvent.f78580i;
                boolean zIsWrite = isWrite();
                byte commandType = getCommandType();
                byte proType = getProType();
                NotDisturbInfo notDisturbInfo = new NotDisturbInfo(false, false, 0, 0, 0, 0, 63, null);
                boolean z2 = bArr[5] == 1;
                notDisturbInfo.setEnable(bArr[0] == 1);
                notDisturbInfo.setForever(z2);
                if (BleUtil.getSignedInt(new byte[]{bArr[1], bArr[2], bArr[3], bArr[4]}) == -1) {
                    notDisturbInfo.setStartHour(0);
                    notDisturbInfo.setStartMin(0);
                    notDisturbInfo.setEndHour(23);
                    notDisturbInfo.setEndMin(59);
                } else {
                    notDisturbInfo.setStartHour(BleUtil.getUnsignedByte(bArr[1]));
                    notDisturbInfo.setStartMin(BleUtil.getUnsignedByte(bArr[2]));
                    notDisturbInfo.setEndHour(BleUtil.getUnsignedByte(bArr[3]));
                    notDisturbInfo.setEndMin(BleUtil.getUnsignedByte(bArr[4]));
                }
                Unit unit = Unit.f141676a;
                companion.c(zIsWrite, commandType, proType, notDisturbInfo);
            }
        }
        return true;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        NotDisturbInfo notDisturbInfo = this.f;
        if (notDisturbInfo == null) {
            return new byte[0];
        }
        return new byte[]{notDisturbInfo.isEnable(), (byte) notDisturbInfo.getStartHour(), (byte) notDisturbInfo.getStartMin(), (byte) notDisturbInfo.getEndHour(), (byte) notDisturbInfo.getEndMin(), notDisturbInfo.isForever()};
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        NotDisturbEvent.Companion companion = NotDisturbEvent.f78580i;
        byte commandType = getCommandType();
        byte proType = getProType();
        NotDisturbInfo notDisturbInfo = this.f;
        Intrinsics.checkNotNull(notDisturbInfo);
        companion.d(z2, commandType, proType, notDisturbInfo);
        return true;
    }

    public /* synthetic */ NotDisturbControllerV1(NotDisturbInfo notDisturbInfo, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : notDisturbInfo);
    }

    public NotDisturbControllerV1(@Nullable NotDisturbInfo notDisturbInfo) {
        super(notDisturbInfo != null);
        this.f = notDisturbInfo;
    }
}