package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.sku_base.adjust.component.bean.NotDisturbInfo;
import com.govee.base_h71xx.sku_base.ble.controller.IndicatorLightEventV2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nIndicatorLightControllerV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IndicatorLightControllerV2.kt\ncom/govee/base_h71xx/sku_base/ble/controller/IndicatorLightControllerV2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,106:1\n1#2:107\n*E\n"})
/* loaded from: classes9.dex */
public final class IndicatorLightControllerV2 extends AbsSingleController {

    @Nullable
    private NotDisturbInfo f;

    /* renamed from: g, reason: collision with root package name */
    private final byte f78565g;

    public IndicatorLightControllerV2() {
        this(null, (byte) 0, 3, 0 == true ? 1 : 0);
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        IndicatorLightEventV2.f78568h.a(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return this.f78565g;
    }

    @Override // com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        if (bArr != null) {
            if (bArr.length == 0) {
                bArr = null;
            }
            if (bArr != null) {
                IndicatorLightEventV2.f78568h.b(isWrite(), getCommandType(), getProType(), NotDisturbInfo.Companion.a(bArr));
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
        IndicatorLightEventV2.Companion companion = IndicatorLightEventV2.f78568h;
        byte commandType = getCommandType();
        byte proType = getProType();
        NotDisturbInfo notDisturbInfo = this.f;
        Intrinsics.checkNotNull(notDisturbInfo);
        companion.c(z2, commandType, proType, notDisturbInfo);
        return true;
    }

    public final byte v() {
        return this.f78565g;
    }

    public /* synthetic */ IndicatorLightControllerV2(NotDisturbInfo notDisturbInfo, byte b3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : notDisturbInfo, (i2 & 2) != 0 ? BleProtocolConstants.f77953a.Y() : b3);
    }

    public IndicatorLightControllerV2(@Nullable NotDisturbInfo notDisturbInfo, byte b3) {
        super(notDisturbInfo != null);
        this.f = notDisturbInfo;
        this.f78565g = b3;
    }
}