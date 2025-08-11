package com.govee.base_h71xx.wifi;

import com.govee.base2home.ac.AbsBaseActivity;
import com.govee.base2home.pact.BleUtil;
import com.govee.ctlchannel.core.IFilter;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nBaseWifiConfigActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseWifiConfigActivity.kt\ncom/govee/base_h71xx/wifi/BaseWifiConfigActivity$wifiNotifyReport$2$1\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,1235:1\n18#2,4:1236\n*S KotlinDebug\n*F\n+ 1 BaseWifiConfigActivity.kt\ncom/govee/base_h71xx/wifi/BaseWifiConfigActivity$wifiNotifyReport$2$1\n*L\n402#1:1236,4\n*E\n"})
/* loaded from: classes9.dex */
public final class BaseWifiConfigActivity$wifiNotifyReport$2$1 implements IFilter {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ BaseWifiConfigActivity f79300a;

    BaseWifiConfigActivity$wifiNotifyReport$2$1(BaseWifiConfigActivity baseWifiConfigActivity) {
        this.f79300a = baseWifiConfigActivity;
    }

    @Override // com.govee.ctlchannel.core.IFilter
    public boolean checkSame(UUID serviceUUID, UUID characteristicUUID, byte[] receiveBytes) {
        Intrinsics.checkNotNullParameter(serviceUUID, "serviceUUID");
        Intrinsics.checkNotNullParameter(characteristicUUID, "characteristicUUID");
        Intrinsics.checkNotNullParameter(receiveBytes, "receiveBytes");
        boolean z2 = false;
        if (receiveBytes[0] == -18 && receiveBytes[1] == 17) {
            z2 = true;
        }
        BaseWifiConfigActivity baseWifiConfigActivity = this.f79300a;
        SafeLog.Companion companion = SafeLog.Companion;
        String str = ((AbsBaseActivity) baseWifiConfigActivity).f26536c;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-388618313(...)");
        if (!LogInfra.openLog() && !SafeLog.BLE_BROADCAST_LOG_OPEN) {
            return z2;
        }
        LogInfra.Log.d(str, "wifiNotifyReport " + z2 + " :" + BleUtil.bytesToHexString(receiveBytes));
        return z2;
    }
}