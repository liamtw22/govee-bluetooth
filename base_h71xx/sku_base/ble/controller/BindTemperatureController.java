package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.sku_base.ble.controller.BindTemperatureEvent;
import com.govee.base_h71xx.utils.ByteUtilsKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBindTemperatureController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BindTemperatureController.kt\ncom/govee/base_h71xx/sku_base/ble/controller/BindTemperatureController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n1#2:116\n*E\n"})
/* loaded from: classes9.dex */
public final class BindTemperatureController extends AbsSingleController {

    @NotNull
    private String f;

    public BindTemperatureController() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        BindTemperatureEvent.f78539j.a(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return BleProtocolConstants.f77953a.A();
    }

    @Override // com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        if (bArr != null) {
            if ((!(bArr.length == 0) ? bArr : null) != null) {
                byte[] bArrCopyOfRange = ArraysKt.copyOfRange(bArr, 0, 6);
                BindTemperatureEvent.Companion companion = BindTemperatureEvent.f78539j;
                boolean zIsWrite = isWrite();
                byte commandType = getCommandType();
                byte proType = getProType();
                String addressBytes = BleUtil.toAddressBytes(bArrCopyOfRange, false);
                Intrinsics.checkNotNullExpressionValue(addressBytes, "toAddressBytes(...)");
                companion.c(zIsWrite, commandType, proType, addressBytes, BleUtil.getSignedInt(bArrCopyOfRange, false) != 0);
            }
        }
        return true;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        return ByteUtilsKt.macGetReverseByteArray(this.f);
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        BindTemperatureEvent.f78539j.d(isWrite(), getCommandType(), getProType(), this.f);
        return true;
    }

    @NotNull
    public final String v() {
        return this.f;
    }

    public final void w(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindTemperatureController(@NotNull String mac) {
        super(mac.length() > 0);
        Intrinsics.checkNotNullParameter(mac, "mac");
        this.f = mac;
    }

    public /* synthetic */ BindTemperatureController(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str);
    }
}