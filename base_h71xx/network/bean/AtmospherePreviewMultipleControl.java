package com.govee.base_h71xx.network.bean;

import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.ble.controller.AbsMultipleControllerV1;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nAtmospherePreviewMultipleControl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AtmospherePreviewMultipleControl.kt\ncom/govee/base_h71xx/network/bean/AtmospherePreviewMultipleControl\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,72:1\n63#2,4:73\n*S KotlinDebug\n*F\n+ 1 AtmospherePreviewMultipleControl.kt\ncom/govee/base_h71xx/network/bean/AtmospherePreviewMultipleControl\n*L\n20#1:73,4\n*E\n"})
/* loaded from: classes9.dex */
public final class AtmospherePreviewMultipleControl extends AbsMultipleControllerV1 {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    private final AtmosphereEdit f77733i;

    public AtmospherePreviewMultipleControl(@NotNull AtmosphereEdit preView) {
        Intrinsics.checkNotNullParameter(preView, "preView");
        this.f77733i = preView;
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        EventMultipleAtmospherePreview.f77734c.a(false, this.f77733i.getAtmosphereCode());
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    @NotNull
    protected byte[] g() {
        return this.f77733i.getWriteBytes();
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return BleProtocolConstants.f77953a.s();
    }

    @Override // com.govee.base2light.ble.controller.AbsMultipleControllerV1
    @NotNull
    public AbsMultipleControllerV1 o(@Nullable String str) {
        AtmospherePreviewMultipleControl atmospherePreviewMultipleControl = new AtmospherePreviewMultipleControl(this.f77733i);
        atmospherePreviewMultipleControl.s(str);
        return atmospherePreviewMultipleControl;
    }

    @Override // com.govee.base2light.ble.controller.AbsMultipleControllerV1
    public int p() {
        return AbsMultipleControllerV1.f45870h;
    }

    @Override // com.govee.base2light.ble.controller.AbsMultipleControllerV1, com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f45814a;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (!LogInfra.openLog() && !SafeLog.BLE_BROADCAST_LOG_OPEN) {
            return true;
        }
        LogInfra.Log.i(TAG, "AtmospherePreviewMultipleControl  parseValidBytes() validBytes = " + BleUtil.bytesToHexString(bArr) + " ");
        return true;
    }

    @Override // com.govee.base2light.ble.controller.AbsMultipleControllerV1
    protected boolean t(boolean z2) {
        EventMultipleAtmospherePreview.f77734c.a(true, this.f77733i.getAtmosphereCode());
        return true;
    }
}