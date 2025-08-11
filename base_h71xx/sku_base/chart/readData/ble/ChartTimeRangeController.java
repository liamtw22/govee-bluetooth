package com.govee.base_h71xx.sku_base.chart.readData.ble;

import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.ble.controller.AbsOnlyWriteSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ChartTimeRangeController extends AbsOnlyWriteSingleController {

    @NotNull
    private String f;

    /* renamed from: g, reason: collision with root package name */
    private final long f78940g;

    /* renamed from: h, reason: collision with root package name */
    private final long f78941h;

    public ChartTimeRangeController(@NotNull String charactUUID, long j2, long j3) {
        Intrinsics.checkNotNullParameter(charactUUID, "charactUUID");
        this.f = charactUUID;
        this.f78940g = j2;
        this.f78941h = j3;
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        EventThDataReadTimeRange.f78947g.a(isWrite(), getCommandType(), getProType());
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
        return (byte) 1;
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    @NotNull
    public Boolean n() {
        return Boolean.TRUE;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        byte[] signedBytesFor4 = BleUtil.getSignedBytesFor4(this.f78940g, true);
        byte[] signedBytesFor42 = BleUtil.getSignedBytesFor4(this.f78941h, true);
        return new byte[]{signedBytesFor4[0], signedBytesFor4[1], signedBytesFor4[2], signedBytesFor4[3], signedBytesFor42[0], signedBytesFor42[1], signedBytesFor42[2], signedBytesFor42[3]};
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        EventThDataReadTimeRange.f78947g.b(z2, getCommandType(), getProType());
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