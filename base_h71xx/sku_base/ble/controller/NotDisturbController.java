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

@SourceDebugExtension({"SMAP\nNotDisturbController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotDisturbController.kt\ncom/govee/base_h71xx/sku_base/ble/controller/NotDisturbController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n1#2:142\n*E\n"})
/* loaded from: classes9.dex */
public final class NotDisturbController extends AbsSingleController {

    @Nullable
    private NotDisturbInfo f;

    public NotDisturbController() {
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
        byte[] bArr2 = bArr;
        if (bArr2 != null) {
            if (bArr2.length == 0) {
                bArr2 = null;
            }
            if (bArr2 != null) {
                NotDisturbEvent.Companion companion = NotDisturbEvent.f78580i;
                boolean zIsWrite = isWrite();
                byte commandType = getCommandType();
                byte proType = getProType();
                NotDisturbInfo notDisturbInfo = new NotDisturbInfo(false, false, 0, 0, 0, 0, 63, null);
                byte b3 = bArr2[0];
                BleProtocolConstants bleProtocolConstants = BleProtocolConstants.f77953a;
                notDisturbInfo.setEnable(b3 == bleProtocolConstants.M0());
                notDisturbInfo.setForever(bArr2[1] == bleProtocolConstants.L0());
                if (notDisturbInfo.isForever()) {
                    notDisturbInfo.setStartHour(0);
                    notDisturbInfo.setStartMin(0);
                    notDisturbInfo.setEndHour(23);
                    notDisturbInfo.setEndMin(59);
                } else {
                    notDisturbInfo.setStartHour(BleUtil.getUnsignedByte(bArr2[1]));
                    notDisturbInfo.setStartMin(BleUtil.getUnsignedByte(bArr2[2]));
                    notDisturbInfo.setEndHour(BleUtil.getUnsignedByte(bArr2[3]));
                    notDisturbInfo.setEndMin(BleUtil.getUnsignedByte(bArr2[4]));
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
        byte bM0 = notDisturbInfo.isEnable() ? BleProtocolConstants.f77953a.M0() : BleProtocolConstants.f77953a.K0();
        if (!notDisturbInfo.isForever()) {
            return new byte[]{bM0, (byte) notDisturbInfo.getStartHour(), (byte) notDisturbInfo.getStartMin(), (byte) notDisturbInfo.getEndHour(), (byte) notDisturbInfo.getEndMin()};
        }
        BleProtocolConstants bleProtocolConstants = BleProtocolConstants.f77953a;
        return new byte[]{bM0, bleProtocolConstants.L0(), bleProtocolConstants.L0(), bleProtocolConstants.L0(), bleProtocolConstants.L0()};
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

    @Nullable
    public final NotDisturbInfo v() {
        return this.f;
    }

    public final void w(@Nullable NotDisturbInfo notDisturbInfo) {
        this.f = notDisturbInfo;
    }

    public /* synthetic */ NotDisturbController(NotDisturbInfo notDisturbInfo, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : notDisturbInfo);
    }

    public NotDisturbController(@Nullable NotDisturbInfo notDisturbInfo) {
        super(notDisturbInfo != null);
        this.f = notDisturbInfo;
    }
}