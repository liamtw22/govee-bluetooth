package com.govee.base_h71xx.light71xx.controller;

import com.govee.base2light.ble.controller.AbsMultipleControllerV1;
import com.govee.base2light.ble.controller.EventMultipleDiy;
import com.govee.base_h71xx.light71xx.model.ModeDiy;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class DiyMultipleControl extends AbsMultipleControllerV1 {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    private final ModeDiy f77394i;

    public DiyMultipleControl(@NotNull ModeDiy diyInfo) {
        Intrinsics.checkNotNullParameter(diyInfo, "diyInfo");
        this.f77394i = diyInfo;
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        EventMultipleDiy.sendFail(isWrite(), getCommandType(), getProType(), this.f77394i.e(), this.f45871e);
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    @NotNull
    protected byte[] g() {
        return this.f77394i.h();
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return (byte) 4;
    }

    @Override // com.govee.base2light.ble.controller.AbsMultipleControllerV1
    @NotNull
    public AbsMultipleControllerV1 o(@Nullable String str) {
        DiyMultipleControl diyMultipleControl = new DiyMultipleControl(this.f77394i);
        diyMultipleControl.s(str);
        return diyMultipleControl;
    }

    @Override // com.govee.base2light.ble.controller.AbsMultipleControllerV1
    public int p() {
        return AbsMultipleControllerV1.f45870h;
    }

    @Override // com.govee.base2light.ble.controller.AbsMultipleControllerV1, com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        return true;
    }

    @Override // com.govee.base2light.ble.controller.AbsMultipleControllerV1
    protected boolean t(boolean z2) {
        EventMultipleDiy.sendWriteResult(z2, getCommandType(), getProType(), this.f77394i.e(), this.f45871e);
        return true;
    }

    @NotNull
    public final ModeDiy u() {
        return this.f77394i;
    }
}