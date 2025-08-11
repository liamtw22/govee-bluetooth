package com.govee.base_h71xx.sku_base.chart.readData;

import com.govee.base2home.pact.BleUtil;
import com.govee.base2light.ble.controller.AbsOnlyWriteSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ControllerReadCacheDataByIot extends AbsOnlyWriteSingleController {
    private final int f;

    /* renamed from: g, reason: collision with root package name */
    private final int f78911g;

    /* renamed from: h, reason: collision with root package name */
    private final int f78912h;

    public ControllerReadCacheDataByIot(@Nullable String str) {
        ThDataRecordConfig thDataRecordConfigB = ThDataRecordConfig.Companion.b();
        Intrinsics.checkNotNull(thDataRecordConfigB);
        this.f = thDataRecordConfigB.getStartOffTime(str);
        this.f78912h = (int) (System.currentTimeMillis() / 1000);
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return BleProtocolConstants.O1;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        byte[] signedBytesFor2 = BleUtil.getSignedBytesFor2(this.f, true);
        byte[] signedBytesFor22 = BleUtil.getSignedBytesFor2(this.f78911g, true);
        byte[] signedBytesFor4 = BleUtil.getSignedBytesFor4(this.f78912h, true);
        return new byte[]{BleProtocolConstants.O1, signedBytesFor2[0], signedBytesFor2[1], signedBytesFor22[0], signedBytesFor22[1], signedBytesFor4[0], signedBytesFor4[1], signedBytesFor4[2], signedBytesFor4[3]};
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        return true;
    }
}