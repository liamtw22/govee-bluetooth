package com.govee.base_h71xx.airBind71xx.model;

import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.airBind71xx.model.ModeAuto;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nAutoModeController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoModeController.kt\ncom/govee/base_h71xx/airBind71xx/model/AutoModeController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1#2:77\n*E\n"})
/* loaded from: classes8.dex */
public final class AutoModeController extends AbsSingleController {

    @Nullable
    private ModeAuto f;

    public AutoModeController() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        AutoModeEvent.f75988h.a(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return (byte) 26;
    }

    @Override // com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        if (bArr != null) {
            if ((!(bArr.length == 0) ? bArr : null) != null) {
                AutoModeEvent.f75988h.b(false, getCommandType(), getProType(), ModeAuto.f.e(bArr, 0));
            }
        }
        return true;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        ModeAuto.Companion companion = ModeAuto.f;
        ModeAuto modeAuto = this.f;
        Intrinsics.checkNotNull(modeAuto);
        return companion.a(modeAuto);
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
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

    public AutoModeController(@Nullable ModeAuto modeAuto) {
        super(modeAuto != null);
        this.f = modeAuto;
    }

    public /* synthetic */ AutoModeController(ModeAuto modeAuto, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : modeAuto);
    }
}