package com.govee.base_h71xx.light71xx.delegate.bean;

import com.govee.base2light.ble.controller.AbsMultipleControllerV1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class LightMultipleControl extends AbsMultipleControllerV1 {

    /* renamed from: i, reason: collision with root package name */
    private byte f77445i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    private final byte[] f77446j;

    public LightMultipleControl(byte b3, @NotNull byte[] lightEffectByteArray) {
        Intrinsics.checkNotNullParameter(lightEffectByteArray, "lightEffectByteArray");
        this.f77445i = b3;
        this.f77446j = lightEffectByteArray;
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    @NotNull
    protected byte[] g() {
        return this.f77446j;
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return this.f77445i;
    }

    @Override // com.govee.base2light.ble.controller.AbsMultipleControllerV1
    @NotNull
    public AbsMultipleControllerV1 o(@Nullable String str) {
        LightMultipleControl lightMultipleControl = new LightMultipleControl(this.f77445i, this.f77446j);
        lightMultipleControl.s(str);
        return lightMultipleControl;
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
        return true;
    }
}