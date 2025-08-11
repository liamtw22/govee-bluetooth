package com.govee.base_h71xx.airBind71xx.model;

import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nIotAirQualityReadController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IotAirQualityReadController.kt\ncom/govee/base_h71xx/airBind71xx/model/IotAirQualityReadController\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,38:1\n70#2,4:39\n*S KotlinDebug\n*F\n+ 1 IotAirQualityReadController.kt\ncom/govee/base_h71xx/airBind71xx/model/IotAirQualityReadController\n*L\n22#1:39,4\n*E\n"})
/* loaded from: classes8.dex */
public final class IotAirQualityReadController extends AbsSingleController {
    private final byte f;

    public IotAirQualityReadController() {
        this((byte) 0, 1, null);
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.e("AirBindCtrShareVm", "IotAirGetController----send failed");
        }
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return this.f;
    }

    @Override // com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        return true;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        return new byte[0];
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        return true;
    }

    public /* synthetic */ IotAirQualityReadController(byte b3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? BleProtocolConstants.f77953a.X0() : b3);
    }

    public IotAirQualityReadController(byte b3) {
        super(false);
        this.f = b3;
    }
}