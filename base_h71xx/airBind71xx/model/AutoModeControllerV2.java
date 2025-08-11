package com.govee.base_h71xx.airBind71xx.model;

import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.airBind71xx.model.ModeAuto;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nAutoModeControllerV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoModeControllerV2.kt\ncom/govee/base_h71xx/airBind71xx/model/AutoModeControllerV2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,52:1\n1#2:53\n*E\n"})
/* loaded from: classes8.dex */
public final class AutoModeControllerV2 extends AbsSingleController {

    @Nullable
    private ModeAuto f;

    public AutoModeControllerV2() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        AutoModeEvent.f75988h.a(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return BleProtocolConstants.f77953a.d0();
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController, com.govee.base2light.ble.controller.IController
    public byte getProType() {
        return isWrite() ? BleProtocolConstants.f77953a.v1() : BleProtocolConstants.f77953a.O0();
    }

    @Override // com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        if (bArr != null) {
            if ((((bArr.length == 0) || bArr[0] != ((byte) BleProtocolConstants.f77953a.f0())) ? null : bArr) != null) {
                AutoModeEvent.f75988h.b(false, getCommandType(), getProType(), ModeAuto.f.g(bArr, 1));
            }
        }
        return true;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] q() {
        return new byte[]{(byte) BleProtocolConstants.f77953a.f0()};
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        byte[] bArr = {(byte) BleProtocolConstants.f77953a.f0()};
        ModeAuto.Companion companion = ModeAuto.f;
        ModeAuto modeAuto = this.f;
        Intrinsics.checkNotNull(modeAuto);
        return ArraysKt.plus(bArr, companion.c(modeAuto));
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        return true;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean t(boolean z2, @Nullable byte[] bArr) {
        ModeAuto modeAuto = this.f;
        if (modeAuto != null) {
            AutoModeEvent.f75988h.c(true, getCommandType(), getProType(), modeAuto);
        }
        return true;
    }

    @Nullable
    public final ModeAuto v() {
        return this.f;
    }

    public final void w(@Nullable ModeAuto modeAuto) {
        this.f = modeAuto;
    }

    public AutoModeControllerV2(@Nullable ModeAuto modeAuto) {
        super(modeAuto != null);
        this.f = modeAuto;
    }

    public /* synthetic */ AutoModeControllerV2(ModeAuto modeAuto, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : modeAuto);
    }
}