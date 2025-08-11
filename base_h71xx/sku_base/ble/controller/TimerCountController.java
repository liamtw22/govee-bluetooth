package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nTimerCountController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimerCountController.kt\ncom/govee/base_h71xx/sku_base/ble/controller/TimerCountController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,84:1\n1#2:85\n*E\n"})
/* loaded from: classes9.dex */
public final class TimerCountController extends AbsSingleController {
    private final boolean f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f78606g;

    /* JADX WARN: Illegal instructions before constructor call */
    public TimerCountController() {
        boolean z2 = false;
        this(z2, z2, 3, null);
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        TimerCountEvent.f78607i.a(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return this.f78606g ? BleProtocolConstants.f77953a.k1() : BleProtocolConstants.f77953a.j1();
    }

    @Override // com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        if (bArr != null) {
            if (bArr.length == 0) {
                bArr = null;
            }
            if (bArr != null) {
                TimerCountEvent.f78607i.b(isWrite(), getCommandType(), getProType(), BleUtil.getUnsignedByte(bArr[0]), this.f);
            }
        }
        return true;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        return new byte[0];
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        TimerCountEvent.f78607i.c(z2, getCommandType(), getProType());
        return true;
    }

    public final boolean v() {
        return this.f78606g;
    }

    public final boolean w() {
        return this.f;
    }

    public final void x(boolean z2) {
        this.f78606g = z2;
    }

    public /* synthetic */ TimerCountController(boolean z2, boolean z5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? false : z5);
    }

    public TimerCountController(boolean z2, boolean z5) {
        super(false);
        this.f = z2;
        this.f78606g = z5;
    }
}