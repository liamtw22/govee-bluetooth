package com.govee.base_h71xx.sku_base.chart.readData.ble;

import com.govee.base2light.ble.controller.AbsOnlyWriteSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ChartPrepareController extends AbsOnlyWriteSingleController {

    @NotNull
    private String f;

    public ChartPrepareController(@NotNull String charactUUID) {
        Intrinsics.checkNotNullParameter(charactUUID, "charactUUID");
        this.f = charactUUID;
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        EventReadDataPrepare.f78946g.a(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    @Nullable
    public UUID d() {
        return UUID.fromString(this.f);
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    @Nullable
    public UUID e() {
        return UUID.fromString(BleProtocolConstants.F2);
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return (byte) 2;
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    @NotNull
    public Boolean n() {
        return Boolean.TRUE;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @Nullable
    protected byte[] r() {
        return null;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        EventReadDataPrepare.f78946g.b(z2, getCommandType(), getProType());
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
}